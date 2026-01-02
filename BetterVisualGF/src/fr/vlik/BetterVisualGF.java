package fr.vlik;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Panel;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UncheckedIOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.swing.JButton;
import javax.swing.JFrame;

public class BetterVisualGF extends JFrame {

	private static final long serialVersionUID = 1L;

	static Console console = new Console();
	private JButton extract;
	private JButton script;
	static Charset BASICCHAR_ENCODE;

	// Ressource interne
	static final String EXTRACTOR_EXE = "/quickbms_4gb_files.exe";
	static final String AERIAGAMES_BMS = "/aeriagames.bms";
	static final String QUICKBMS_FOLDER = "/fr/vlik/QuickBMS";
	static final String TOPACK_FOLDER = "/fr/vlik/topack.zip";

	// Ressource externe
	static final String PACKAGE_IDX = "pkg.idx";
	static final String UI_FOLDER = "UI";

	// Ressource créé
	static final String UNPACK_FOLDER = "Unpack";
	static final String REPACK_FOLDER = "Repack";

	public BetterVisualGF() {
		super("Better GF - Datapacker");
		this.setSize(500, 300);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		this.extract = new Button("Extraction");
		this.extract.addActionListener(e -> {
			enabledButton(false);
			extract();
			enabledButton(true);
		});
		this.script = new Button("Reinsertion");
		this.script.addActionListener(e -> {
			enabledButton(false);
			script();
			repack();
			enabledButton(true);
		});

		Panel buttons = new Panel();
		buttons.add(this.extract);
		buttons.add(this.script);

		Panel global = new Panel();
		global.setLayout(new BorderLayout());
		global.add(buttons, BorderLayout.NORTH);
		global.add(console.getScrollPane(), BorderLayout.CENTER);
		global.setBackground(new Color(50, 50, 50));

		this.add(global);
		this.pack();
		this.setVisible(true);
		
		check();
		enabledButton(true);
		
		// A delete plus tard
		File del = new File("UnpackFR");
		if (del.exists()) {
			removeDirectory(del);
		}
	}
	
	private void enabledButton(boolean enabled) {
		this.extract.setEnabled(enabled);
		this.script.setEnabled(enabled);
	}
	
	private void check() {
		File idx = new File(PACKAGE_IDX);
		if(idx.exists()) {
			console.append("Prêt");
		} else {
			console.append("Le datapacker doit être placé dans le dossier du jeu.");
			enabledButton(false);
		}
	}

	private void extract() {
		File unpack = new File(UNPACK_FOLDER);
		if (!unpack.exists()) {
			unpack.mkdir();
		}

		// Copie des fichiers QuickBMS
		copyInternalSource();

		try {
			String[] parameters = { UNPACK_FOLDER + AERIAGAMES_BMS, PACKAGE_IDX, UNPACK_FOLDER };

			ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", unpack.getAbsolutePath() + EXTRACTOR_EXE);
			processBuilder.command().addAll(Arrays.asList(parameters));
			processBuilder.redirectErrorStream(true);

			// Démarrer le processus
			console.append("Lancement de l'extraction");
			Process process = processBuilder.start();

			// Écriture de l'option "a" pour tout extraire de force
			OutputStreamWriter writer = new OutputStreamWriter(process.getOutputStream());
			writer.write("a\n");
			writer.flush();

			console.append("Extraction en cours");
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while ((line = reader.readLine()) != null) {
				console.appendExtract(line);
			}

			// Attendre que le processus se termine
			int exitCode = process.waitFor();

			console.append("Fin de l'extraction : " + (exitCode == 0 ? "OK" : "KO"));

		} catch (InterruptedException | IOException e) {
			e.printStackTrace();
		}
		
		// Suppressions des fichiers QuickBMS
		deleteInternalSource();
	}

