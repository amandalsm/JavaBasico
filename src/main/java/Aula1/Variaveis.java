package Aula1;

import java.sql.SQLOutput;

public class Variaveis {

     public static void main(String[] args){
        System.out.println("Olá, Amanda");
        //variavel do tipo inteiro
        int idade = 28;
        System.out.println("Sua idade é: " + idade );

        //variavel do tipo string
        String nome = "Nick";
         System.out.println("Meu nome é: " + nome);

         //variavel do tipo float
         float altura = 1.70f;
         System.out.println("Minha altura é: " + altura + " metros");

         //variavel do tipo double
         double peso = 90.9;
         System.out.println("Meu peso é: " + peso + "kg");

         //variavel tipo boolean
         boolean estudante = false;
         System.out.println("Sou estudante? " + estudante);

         //variavel tipo char
         char genero = 'F';
         System.out.println("Meu gênero é: " + genero);

         //Exemplo de array (vetor)
         int[] notas = {8, 7, 9, 10};
         String[] nomes = {"Cecilia","Selma","Luciano"};
         System.out.println("Primeira nota: " + notas[0]);
         System.out.println("Quantidade de notas: " + notas.length);


     }
}
