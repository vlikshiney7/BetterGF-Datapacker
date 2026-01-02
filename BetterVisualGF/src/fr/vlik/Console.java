package fr.vlik;

import java.awt.Color;
import java.awt.Font;
import java.util.LinkedList;

import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Console {
	private static final int SIZE = 15;
	private final JScrollPane scroll;
	private final JTextArea textArea;

	private LinkedList<String> lines;
	private int count = 0;
	private String folder;

	public Console() {
		this.textArea = new JTextArea(SIZE + 1, 100);
		this.scroll = new JScrollPane(this.textArea);

		this.textArea.setEnabled(false);
		this.textArea.setBackground(new Color(20, 20, 20));
		this.textArea.setDisabledTextColor(new Color(200, 200, 200));
		this.textArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

		this.lines = new LinkedList<>();
	}

	public JScrollPane getScrollPane() {
		return this.scroll;
	}

	public void append(String text) {
		this.lines.add(text);
		lastLines(100);
	}

	public void appendExtract(String text) {
		String[] split = text.split("    ");
		if (split.length > 1) {
			String path = split[split.length - 1].trim();

			if (!path.endsWith(".pkg")) {
				int len = path.length();
				while (len > 0 && path.charAt(--len) != '\\')
					;
				path = path.substring(0, len);

				if (!"".equals(path) && !path.equals(this.folder)) {
					// Nouveau dossier en cours d'extraction
					this.lines.add("Folder : .\\" + path + "\\*");
					this.folder = path;

					lastLines(SIZE);
				} else {
					addCount();
				}
			}
		}
	}

	public void addCount() {
		// Incrémentation pour ajout d'un point
		this.count++;
		if (this.count % 120 == 0) {
			int last = this.lines.size() - 1;
			String line = this.lines.get(last);
			
			if(line.matches("^\\.+$")) {
				this.lines.set(last, line + ".");
			} else {
				this.lines.add(".");
				this.count = 0;
			}
			
			lastLines(SIZE);
		}
	}

	public void appendRepack(String text) {
		if (text.length() > 1) {
			this.lines.add(text);
			lastLines(SIZE);
		} else {
			addCount();
		}
	}

	private void lastLines(int nbLines) {
		StringBuilder lastLines = new StringBuilder();

		// Nettoyage des lignes vides sauf la dernière
		LinkedList<String> cleanList = new LinkedList<>();
		for (int i = 0; i < this.lines.size() - 1; i++) {
			String line = this.lines.get(i);
			if (!"".equals(line) && !line.matches("^\\.+$")) {
				cleanList.add(line);
			}
		}
		cleanList.add(this.lines.get(this.lines.size() - 1));
		this.lines = cleanList;

		int max = this.lines.size();
		int min = Math.max(0, max - nbLines);

		for (int i = min; i < max; i++) {
			lastLines.append("> " + this.lines.get(i) + "\n");
		}

		this.textArea.setText(lastLines.toString());
		this.textArea.update(this.textArea.getGraphics());

		while (this.lines.size() > 200) {
			this.lines.poll();
		}
	}
}