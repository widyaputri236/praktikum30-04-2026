/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;

/**
 *
 * @author HP
 */
public class anjing extends hewan{
    public anjing (String nama){
        super(nama);
    }
    @Override
    public void bersuara(){
        super.bersuara();
        System.out.println(nama+"suaranya guk..guk..");
    }
}
