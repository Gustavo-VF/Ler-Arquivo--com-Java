package view;

import java.io.IOException;

import controller.Controller;
import controller.IController;


public class Principal {

	public static void main(String[] args) {
		IController arqCont = new Controller();
		String dirTEMP = "c:\\TEMP";
		String arquivo ="GenericFood.csv";
		
		try {
		arqCont.readFile(dirTEMP, arquivo);
		}catch(IOException e){
			e.printStackTrace();
		}
	}

}
