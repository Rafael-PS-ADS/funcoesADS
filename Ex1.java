import java.util.Scanner;

public class Ex1 {
    static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.println("-- LEITURA --");
        String nome = pedirString("\nInforme seu nome:");
        String livro = pedirString("\nInforme o livro:");
        int paginas = pedirInt("\nInforme a qtd de páginas:");
        double tempoPorPag = pedirDouble("\nInforme o tempo por página:");

        double tempoTotal = tempoLeitura(paginas, tempoPorPag);
        exibir(livro, nome, tempoTotal);
    }

    public static double tempoLeitura(int paginas, double tempoPorPag) {
        double tempo = paginas * tempoPorPag / 60 / 60;
        return tempo;
    }

    public static String pedirString(String msg) {
        System.out.println(msg);
        return ler.nextLine();
    }

    public static double pedirDouble(String msg) {
        System.out.println(msg);
        return ler.nextDouble();
    }

    public static int pedirInt(String msg) {
        System.out.println(msg);
        return ler.nextInt();
    }

    public static void exibir(String livro, String nome, double tempo) {
        System.out.printf("%s, você finalizará a leitura do livro %s em aproximadamente %.2f horas.", nome, livro, tempo);
    }
}
