    
package com.mycompany.pc1;

import javax.swing.JOptionPane;


public class Solucionario1pc {
    public static void main(String[] args) {
        Solucionario1pc test = new Solucionario1pc();
        test.start();        
    }
    
     private void start( ) {
        String[] name = {"mono","gato","abeja",
                        "murcielago","anguila","perro",
                        "ñu","yak","zorro","vaca",
                        "gallina","garrapata","hombre"};        
        Directorio ab=null;       

        int version = Integer.parseInt(
                        JOptionPane.showInputDialog(null,"Solucion #:"));

        switch (version) {
            case 1:  solucion1(new DirectorioV1()); break;
            case 2:  ab=cargadata(name, new DirectorioV1(13));                      
                     solucion2(ab,ab.getEntry());
                     break;
            case 3:  ab=cargadata(name, new DirectorioV1(13));                      
                     solucion3(ab,ab.getEntry());
                     break;              
            default: break;
        } 
    }
     
    public void solucion1(Directorio ab){        
        Integer[] lista = {10, 15, 25, 30, 33, 34, 46, 55, 78, 84, 96, 99};
        System.out.println( "solucion 1");
        System.out.println( "Valores iniciales de la lista");        
        for (int i = 0; i < lista.length; i++) {
          System.out.print( lista[i]+" , " );
        }   
        System.out.println( " ");
        Integer index = ab.searchbinary(lista, 23);
        if (index!=-1)
            System.out.println("Index del elemento buscado: "+ index);
        else 
            System.out.println("El numero buscado no encuentra en la lista");
    }    
    
    public Directorio cargadata(String[] name, Directorio ab){        
        Persona p;
        for (int i = 0; i < name.length; i++) {
            p = new Persona(name[i], random(10, 50),
                            random(0,1)==0?'M':'F'); //if(random(0,1) ==0) 'M' else 'F'
            ab.add(p);
        }
        Persona[] originlist = ab.getEntry();//reservamos la lista origen
        //visualizando los datos origen        
        System.out.println( "Valores iniciales de la lista");        
        for (int i = 0; i < originlist.length; i++) {
            System.out.println( originlist[i].toString( ) );
        }
        return ab;
    }
    
    public void solucion2(Directorio ab,Persona[] originlist){
        Persona[] sortedlist;
        Persona p,result;    
        System.out.println(" ");
        System.out.println("Solucion 2 ");
        System.out.println(" ");
        
        //Aplicando busqueda binaria por nombre
        System.out.println(" ");
        System.out.println("busqueda binaria por nombre ");
        System.out.println(" ");        
        //Redefiniendo la lista origen
        ab.setEntry(originlist); 
        //Ordenando la lista por edad
        sortedlist=null;
        sortedlist = ab.sort( Persona.NAME );
        for (int i = 0; i < sortedlist.length; i++) {
            System.out.println( sortedlist[i].toString( ) );
        }        
        ab.setEntry(sortedlist);                
        p = new Persona("mono",19,'M');        
        System.out.println("El nombre a buscar es: "+p.getName());
        result=ab.searchbinary(p, Persona.NAME);        
        if (result!=null)
            System.out.println(result.toString( ));
        else
            System.out.println("El valor buscado no se encontro en la lista");
        
        //Aplicando busqueda binaria por edad
        System.out.println(" ");
        System.out.println("busqueda binaria por edad ");
        System.out.println(" ");
        //Redefiniendo la lista origen
        ab.setEntry(originlist); 
        //Ordenando la lista por edad
        sortedlist=null;
        sortedlist = ab.sort( Persona.AGE );
        for (int i = 0; i < sortedlist.length; i++) {
            System.out.println( sortedlist[i].toString( ) );
        }
        //persona a buscar por edad
        ab.setEntry(sortedlist);
        p = new Persona("mono",19,'M');
        System.out.println("La edad a buscar es: "+p.getAge());
        result=ab.searchbinary(p,Persona.AGE);
        if (result!=null)
            System.out.println(result.toString( ));
        else
            System.out.println("El valor buscado no se encontro en la lista");
    }
    
    public void solucion3(Directorio ab,Persona[] originlist){
        Persona[] sortedlist;        
        System.out.println(" ");
        System.out.println("Solucion 3 ");
        System.out.println(" ");
        //Test de shellsort
        System.out.println(" ");          
        System.out.println("Test de shellsort, por nombre");          
        System.out.println(" ");   
        ab.setEntry(originlist);          
        sortedlist=ab.shellsort(originlist, Persona.NAME);          
        for (int i = 0; i < sortedlist.length; i++) {
          System.out.println( sortedlist[i].toString( ) );
        }        
          
        //Test de quicksort
        System.out.println(" ");          
        System.out.println("Test de quicksort, por nombre");          
        System.out.println(" ");   
        ab.setEntry(originlist);
        sortedlist=null;
        sortedlist=ab.quicksort(originlist, Persona.NAME);          
        for (int i = 0; i < sortedlist.length; i++) {
          System.out.println( sortedlist[i].toString( ) );
        }     
          
        //Test de mergesort
        System.out.println(" ");          
        System.out.println("Test de mergesort, por nombre");          
        System.out.println(" ");   
        ab.setEntry(originlist);
        sortedlist=null;
        sortedlist=ab.mergesort(originlist, Persona.NAME);          
        for (int i = 0; i < sortedlist.length; i++) {
          System.out.println( sortedlist[i].toString( ) );
        }   
          
        //Test de heapsort
        System.out.println(" ");          
        System.out.println("Test de heapsort, por nombre");          
        System.out.println(" ");  
        ab.setEntry(originlist);        
        sortedlist=null;
        sortedlist=ab.heapsort(originlist, Persona.NAME);          
        for (int i = 0; i < sortedlist.length; i++) {
          System.out.println( sortedlist[i].toString( ) );
        }  
        
    }
    private int random(int low, int high) {
        return (int) Math.floor(Math.random() * (high - low + 1))
                      + low;
    }
}