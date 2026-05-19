/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum30042026;

/**
 *
 * @author HP
 */
public class pesawat extends udara{
    private int muatan;
    
    public pesawat(){
        
    }
    public pesawat (String nama, int tahunProduksi, Boolean mesin, int muatan){
        super(nama, tahunProduksi, mesin);
        this.muatan=muatan;
    }
    public int getMuatan(){
        return muatan;
    }
    public void setMuatan(int muatan){
        this.muatan=muatan;
    }
    public void reset(String nama, int tahunProduksi, boolean mesin, int muatan){
        setNama(nama);
        setTahunProduksi(tahunProduksi);
        setMesin(mesin);
        setMuatan(muatan);
    }
    public String kategori (int muatan){
        if (muatan<=50)
            return "kecil";
        else if (muatan<=150)
            return"sedang";
        else
            return"besar";
    }
    @Override
    public void cetak (){
        super.cetak();
        System.out.println("muatan"+muatan+"penumpang");
        System.out.println("kategori"+kategori(muatan));
    }
    
}
