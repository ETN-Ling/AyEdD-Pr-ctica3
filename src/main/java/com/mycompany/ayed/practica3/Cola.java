package com.mycompany.ayed.practica3;

public class Cola <T>{
    private int inicio,fin,max;
    private T[]cola;
    
    public Cola(){
        this.cola=(T[])new Object[160];
        this.max=160;
        this.inicio=-1;
        this.fin=-1;
    }
    
    public Cola(int max){
        this.cola=(T[])new Object[max];
        this.max=max;
        this.inicio=-1;
        this.fin=-1;
    }
    
    public void insertar(T objeto){
        if((fin==max-1&&inicio==0)||(fin+1)==inicio){
            System.out.println("Desbordamiento");
        }else{
            if(fin==max-1){
                fin=0;
            }else{
                fin=fin+1;
            }
            cola[fin]=objeto;
            if(inicio==-1){
                inicio=0;
            }
        }
    }
    
    public T eliminar(){
        T objeto=null;
        if(inicio==-1){
            System.out.println("Subdesbordamiento");
        }else{
            objeto=cola[inicio];
            if(inicio==fin){
                inicio=-1;
                fin=-1;              
            }else{
                if(inicio==max-1){
                    inicio=0;
                }else{
                    inicio=inicio+1;
                }
            }
        }
        return objeto;
    }
    
    public int getTamaño() {
        if(inicio==-1) {
            return 0;
        } else if(fin>=inicio) {
            return fin-inicio+1;
        } else {
            return (max-inicio+fin+1);
        }
    }
    
    public T getPrimerElemento(){
        T objeto=cola[inicio];
        return objeto;
    }
}