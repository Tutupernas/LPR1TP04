/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lpr1t4;

/**
 *
 * @author TUTU
 */
public class LPR1T4 {

    public static void main(String[] args) {
        System.out.println("--- Teste Construtor Vazio ---");
        Data d1 = new Data();
        System.out.println("Formato 1: " + d1.mostral());
        System.out.println("Formato 2: " + d1.mostra2());
        System.out.println("Bissexto: " + d1.bissexto());
        System.out.println("Dias passados: " + d1.diasTranscorridos());

        System.out.println("\n--- Teste Construtor com Parametros ---");
        Data d2 = new Data(15, 6, 2026);
        System.out.println("Data 2: " + d2.mostral());

        System.out.println("\n--- Teste Altera Dia ---");
        d2.entraDia();
        System.out.println("Nova Data 2: " + d2.mostral());

        System.out.println("\n--- Teste Data Atual ---");
        d2.apresentaDataAtual();
    }
}
