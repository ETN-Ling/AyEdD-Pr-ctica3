package com.mycompany.ayed.practica3;

public class Auto {
    private String tamaño;
    private int servicio;
    private boolean preferente;
    private int horaSalida;
    private int horaEntrada;
    private int minSalida;
    
    public Auto(){
        
    }
    
    public void setTamaño(String tamaño){
        this.tamaño=tamaño;
    }
    
    public void setServicio(int servicio){
        this.servicio=servicio;
    }
    
    public void setPreferente(boolean preferente){
        this.preferente=preferente;
    }
    
    public String getTamaño(){
        return tamaño;
    }
    
    public int getServicio(){
        return servicio;
    }
    
    public boolean getPreferente(){
        return preferente;
    }
    
   public void setHoras(int h){
       this.horaSalida=h;
   }
   
   public int getHoras(){
       return horaSalida;
   }
   
   public void setHorae(int h){
       this.horaEntrada=h;
   }
   
   public int getHorae(){
       return horaEntrada;
   }
   
   public void setMins(int s){
       this.minSalida=s;
   }
   
   public int getMins(){
       return minSalida;
   }
}
