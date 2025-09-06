//1) Fazer uma aplicação que rode 5 Threads que cada uma delas imprima no console o seu
//número (TID).

package view;

import controller.Exercicio01_Controller;

public class Exercicio01_View {

	public static void main(String[] args) {
		
		for (int i = 0; i < 5; i++) {
			Exercicio01_Controller m = new Exercicio01_Controller();
			m.start();
		}
		
	}

}
