package desafio01;

import java.util.Scanner;

public class desafio01 {
	
	public static void main(String[] args) {
		//ENTRADA
		double n1, n2, n3, n4;
		
		Scanner senai = new Scanner(System.in);
		
		System.out.println("informe a primeira nota");
		n1 = senai.nextDouble();
		
		System.out.println("informe a segunda nota");
		n2 = senai.nextDouble();
		
		System.out.println("informe a terceira nota");
		n3 = senai.nextDouble();
		
		System.out.println("informe a quarta nota");
		n4 = senai.nextDouble();
		 
		senai.close();
		
		double media = n1 + n2 + n3 + n4;
		if(media >=6) {
			System.out.println("aprovado com" + media );
		}else{
			System.out.println("reprovado com" + media);
		}
		
		
		
		
	}

}
