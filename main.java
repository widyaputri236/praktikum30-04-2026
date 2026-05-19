/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;

/**
 *
 * @author HP
 */
public class main {
    public static void main (String []args ){
        hewan hewanUmum = new hewan ("makhluk ");
        kucing kucingku = new kucing ( "mimi ");
        anjing anjingku = new anjing ("boby ");
        
        hewanUmum.tampilkanNama();
        hewanUmum.bersuara();
        
        System.out.println();
        
        kucingku.tampilkanNama();
        kucingku.bersuara();
        
        System.out.println();
        
        anjingku.tampilkanNama();
        anjingku.bersuara();
    }
    
}
