// Nome: Yuri Gabriel Carajá de Assunção
// Matrícula: 1261944881

public class App {
    public static void somarArray() {
        int[] numeros = { 1, 2, 3, 4, 5 };
        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        System.out.println("Soma: " + soma);
    }

    public static void main(String[] args) throws Exception {
        somarArray();
    }
}
