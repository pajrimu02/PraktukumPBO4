
package struktur.kontrol;

import java.util.Scanner;

public class PengelolaanGaji {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.println("========================================================");
        System.out.println("| Kode Golongan |     Keterangan      | Gaji Pokok     |");
        System.out.println("========================================================");
        System.out.println("|       1        | Menikah             | Rp1.200.000   |");
        System.out.println("|       2        | Belum menikah       | Rp1.500.000   |");
        System.out.println("|       3        | Cerai               | Rp1.750.000   |");
        System.out.println("|       4        | Menikah & punya anak| Rp2.000.000   |");
        System.out.println("========================================================");

        
        System.out.print("Masukan NIK : ");
        int nik = input.nextInt();
        input.nextLine();
        
        System.out.print("Masukan Nama : ");
        String nama = input.nextLine();
        
        System.out.print("Masukan Kode Golongan : ");
        int kg = input.nextInt();
        input.nextLine();
        
        
        System.out.print("Masukan Status Pernikahan : ");
        String status = input.nextLine();
        
        System.out.print("Masukan jumlah anak : ");
        int jumAnak = input.nextInt();
        
       int gajihBersih,gajihPokok,tunjangan,tunPasangan,tunAnak;
       
       if(kg == 1){
           gajihPokok = 1200000;
       }else if (kg == 2){
           gajihPokok = 1500000;
       }else if (kg == 3){
           gajihPokok = 1750000;
       }else if (kg == 4){
           gajihPokok = 2000000;
       }else {
           gajihPokok = 0;
           System.out.println("Kode golongan tidak valid");
       }
       
       if (status.equalsIgnoreCase("Menikah")|| status.equalsIgnoreCase("Menikah dan Punya Anak ")){
           tunPasangan = (int)(0.1 * gajihPokok);
       }else {
           tunPasangan = 0;
    }
       
    tunAnak = (int)(0.05 * gajihPokok * jumAnak);
    tunjangan = tunPasangan + tunAnak;
    gajihBersih = gajihPokok + tunjangan;

       
       
        System.out.println("\n     Data Gaji Karyawan ");
        System.out.println("NIK\t\t\t: " + nik);
        System.out.println("Nama\t\t\t: " + nama);
        System.out.println("Golongan\t\t: " + kg);
        System.out.println("Status nikah\t\t: " + status);
        System.out.println("Jumlah Anak\t\t: " + jumAnak);
        System.out.println("Gaji Pokok\t\t: Rp" + gajihPokok);
        System.out.println("Tunjangan Pasangan\t: Rp" + tunPasangan);
        System.out.println("Tunjangan Anak\t\t: Rp" + tunAnak);
        System.out.println("Tunjangan\t\t: Rp" + tunjangan);
        System.out.println("Gaji Bersih\t\t: Rp" + gajihBersih);

        
    }
}
