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
public class user {
    
    private ArrayList<String> idUser;
    private ArrayList<String> namaUser;
    private ArrayList<String> noHp;
    private ArrayList<String> jenisMotor;

    public user(){

        idUser = new ArrayList<>();
        namaUser = new ArrayList<>();
        noHp = new ArrayList<>();
        jenisMotor = new ArrayList<>();

    }

    public void inputIdUser(String id){
        idUser.add(id);
    }

    public void inputNamaUser(String nama){
        namaUser.add(nama);
    }

    public void inputNoHp(String hp){
        noHp.add(hp);
    }

    public void inputJenisMotor(String motor){
        jenisMotor.add(motor);
    }

    public ArrayList<String> listIdUser(){
        return idUser;
    }

    public ArrayList<String> listNamaUser(){
        return namaUser;
    }

    public ArrayList<String> listNoHp(){
        return noHp;
    }

    public ArrayList<String> listJenisMotor(){
        return jenisMotor;
    }
}