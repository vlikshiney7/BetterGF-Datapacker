package fr.vlik;

import java.io.File;
import java.util.List;

public class GFFile {
	
	private String filename;
	private String encoding;
	private List<Modification> replaceValue;
	
	public GFFile(String filename, String encoding, List<Modification> replaceValue) {
		this.filename = filename;
		this.encoding = encoding;
		this.replaceValue = replaceValue;
	}

	public String getFilename() {
		return this.filename;
	}

	public String getEncoding() {
		return this.encoding;
	}
	
	public List<Modification> getReplaceValue() {
		return this.replaceValue;
	}
	
	public void createFolder(String path) {
		String[] splitPath = this.filename.split("/");
		
		for(int i = 0; i < splitPath.length-1; i++) {
			File file = new File(path + File.separator + splitPath[i]);
			
			if(!file.exists()) {
				file.mkdir();
			}
			
			path += File.separator + splitPath[i];
		}
	}
	
	public String applyModification(String line) {
		for(Modification modif : this.replaceValue) {
			if(line.startsWith(modif.getKey())) {
				line = line.replace(modif.getOldValue(), modif.getNewValue());
				BetterVisualGF.console.addCount();
			}
		}
		
		return line;
	}
}
