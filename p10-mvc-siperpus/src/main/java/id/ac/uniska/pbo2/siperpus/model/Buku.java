/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/**
 *
 * @author LOQ
 */
public record Buku(int id, String kode, String judul, String penulis, int tahun,int stok) {
    
    public Buku denganId(int idbaru){
        return new Buku(idbaru, kode, judul, penulis, tahun, stok);
    }
    
    public Buku denganstok(int stokbaru){
        return new Buku(id, kode, judul, penulis, tahun, stokbaru);
    }
}
