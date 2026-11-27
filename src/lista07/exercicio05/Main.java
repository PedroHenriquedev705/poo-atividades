package lista07.exercicio05;

public class Main {

    public static void main(String[] args) {

        try {
            Pessoa p1 = new Pessoa(25);
            System.out.println("Idade válida: " + p1.getIdade());

            Pessoa p2 = new Pessoa(200); // lança a exceção
            System.out.println("Idade válida: " + p2.getIdade());
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}