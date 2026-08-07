
package com.mycompany.pc1;

public interface Directorio {
    public Persona[] getEntry();
    public void setEntry(Persona[] entry);
    public void add( Persona newPersona );
    public boolean delete( String searchName );
    public Persona search( String searchName );   
    public Persona searchbinary( Persona persona, int attribute);   
    public Integer searchbinary( Integer[] X, int target);   
    public Persona[ ] sort ( int attribute );    
    public Persona[ ] shellsort (  Persona[] persona, int attribute);    
    public Persona[ ] quicksort ( Persona[] persona, int attribute );    
    public Persona[ ] mergesort ( Persona[] persona, int attribute );    
    public Persona[ ] heapsort ( Persona[] persona, int attribute );        
}

