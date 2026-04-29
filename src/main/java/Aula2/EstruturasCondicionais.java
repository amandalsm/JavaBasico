package Aula2;

public class EstruturasCondicionais {

    public static void main(String[] agrs){
      int idade = 20;

      //Estruturas condicionais if-else if else
        if(idade < 12){
            System.out.println("Você é uma criança!");
        }else if(idade < 18){
            System.out.println("Você é um adolescente!");
        }else {
            System.out.println("Vpcê é maior de idade");
        }

        //Operadores logicos com if

        //Operador && (and/e)
        boolean temCarteira = true;
        boolean temDocumento = true;
        //if (temCarteira && temDocumento)
        if (temCarteira && idade>=18){
            System.out.println("Pode dirigir (tem carteira e documento)");
        }

        //Operador || (or)
        boolean temCarro = false;
        boolean temMoto = true;
        if (temCarro || temMoto){
            System.out.println("Pode sair para rodar (tem carro ou moto)");
        }
        //Operador ! (NOT - diferente)
        boolean estaChovendo = true;
        if (!estaChovendo){
            System.out.println("Não está chovendo, posso sair!");
        }else{
            System.out.println("Está chovendo, não posso sair!");
        }
        //Estrutura condicional switch-case
        int diaDaSemana = 8;
        switch (diaDaSemana) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda-feira");
                break;
            case 3:
                System.out.println("Terça-feira");
                break;
            case 4:
                System.out.println("Quarta-feira");
                break;
            case 5:
                System.out.println("Quinta-feira");
                break;
            case 6:
                System.out.println("Sexta-feira");
                break;
            case 7:
                System.out.println("Sábado");
                break;
            default:
                System.out.println("Dia inválido!");
        }
    }
}
