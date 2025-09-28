package com.mycompany.ayed.practica3;
import java.util.*;

public class LavadoLógico {
    private int jornada=300; // Duración de la simulación en segundos reales
    private int incremento=1; // Velocidad de la simulación
    int tiempoActual = 0; // Tiempo transcurrido desde el inicio
    private int tiempoMinimo=2; // 2 segundos reales 
    private int tiempoMaximo=8; // 8 segundos reales 
    private int lineaMenor=1; //Variable para determinar la linea con menos autos;
    private Random random = new Random();
    
    public LavadoLógico(){
        
    }
    
    public void lavado(){
        int siguienteLlegada = tiempoMinimo + random.nextInt(tiempoMaximo - tiempoMinimo + 1);
        Auto auto;
        ColaPrioridad cp=new ColaPrioridad();
        Cola lavado=new Cola(3);
        Cola linea1=new Cola(4);
        Cola linea2=new Cola(4);
        Cola linea3=new Cola(4);
        Cola linea4=new Cola(4);
        Cola express=new Cola(5);
        Cola registro=new Cola();
        LavadoGráfico lg=new LavadoGráfico(this);
        lg.setVisible(true);
        for(int i=0;i<=4;i++){
            auto=new Auto();
            auto.setTamaño(getTamaño(1+random.nextInt(100)));
            auto.setServicio(getServicio(1+random.nextInt(10)));
            auto.setPreferente(getPrioridad(1+random.nextInt(10)));
            cp.insertar(auto);
        }
        while (tiempoActual < jornada) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Simulación interrumpida.");
                break;
            }

            tiempoActual=tiempoActual+incremento;
            if((jornada-tiempoActual)>=15){
                if (tiempoActual >= siguienteLlegada) {
                    System.out.println("Llegó un auto");
                    auto=new Auto();
                    auto.setTamaño(getTamaño(1+random.nextInt(100)));
                    auto.setServicio(getServicio(1+random.nextInt(10)));
                    auto.setPreferente(getPrioridad(1+random.nextInt(10)));
                    if(cp.getTamaño()!=10){
                        cp.insertar(auto);
                        lg.actualizarAcceso(cp);
                    }else{
                        //Aquí va el auto que no puede entrar
                    }
                    siguienteLlegada=tiempoActual+tiempoMinimo+random.nextInt(tiempoMaximo - tiempoMinimo + 1);
                }
            }
            if(!cp.estaVacia()){
                if(lavado.getTamaño()<3){
                    auto=cp.eliminar();
                    auto.setHorae(tiempoActual);
                    lavado.insertar(auto);
                    lg.actualizarAcceso(cp);
                    lg.actualizarLavado(lavado);
                }
            }
            if(lavado.getTamaño()!=0){
                auto=(Auto) lavado.getPrimerElemento();
                if(tiempoActual-auto.getHorae()>=3){
                    auto=(Auto)lavado.eliminar();
                    auto.setHorae(tiempoActual);
                    if(auto.getServicio()==1){
                        if(!lineasLlenas(linea1,linea2,linea3,linea4)){
                            switch(determinarLineaMenor(linea1,linea2,linea3,linea4)){
                                case 1:
                                    linea1.insertar(auto);
                                    lg.actualizarLínea1(linea1);
                                    lg.actualizarLavado(lavado);
                                    break;
                                case 2:
                                    linea2.insertar(auto);
                                    lg.actualizarLínea2(linea2);
                                    lg.actualizarLavado(lavado);
                                    break;
                                case 3:
                                    linea3.insertar(auto);
                                    lg.actualizarLínea3(linea3);
                                    lg.actualizarLavado(lavado);
                                    break;
                                case 4:
                                    linea4.insertar(auto);
                                    lg.actualizarLínea4(linea4);
                                    lg.actualizarLavado(lavado);
                                    break;                     
                            }
                        }
                    }else if(auto.getServicio()==2){
                        express.insertar(auto);
                        lg.actualizarExpress(express);
                        lg.actualizarLavado(lavado);
                    }
                }
            }
            
