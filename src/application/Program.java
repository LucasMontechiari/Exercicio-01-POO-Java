package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Rectangle;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);// TODO Auto-generated method stub
		
		Rectangle rectangle = new Rectangle();
		IO.println("Enter rectangle width and height: ");//Área onde o usuário vai digitar os dados do retângulo ( base e altura )
		rectangle.width = sc.nextDouble();
		rectangle.height = sc.nextDouble();
		
		//Área onde o programa vai exibir os resultados
		
		IO.println();
		IO.println("AREA = " + rectangle.area());
		IO.println("PERIMETER = " + rectangle.perimeter());
		IO.println("DIAGONAL = " + rectangle.diagonal());
		
		
		
		sc.close();
	}

}
