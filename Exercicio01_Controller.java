package controller;

public class Exercicio01_Controller extends Thread {

	public Exercicio01_Controller() {
		super();
	}
	
	public void run() {
		int tid = (int) threadId();
		System.out.println("#" +tid);
	}
	
	

}
