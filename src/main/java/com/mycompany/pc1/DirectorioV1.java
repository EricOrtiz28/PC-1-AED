
package com.mycompany.pc1;
public class DirectorioV1 implements Directorio{
    private static final int  DEFAULT_SIZE = 25;
    private static final int  NOT_FOUND    = -1;
    private Persona[]   entry;

    public Persona[] getEntry() {
        return entry;
    }

    public void setEntry(Persona[] entry) {
        this.entry = entry;
    }
    private int        count;
    
    public DirectorioV1( )
    {
        this( DEFAULT_SIZE );
    }

    public DirectorioV1( int size )
    {
        count = 0;
        if (size <= 0 ) { //valor invalido, usa default
            throw new IllegalArgumentException("Tamaño debe ser positivo");
        }
        entry = new Persona[size];        
    }

    public void add( Persona newPersona )
    {
        if (count == entry.length) {
            enlarge( );
        }        
        entry[count] = newPersona;
        count++;
    }

    public boolean delete( String searchName )
    {
        boolean    status;
        int        loc;
        loc = findIndex( searchName );
        if (loc == NOT_FOUND) {
            status = false;
        }
        else {
            entry[loc] = entry[count-1];
            status = true;
            count--;        
        }
        return status;
    }

    public Persona search( String searchName )
    {
        Persona foundPersona;
        int         loc = 0;
        while ( loc < count &&
                !searchName.equals( entry[loc].getName() ) ) {
            loc++;
        }
        if (loc == count) {
            foundPersona = null;
        }
        else {
            foundPersona = entry[loc];
        }
        return foundPersona;
    }
    
    public Persona searchbinary( Persona persona, int attribute  )
    {
        Persona foundPersona=null;        
        int start = 0;
        int end = entry.length -1;
        while (start <= end) {
            int middle = start + (end-start)/2;             
                        
            if(persona.compareTo(entry[middle],attribute) < 0){
                end = middle - 1;
            }
            else if(persona.compareTo(entry[middle],attribute) > 0){
                start = middle + 1;
            }
            else{
                foundPersona=entry[middle];                
                return foundPersona;
            }
        }        
        return foundPersona;
    }    
    
    public Integer searchbinary( Integer[] X, int target)
    {        
        int start = 0;
        int end = X.length -1;
        while (start <= end) {
            int middle = start + (end-start)/2;             
            System.out.println("Valor alto: "+ end);
            System.out.println("Valor bajo: " + start);
            System.out.println("Medio: "+ middle);
            System.out.println("Valores a comparar: " + target + " y "+ X[middle]);
                        
            if(target < X[middle]){
                end = middle - 1;
            }
            else if(target > X[middle]){
                start = middle + 1;
            }
            else{                
                return middle;
            }
        }        
        return -1;
    }  

    public Persona[ ] sort ( int attribute ) {
        if (!(attribute == Persona.NAME || attribute == Persona.AGE) ) {
            throw new IllegalArgumentException( );
        }
        Persona[ ] sortedList = new Persona[ count ];
        Persona p1, p2, temp;
        //copiamos las referencias a la lista ordenada
        for (int i = 0; i < count; i++) {
            sortedList[i] = entry[i];
        }
        //establecemos el atributo de comparacion
        entry[0].setCompareAttribute( attribute );
        //iniciamos el ordenamiento metodo de la burbuja en sortedList
        int       bottom, comparisonResult;
        boolean   exchanged = true;
        bottom = sortedList.length - 2;
        while ( exchanged )  {
            exchanged = false;
            for (int i = 0; i <= bottom; i++) {
                p1 = sortedList[i];
                p2 = sortedList[i+1];
               // comparisonResult = p1.compareTo( p2, attribute );
                comparisonResult = p1.compareTo( p2 );
                if ( comparisonResult > 0 ) { //p1 es mayor que p2, intercambiar
                    sortedList[i]    = p2;    
                    sortedList[i+1]  = p1;
                    exchanged  = true; //exchange is made
                }
            }
            bottom--;
        }
        return sortedList;
    }
    
    public Persona[ ] shellsort (  Persona[] persona, int attribute){
        if (!(attribute == Persona.NAME) ) {
            throw new IllegalArgumentException( );
        }
        Ordenamiento o = new Ordenamiento();
        return o.ShellSort(persona, attribute);    
    }

    public Persona[ ] quicksort ( Persona[] persona, int attribute ){
        if (!(attribute == Persona.NAME) ) {
            throw new IllegalArgumentException( );
        }
        Ordenamiento o = new Ordenamiento();
        return o.QuickSort(persona, attribute,0,persona.length-1);  
    }
    
    public Persona[ ] mergesort ( Persona[] persona, int attribute ){
        if (!(attribute == Persona.NAME) ) {
            throw new IllegalArgumentException( );
        }
        Ordenamiento o = new Ordenamiento();
        return o.MergeSort(persona, attribute);  
    }
    
    public Persona[ ] heapsort ( Persona[] persona, int attribute ){
        if (!(attribute == Persona.NAME) ) {
            throw new IllegalArgumentException( );
        }
        Ordenamiento o = new Ordenamiento();
        return o.HeapSort(persona, attribute);  
    }
    
    private void enlarge( )
    {        
        int newLength = (int) (1.5 * entry.length);
        Persona[] temp = new Persona[newLength];        
        for (int i = 0; i < entry.length; i++) {
            temp[i] = entry[i];
        }        
        entry = temp;   
    }

    private int findIndex( String searchName )
    {
        int loc = 0;
        while ( loc < count &&
                !searchName.equals( entry[loc].getName() ) ) {
            loc++;
        }
        if (loc == count) {
            loc = NOT_FOUND;
        }
        return loc;
    }

    
}
