package AtividadeAula3EDI1;

import java.util.Scanner;

public class algoritmo25 {
        public static void main(String[] args) {
        int data, dia, mes, ano;
        System.out.print("\nDigite data no formato ddmmaa: ");
        Scanner sc = new Scanner(System.in);
        data = sc.nextInt();
        dia = data / 10000;
        mes = (data % 10000) / 100;
        ano = data % 100;
        System.out.print("\nDIA: " + dia);
        System.out.print("\nMES: " + mes);
        System.out.print("\nANO: " + ano);
        System.out.print("\n\n");
        sc.close();
    }
}
