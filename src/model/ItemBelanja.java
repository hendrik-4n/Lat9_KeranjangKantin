/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Vaulthen
 */
public class ItemBelanja {
    private String namaItem;
    private double harga;
    private int qty;

    public ItemBelanja(String namaItem, double harga, int qty) {
        this.namaItem = namaItem;
        this.harga = harga;
        this.qty = qty;
    }
    public String getNamaItem() {
        return namaItem;
    }
    public void setNamaItem(String namaItem) {
        this.namaItem = namaItem;
    }
    public double getHarga() {
        return harga;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }
    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        this.qty = qty;
    }
    // Method sesuai instruksi tugas
    public double getSubtotal() {
        return harga * qty;
    }
}
