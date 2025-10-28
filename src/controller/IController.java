package controller;

import java.io.IOException;

public interface IController {
	
	public void readDir(String path) throws IOException;

	public void readFile(String path, String arquivo) throws IOException;
	
}
