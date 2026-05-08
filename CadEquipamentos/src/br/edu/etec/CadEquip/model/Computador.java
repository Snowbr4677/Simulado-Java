/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.CadEquip.model;

/**
 *
 * @author Admin
 */
public class Computador extends Equipamentos{
    String Processador;
    
    public Computador(String Processador, String Nome, String Modelo) {
        super(Nome, Modelo);
        this.Processador = Processador;
    }
    
}
