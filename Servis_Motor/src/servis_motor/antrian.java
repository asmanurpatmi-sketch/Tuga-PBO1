/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servis_motor;
import java.util.ArrayList;
/**
 *
 * @author USER
 */
public class antrian extends riwayat_servis_motor {

    private ArrayList<String> idAntrian;
    private ArrayList<String> namaUser;
    private ArrayList<String> jenisLayanan;
    private ArrayList<String> status;

    public antrian(){

        idAntrian = new ArrayList<>();
        namaUser = new ArrayList<>();
        jenisLayanan = new ArrayList<>();
        status = new ArrayList<>();

    }

    public void inputIdAntrian(String id){
        idAntrian.add(id);
    }

    public void inputNamaUser(String nama){
        namaUser.add(nama);
    }

    public void inputJenisLayanan(String layanan){
        jenisLayanan.add(layanan);
    }

    public void inputStatus(String sts){
        status.add(sts);
    }

    public ArrayList<String> listIdAntrian(){
        return idAntrian;
    }

    public ArrayList<String> listNamaUser(){
        return namaUser;
    }

    public ArrayList<String> listJenisLayanan(){
        return jenisLayanan;
    }

    public ArrayList<String> listStatus(){
        return status;
    }
}