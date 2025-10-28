package controller;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Controller implements IController {

	public Controller() {
		super();
	}

	@Override
	public void readDir(String path) throws IOException {
		File dir = new File(path);
		
		if (dir.exists() && dir.isDirectory()) {
			File[] files = dir.listFiles();
			
			for (File f : files) {
		
				if (f.isFile()) {
					System.out.println(f.getName());
				} else {
					System.out.println("<DIR>\t" + f.getName());
				}
			}
		} else {
			throw new IOException("Diretorio" + path + "invalido");
		}
	}
	
	public void readFile(String path, String arquivo) throws IOException {
		File dir = new File(path, arquivo);
		File arq = new File(path +"\\"+ arquivo);
		
		if (dir.exists() && dir.isFile()){
			FileInputStream fluxo = new FileInputStream(dir);
			InputStreamReader leitor = new InputStreamReader(fluxo);
			BufferedReader buffer = new BufferedReader(leitor);
			
			String linha = buffer.readLine();
			String[] colunas = linha.split(";");
			System.out.printf("%-25s %-25s %-25s%n",colunas[0],colunas[1],colunas[3]);
			System.out.println("------------------------------------------------------------------------");
			
			while( linha != null) {
			if("Fruits".equals(colunas[2])) {
				
					System.out.printf("%-25s %-25s %-25s%n",colunas[0],colunas[1],colunas[3]);
					
				}
			linha = buffer.readLine();
			if(linha == null) {
				
			}else {
			colunas = linha.split(";");
				
			}
			
			}
		}else {
			throw new IOException("Diretorio" + path + "invalido");
		}
		
		
		
	}
	
}
	


