package AtividadeAula3EDI1;

import java.util.Scanner;

public class algoritmo23 {
        public static void main(String[] args) {
        int a, d;
        System.out.print("\nDigite numero de tres casas: ");
        Scanner sc = new Scanner(System.in);
        a = sc.nextInt();
        d = (a % 100) / 10;
        System.out.print("\nalgarismo da casa das dezenas: " + d);
        System.out.print("\n");
        sc.close();
    }
}
