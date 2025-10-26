package struktur.kontrol;

import java.util.Scanner;

public class CodeHari {

    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
    System.out.print("Masukan code : ");
    int code = input.nextInt();
    
        switch (code) {
            case 1:
                System.out.println("SENIN");
                break;
            case 2:
                System.out.println("SELASA");
                break;
            case 3:
                System.out.println("RABU");
                break;
            case 4:
                System.out.println("KAMIS");
                break;
            case 5:
                System.out.println("JUMAT");
                break;
            case 6:
                System.out.println("SABTU");
                break;
            case 7:
                System.out.println("MINGGU");
                break;
            default:
                System.out.println("CODE TIDAK VALID");
                break;
        }
}
}
