/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.etec.CadEquip.model;

/**
 *
 * @author Admin
 */
public class Equipamentos {
    String Nome;
    String Modelo;
    
    public Equipamentos(String Nome, String Modelo){
        this.Nome = Nome;
        this.Modelo = Modelo;
    }

   public void exibirDados(){
       System.out.println("Equipamento: " + Nome + "| Modelo: " + Modelo);
   }
    
    
}
