/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankberaksi;

/**
 *
 * @author Diego
 */

class Bank {
    int saldo;

    public Bank(int saldo) {
        this.saldo = saldo;
    }

    public void getSaldo() {
        System.out.println("Saldo saat ini: Rp. " + saldo);
    }

    public void simpanUang(int jumlah) {
        saldo += jumlah;
        System.out.println("\nSimpan uang: Rp. " + jumlah);
        System.out.println("Saldo saat ini: Rp. " + saldo);
    }
 
    public void ambilUang(int jumlah) {
        saldo -= jumlah;
        System.out.println("\nAmbil uang: Rp. " + jumlah);
        System.out.println("Saldo saat ini: Rp. " + saldo);
    }
}

public class BankBeraksi {
    public static void main(String[] args) {
        Bank bankku = new Bank(100000);

        System.out.println("Selamat Datang di Bank ABC");
        bankku.getSaldo();             
        bankku.simpanUang(500000);     
        bankku.ambilUang(150000);      
    }
}


