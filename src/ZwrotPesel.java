import java.util.Scanner;

/**
 * 6. Wzorując się na przykładzie 3 oraz zadaniu 5 napisz program ZwrotPesel, który
 * poprosi o wprowadzenie Peselu a następnie stanu cywilnego. Program na podstawie
 * numeru Pesel powinien określić płeć a następnie, podobnie jak w przykładzie 3
 * wypisać jeden z czterech powitań: Witam Pannę, Witam Kawalera, Witam Panią lub
 * Witam Pana.
 * Za pomocą komentarza wieloliniowego skomentuj działanie programu tuż przed nazwą
 * klasy określającą nazwę pliku. Za pomocą komentarza jednoliniowego opisz działanie
 * instrukcji warunkowej.
 */
public class ZwrotPesel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Podaj PESEL: ");
        String pesel = scanner.nextLine();
        String plecS = pesel.substring(9,10);
        int liczba = Integer.parseInt(plecS);
//        String plec;
//        if(liczba % 2 ==0) plec = "K";
//        else plec = "M";
        String plec = (liczba % 2 ==0) ? "K" : "M";

        System.out.printf("Podaj stan cywilny (W/Z): ");
        String stanC = scanner.nextLine();
        if (plec.equals("K") || plec.equals("k")) {
            if (stanC.equals("W") || stanC.equals("w")) {
                System.out.printf("Witam Pannę");
            } else {
                System.out.printf("Witam Panią");
            }
        } else {
            if (stanC.equals("W") || stanC.equals("w")) {
                System.out.printf("Witam Kawalera");
            } else {
                System.out.printf("Witam Pana");
            }
        }
    }
}

