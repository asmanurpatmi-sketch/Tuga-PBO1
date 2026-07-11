/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servis_motor;

/**
 *
 * @author USER
 */
public class riwayat_servis_motor {
 
    private double gantiOli;
    private double tuneUp;
    private double serviceRingan;

    public riwayat_servis_motor() {

    }

    public riwayat_servis_motor(double oli, double tune, double ringan) {
        this.gantiOli = oli;
        this.tuneUp = tune;
        this.serviceRingan = ringan;
    }

    public void inputGantiOli(double oli) {
        this.gantiOli = oli;
    }

    public double getGantiOli() {
        return this.gantiOli;
    }

    public void inputTuneUp(double tune) {
        this.tuneUp = tune;
    }

    public double getTuneUp() {
        return this.tuneUp;
    }

    public void inputServiceRingan(double ringan) {
        this.serviceRingan = ringan;
    }

    public double getServiceRingan() {
        return this.serviceRingan;
    }

    public double totalBiaya() {
        return getGantiOli() + getTuneUp() + getServiceRingan();
    }

    public String kategoriService() {

        String kategori = "";

        if(totalBiaya() >= 500000){
            kategori = "Premium";
        }
        else if(totalBiaya() >= 250000){
            kategori = "Menengah";
        }
        else{
            kategori = "Reguler";
        }

        return kategori;
    }
}