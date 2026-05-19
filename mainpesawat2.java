/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class mainpesawat2 {
    public static void main (String []args){
        Scanner input = new Scanner(System.in);
        System.out.print("masukan jumlah pesawat");
        int jumlah = input.nextInt();
        input.nextLine();
        
        pesawat[] daftarPesawat = new pesawat[jumlah];
        
        for (int i = 0; i< jumlah; i++){
            System.out.println("\n=== input data pesawat ke-"+(i+1)+"===");
            
            System.out.print("nama pesawat:");
            String nama = input.nextLine();
            
            System.out.print("tahun produksi");
            int tahunProduksi = input.nextInt();
            
            System.out.print("menggunakan mesin? (truse/false)");
            boolean mesin= input.nextBoolean();
            
            System.out.print("muatan (jumlah penumpang)");
            int muatan = input.nextInt();
            input.nextLine();
            
            daftarPesawat [i]= new pesawat (nama, tahunProduksi, mesin, muatan);
        }
        
        System.out.println("\n===daftar pesawat===");
        System.out.println(">>pesawat  ke-1");
        daftarPesawat[0].cetak();
        
        int max = daftarPesawat[0].
        
        
        
        
        
    }
}
