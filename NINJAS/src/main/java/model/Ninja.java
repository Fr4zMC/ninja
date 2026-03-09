/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author USER
 */
public class Ninja {
    private String nombre;
    private String rango;
    private int Chakra;
    private int experiencia;

    public Ninja(String nombre, String rango, int Chakra) {
        this.nombre = nombre;
        this.rango = rango;
        this.Chakra = Chakra;
        this.experiencia=0;
    }

    public int calcularPoder() {
        if(rango.equalsIgnoreCase("Chunnin")){
              return Chakra*2+experiencia;
        }
        return Chakra+experiencia;
              }
public void ganarExperiencia(int puntos){
    experiencia+=puntos;
    
}

    public String getNombre() {
        return nombre;
    }
         public void mostrarInfo(){
             System.out.println(nombre+"Rango"+rango+"Chakra"+Chakra+"Exp"+experiencia+"Poder"+calcularPoder());
         }
}