            if(linea1.getTamaño()!=0){
                auto=(Auto) linea1.getPrimerElemento();
                if(autoListo(auto)){
                    auto=(Auto) linea1.eliminar();
                    auto.setHoras(getHora(tiempoActual));
                    auto.setMins(getMinuto(tiempoActual));
                    lg.actualizarLínea1(linea1);
                    registro.insertar(auto);
                    System.out.println("Auto saliendo del Autolavado");
                }
            }
            if(linea2.getTamaño()!=0){
                auto=(Auto) linea2.getPrimerElemento();
                if(autoListo(auto)){
                    auto=(Auto) linea2.eliminar();
                    auto.setHoras(getHora(tiempoActual));
                    auto.setMins(getMinuto(tiempoActual));
                    lg.actualizarLínea2(linea2);
                    registro.insertar(auto);
                    System.out.println("Auto saliendo del Autolavado");
                }
            }
            if(linea3.getTamaño()!=0){
                auto=(Auto) linea3.getPrimerElemento();
                if(autoListo(auto)){
                    auto=(Auto) linea3.eliminar();
                    auto.setHoras(getHora(tiempoActual));
                    auto.setMins(getMinuto(tiempoActual));
                    lg.actualizarLínea3(linea3);
                    registro.insertar(auto);
                    System.out.println("Auto saliendo del Autolavado");
                }
            }
            if(linea4.getTamaño()!=0){
                auto=(Auto) linea4.getPrimerElemento();
                if(autoListo(auto)){
                    auto=(Auto) linea4.eliminar();
                    auto.setHoras(getHora(tiempoActual));
                    auto.setMins(getMinuto(tiempoActual));
                    lg.actualizarLínea4(linea4);
                    registro.insertar(auto);
                    System.out.println("Auto saliendo del Autolavado");
                }
            }
            if(express.getTamaño()!=0){
                auto=(Auto) express.getPrimerElemento();
                if(tiempoActual-auto.getHorae()>=3){
                    auto=(Auto) express.eliminar();
                    auto.setHoras(getHora(tiempoActual));
                    auto.setMins(getMinuto(tiempoActual));
                    lg.actualizarExpress(express);
                    registro.insertar(auto);
                    System.out.println("Auto saliendo del Autolavado");
                }
            }
            
            lg.actualizarHora(getHora(tiempoActual),getMinuto(tiempoActual));
            System.out.println(" ");
            if(getMinuto(tiempoActual)>10){
                System.out.println("Estado de las colas a la hora "+getHora(tiempoActual)+":"+getMinuto(tiempoActual)+" :");
            }else{
                System.out.println("Estado de las colas a la hora "+getHora(tiempoActual)+":0"+getMinuto(tiempoActual)+" :");
            }
            System.out.println("Linea de Acceso:"+cp.getTamaño());
            System.out.println("Cola de lavado:"+lavado.getTamaño());
            System.out.println("Línea de secado 1:"+linea1.getTamaño());
            System.out.println("Línea de secado 2:"+linea2.getTamaño());
            System.out.println("Línea de secado 3:"+linea3.getTamaño());
            System.out.println("Línea de secado 4:"+linea4.getTamaño());
            System.out.println("Línea de secado express:"+express.getTamaño());
            System.out.println(" ");
            
        }
        System.out.println("Fin de la jornada.");
        System.out.println(" ");
        System.out.println("Registro del día");
        Registro r=new Registro();
        r.mostrarRegistro(registro);
        r.setVisible(true);
        int tamaño=registro.getTamaño();
        for(int i=0;i<tamaño;i++){
            auto=(Auto) registro.eliminar();
            System.out.println("Datos del auto; Tamaño:"+auto.getTamaño()+" Servicio:"+auto.getServicio()+" Preferencia:"+auto.getPreferente());
        }
    }
    
    public String getTamaño(int t){
        String tamaño="";
        if(t<=50){
            tamaño="pequeño";
            return tamaño;
        }else if(t>50&&t<=85){
            tamaño="mediano";
            return tamaño;
        }else if(t>85){
            tamaño="grande";
            return tamaño;
            }
        return tamaño;
    }
    
    public int getServicio(int s){
        int servicio=0;
        if(s<=8){
            servicio=1;
            return servicio;
        }else if(s>8){
            servicio=2;
            return servicio;
        }
        return servicio;
    }
    
    public boolean getPrioridad(int p){
        boolean prioridad=false;
        if(p<=8){
            prioridad=false;
            return prioridad;
        }else if(p>8){
            prioridad=true;
            return prioridad;
        }
        return prioridad;
    }
    
    public int determinarLineaMenor(Cola a,Cola b, Cola c, Cola d){
        int[] tamaños = { a.getTamaño(), b.getTamaño(), c.getTamaño(), d.getTamaño() };
        int lineaMenor=1;
        int menor=4;
        for(int i=0;i<tamaños.length;i++){
            if (tamaños[i] < menor) {
                menor = tamaños[i];
                lineaMenor=i+1;
            }
        }
        return lineaMenor;
    }
    
    public boolean lineasLlenas(Cola a,Cola b, Cola c, Cola d){
        if(a.getTamaño()==3&&b.getTamaño()==3&&c.getTamaño()==3&&d.getTamaño()==3){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean autoListo(Auto auto){
        String tamaño=auto.getTamaño();
        boolean listo=false;
        switch(tamaño){
            case "pequeño":
                if(tiempoActual-auto.getHorae()>=5)
                    listo=true;
                break;
            case "mediano":
                if(tiempoActual-auto.getHorae()>=7)
                    listo=true;
                break;
            case "grande":
                if(tiempoActual-auto.getHorae()>=10)
                    listo=true;
                break;
        }
        return listo;
    }
    public int getHora(int t){
        int hora=(480+t)/60;   
        return hora;
    }
    
    public int getMinuto(int t){
        int minuto=t%60;   
        return minuto;
    }
    
    public void setIncremento(int i){
        this.incremento=i;
    }
    
    public int getIncremento(){
        return incremento;
    }
}