	private void script() {
		File unpack = new File(UNPACK_FOLDER);
		if (!unpack.exists()) {
			console.append("Dossier d'extraction introuvable, réinsertion impossible");
			return;
		}
		
		// Copie des éléments visuels graphique statique
		copyDirectory(TOPACK_FOLDER, new File(REPACK_FOLDER));

		// Gestion des fichiers de texte
		for (GFFile file : Loader.getGFFileData()) {

			console.append("Traitement " + file.getFilename() + " : " + file.getReplaceValue().size() + " éléments");

			file.createFolder(REPACK_FOLDER);

			try (BufferedReader reader = new BufferedReader(new InputStreamReader(
					new FileInputStream(UNPACK_FOLDER + File.separator + file.getFilename()), file.getEncoding()));
					BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
							new FileOutputStream(REPACK_FOLDER + File.separator + file.getFilename(), false),
							file.getEncoding()))) {
				
				String line = reader.readLine();

				while (line != null) {
					line = file.applyModification(line);

					writer.append(line);

					if (Loader.ENCODE_EU.equals(file.getEncoding())) {
						writer.append("\n");
					} else {
						writer.append("\r\n");
					}
					
					line = reader.readLine();
				}
			} catch (IOException e) {
				console.append("Fichier non trouvé : " + file.getFilename());
			}
		}

		try {
			console.append("Traitement UI/BasicChar.xml : " + Loader.idIcons.size() + " éléments");
			// Gestion du fichier UI BasicChar
			List<String> basicchar = readFileLines(UI_FOLDER + "/BasicChar.xml");

			int targetToRemove = -1;
			int targetChildCnt = -1;
			int nbElements = 0;
			for (int i = 0; i < basicchar.size(); i++) {
				if (basicchar.get(i).matches(".*(CtrlType).*")) {
					nbElements++;
				} else if (basicchar.get(i).matches(".*(Child_Cnt).*")) {
					targetChildCnt = i;
				} else if (basicchar.get(i).matches(".*(WindowID=\"100000\").*")) {
					targetToRemove = i - 1;
					nbElements--;
					break;
				}
			}

			// Si le fichier a déjà subit un scripting
			if (targetToRemove > -1) {
				while (basicchar.size() > targetToRemove) {
					basicchar.remove(basicchar.size() - 1);
				}
			} else {
				for (int i = 0; i < 3; i++) {
					basicchar.remove(basicchar.size() - 1);
				}
			}

			int itemID = 100000;
			for (String id : Loader.idIcons) {
				// Ajoute les nouvelles lignes du BasicChar et copie l'icone dans le dossier UI
				basicchar.addAll(addImageToXml(itemID++, id));
				console.addCount();
			}

			basicchar.set(targetChildCnt,
					"\t\t<Container_Node Child_Cnt=\"" + (nbElements + Loader.idIcons.size()) + "\">");

			basicchar.add("\t\t</Container_Node>");
			basicchar.add("\t</BaseWndProperty>");
			basicchar.add("</Root_Node>");

			// Ecriture du nouveau BasicChar
			BufferedWriter newBasicCharFile = new BufferedWriter(new OutputStreamWriter(
					new FileOutputStream(UI_FOLDER + File.separator + "/BasicChar.xml", false), BASICCHAR_ENCODE));

			for (String line : basicchar) {
				newBasicCharFile.write(line + "\n");
			}

			newBasicCharFile.flush();
			newBasicCharFile.close();
		} catch (IOException e) {
			console.append("Problème de modification du fichier : BasicChar.xml");
		}
	}

	private void repack() {
		File repack = new File(REPACK_FOLDER);
		if (!repack.exists()) {
			console.append("Réinsertion KO");
			return;
		}
		
		// Copie des fichiers QuickBMS
		copyInternalSource();
		
		try {
			String[] parameters = { "-G", "-w", "-r", "-r", UNPACK_FOLDER + AERIAGAMES_BMS, PACKAGE_IDX, REPACK_FOLDER };

			ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", new File(UNPACK_FOLDER + EXTRACTOR_EXE).getAbsolutePath());
			processBuilder.command().addAll(Arrays.asList(parameters));
			processBuilder.redirectErrorStream(true);

			// Démarrer le processus
			console.append("Lancement du repackage");
			Process process = processBuilder.start();

			// Taper "Entrer" pour terminer le processus
			OutputStreamWriter writer = new OutputStreamWriter(process.getOutputStream());
			writer.write("\n");
			writer.flush();

			// Attendre que le processus se termine
			console.append("Repackage en cours");
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			String line;
			while ((line = reader.readLine()) != null) {
				console.appendRepack(line);
			}

			int exitCode = process.waitFor();

			console.append("Fin du repackage : " + (exitCode == 0 ? "OK" : "KO"));

			removeDirectory(repack);

		} catch (InterruptedException | IOException e) {
			console.append("Problème lors du repackage");
		}
		
		// Suppressions des fichiers QuickBMS
		deleteInternalSource();
	}
	
	public static void copyInternalSource() {
		Path bmsTarget = Paths.get(UNPACK_FOLDER, AERIAGAMES_BMS);
		Path exeTarget = Paths.get(UNPACK_FOLDER, EXTRACTOR_EXE);
		
		try (InputStream bmsSource = BetterVisualGF.class.getResourceAsStream(QUICKBMS_FOLDER + AERIAGAMES_BMS);
				InputStream exeSource = BetterVisualGF.class.getResourceAsStream(QUICKBMS_FOLDER + EXTRACTOR_EXE)) {
			// Copie le contenu de la ressource vers le fichier de destination
			Files.copy(bmsSource, bmsTarget, StandardCopyOption.REPLACE_EXISTING);
			Files.copy(exeSource, exeTarget, StandardCopyOption.REPLACE_EXISTING);
		} catch (IOException e) {
			console.append("Copie de ressources internes en échec");
			return;
		}
	}
	
	public static void deleteInternalSource() {
		new File(UNPACK_FOLDER, AERIAGAMES_BMS).delete();
		new File(UNPACK_FOLDER, EXTRACTOR_EXE).delete();
	}

	public static void copyDirectory(String sourceZip, File destDir) {
		try {
            if (!destDir.exists()) {
                destDir.mkdirs();
            }

            try (ZipInputStream zipInput = new ZipInputStream(BetterVisualGF.class.getResourceAsStream(sourceZip))) {
                ZipEntry entry;
                
                while ((entry = zipInput.getNextEntry()) != null) {
                    String entryName = entry.getName();
                    String destFilePath = destDir + File.separator + entryName;
                    Path destPath = Paths.get(destFilePath);
                    
                    if (entry.isDirectory()) {
                        if (!Files.exists(destPath)) {
                            Files.createDirectories(destPath);
                        }
                    } else {
                        Path parentDir = destPath.getParent();
                        if (!Files.exists(parentDir)) {
                            Files.createDirectories(parentDir);
                        }
                        
                        try (OutputStream outputStream = Files.newOutputStream(destPath)) {
                            byte[] buffer = new byte[1024];
                            int bytesRead;
                            while ((bytesRead = zipInput.read(buffer)) != -1) {
                                outputStream.write(buffer, 0, bytesRead);
                            }
                        }
                    }
                }
            }

            console.append("Copie de l'arborescence internes terminée");
        } catch (IOException e) {
        	console.append("Copie de l'arborescence internes en échec");
        }
    }

	public static List<String> readFileLines(String filePath) throws IOException {
		Charset[] charsets = { StandardCharsets.UTF_8, Charset.forName(Loader.ENCODE_TW),
				Charset.forName(Loader.ENCODE_EU) };

		for (Charset charset : charsets) {
			try {
				BASICCHAR_ENCODE = charset;
				return Files.lines(Paths.get(filePath), charset).filter(line -> !line.trim().isEmpty())
						.collect(Collectors.toList());
			} catch (UncheckedIOException e) {
				continue;
			}
		}

		throw new IOException("Encodage du fichier BasicChar.xml inconnu");
	}

	public static List<String> addImageToXml(int windowID, String icon) throws IOException {
		File input = new File(UNPACK_FOLDER + "/UI/itemicon/" + icon + ".dds");
		File output = new File(UI_FOLDER + File.separator + icon + ".dds");
		Files.copy(input.toPath(), output.toPath(), StandardCopyOption.REPLACE_EXISTING);

		List<String> iconElement = new ArrayList<>();
		iconElement.add("\t\t\t<Style CtrlType=\"268435456\" />");
		iconElement.add("\t\t\t<BaseWndProperty WindowID=\"" + windowID
				+ "\" WindowLeft=\"-32\" WindowTop=\"-32\" WindowHeight=\"32\" WindowWidth=\"32\">");
		iconElement.add("\t\t\t\t<BackGroundMap BGmap=\"" + icon + ".dds\">");
		iconElement.add("\t\t\t\t\t<NorUV NorUVWidth=\"32\" NorUVHeight=\"32\" />");
		iconElement.add("\t\t\t\t</BackGroundMap>");
		iconElement.add("\t\t\t</BaseWndProperty>");

		return iconElement;
	}

	public static void removeDirectory(File sourceDir) {
		File[] files = sourceDir.listFiles();

		if (files != null) {
			for (File file : files) {
				if (file.isDirectory()) {
					removeDirectory(file);
				} else {
					file.delete();
				}
			}
		}

		sourceDir.delete();
	}

	public static void main(String[] args) {
		new BetterVisualGF();
	}
}
