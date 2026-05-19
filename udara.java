/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;

/**
 *
 * @author HP
 */
public class udara extends kendaraan{
    private boolean mesin;
    
    public udara(){
        super();
    }
    public udara(String nama, int tahunProduksi, boolean mesin) {
        super(nama, tahunProduksi);
        this.mesin = mesin;
    }
    public Boolean getMesin(){
        return mesin;
    }
    public void setMesin(Boolean mesin){
        this.mesin=mesin;
    }
    @Override
    public void cetak(){
        super.cetak();
        System.out.println("menggunakan mesin"+(mesin?"ya":"tidak"));
    }
}
