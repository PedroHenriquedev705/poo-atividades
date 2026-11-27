package lista07.exercicio06;

public class RelancarExcecao {

    public static void dividir(int a, int b) {
        try {
            int resultado = a / b;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            // relança uma nova exceção, mantendo a original como causa
            throw new IllegalStateException("Falha ao realizar a divisão", e);
        }
    }

    public static void main(String[] args) {

        try {
            dividir(10, 0);
        } catch (IllegalStateException e) {
            System.out.println("Exceção capturada: " + e.getMessage());

            // acessando a causa (exceção original)
            Throwable causa = e.getCause();
            System.out.println("Causa: " + causa);
            System.out.println("Mensagem da causa: " + causa.getMessage());
            System.out.println("Tipo da causa: " + causa.getClass().getName());
        }
    }
}