
package struktur.kontrol;

import java.util.Scanner;

public class LuasBangunDatar {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        int luas = 0;
        
        
        System.out.println("Luas bangun datar");
        System.out.println("1. Luas persegi");
        System.out.println("2. Luas segitiga");
        System.out.println("3. Luas lingkaran");
        System.out.println("4. Luas trapesium");
        System.out.println("5. Luas layang - layang");
        System.out.print("\nPilih (1-5) : ");
        int pilihan = input.nextInt();
        
        
        switch (pilihan) {
            case 1 : {
                System.out.print("Masukan sisi persegi: ");
                int sisi = input.nextInt();
                
                luas = sisi * sisi;
                
                System.out.println("Luas persigi : " + luas);
                
                break;
            }
            
            case 2 : {
                System.out.print("Masukan alas segitiga : ");
                int alas = input.nextInt();
                
                System.out.print("Masukan tinggi segitiga : ");
                int tinggi = input.nextInt();
                
                luas = (int) (0.5 * alas * tinggi);
                System.out.println("Luas segitiga : " + luas);
                
                break;
            }
            
            case 3 : {
                System.out.print("Masukan jari - jari lingkaran : ");
                int jari = input.nextInt();
                float phi = (float) 3.14;
                
                luas = (int) (phi * jari * jari);
                System.out.println("Luas lingkaran : " + luas);  
                
                break;
            }
            case 4 : {
                System.out.print("Masukan angka a trapesium : ");
                int a = input.nextInt();
                System.out.print("Masukan angka b trapesium : ");
                int b = input.nextInt();
                System.out.print("Masukan tinggi : ");
                int tinggi = input.nextInt();
                
                luas = (int) 0.5 *(a + b)* tinggi;
                System.out.println("Luas trapesium : " + luas);
                
                break;
            }
            case 5 : {
                System.out.print("Masukan diaginal a : ");
                int da = input.nextInt();
                
                System.out.print("Masukan diagonal b : ");
                int db = input.nextInt();
                
                luas = (int) 0.5 * da * db;
                System.out.println("Luas layang - layang : " + luas);
                
                break;
            }
            default : 
                System.out.println("Angka yang di masukan tidak sesuai perintah");
            
        }
        
        
        
        
        
        
        
        
    }
}
