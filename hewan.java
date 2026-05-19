/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;

/**
 *
 * @author HP
 */
public class hewan {
    protected String nama;
    
    public hewan(String nama){
        this.nama=nama;
    }
    public void bersuara(){
        System.out.println("suara hewan");
    }
    public void tampilkanNama(){
        System.out.println("nama hewan:"+nama);
    }
}
