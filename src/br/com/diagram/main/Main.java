package br.com.diagram.main;

import br.com.diagram.module.Rectangle;
import br.com.diagram.module.Square;
import br.com.diagram.module.Triangle;
import br.com.diagram.text.Text;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //menssage and text
        Scanner input = new Scanner(System.in);
        Text mensagem = new Text();

        //Module
        Triangle triangle = new Triangle();
        Square square = new Square();
        Rectangle rectangle = new Rectangle();

        int option = 0;

        System.out.println(mensagem.displayMessage());
        while (option != 4) {
            option = input.nextInt();
            if (option == 1) {
                System.out.println(triangle.showTriangle());
            } else if (option == 2) {
                System.out.println(square.showSquare());
            } else if (option == 3) {
                System.out.println(rectangle.showRectangle());
            } else {
                System.out.println(mensagem.displayMessage2());
            }
        }
    }
}