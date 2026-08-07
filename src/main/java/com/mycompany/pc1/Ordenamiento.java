
package com.mycompany.pc1;

public class Ordenamiento {    
     //Metodo de Ordenamiento Shell
     public Persona[] ShellSort(Persona[] X, int attribute)
     {        
        int salto,N,j,k;      
        N=X.length;
        salto=N/2;
        while(salto>0)
        {
            for(int i=salto;i<N;i++)
            {
                j=i-salto;
                while(j>=0)
                {
                    k=j+salto;                    
                    if(X[j].compareTo(X[k],attribute) <= 0)                        
                        j=0;
                    else
                    {                         
                        Intercambio(X,j,k);                        
                    }
                    j=j-salto;
                }
            }
            salto=salto/2;
        }       
        return X;
     }
     
     public Persona[] QuickSort(Persona[] X, int attribute, int start, int end) {        
        if (start < end) {
                int pIndex = QuickSortPartition(X, attribute, start, end);
                QuickSort(X, attribute, start, pIndex - 1);
                QuickSort(X, attribute, pIndex + 1, end);
        }        
        return X;
    }

    private int QuickSortPartition(Persona[] X, int attribute, int start, int end) {
        Persona pivot = X[end];
        int pIndex = start;
        for (int i = start; i < end; i++) {
            if (pivot.compareTo(X[i],attribute) > 0){                    
                Intercambio(X, i, pIndex);
                pIndex++;
            }
        }
        Intercambio(X, pIndex, end);
        return pIndex;
    }  
    
    
    public Persona[] MergeSort(Persona[] X, int attribute) {        
        int n = X.length;
        if (n < 2)
                return X;
        int mid = n / 2;
        Persona[] left = new Persona[mid];
        Persona[] right = new Persona[n - mid];
        for (int i = 0; i < mid; i++)
            left[i] = X[i];
        for (int i = mid; i < n; i++)
            right[i - mid] = X[i];
        MergeSort(left, attribute);
        MergeSort(right, attribute);
        Merge(X,left, right,attribute);  
        return X;
    }

    private void Merge(Persona[] X, Persona[] left, Persona[] right, int attribute) 
    {
        int nL = left.length;
        int nR = right.length;
        int i = 0, j = 0, k = 0;
        while (i < nL && j < nR) {
            if (left[i].compareTo(right[j],attribute) <= 0) {                
                    X[k] = left[i];
                    i++;
            } else {
                    X[k] = right[j];
                    j++;
            }
            k++;
        }
        while (i < nL) {
            X[k] = left[i];
            i++;
            k++;
        }
        while (j < nR) {
            X[k] = right[j];
            j++;
            k++;
        }
    }
    
    //Metodo de Ordenamiento HeapSort
    public Persona[] HeapSort(Persona[] X, int attribute)    {          
        Persona[] Y=new Persona[X.length];
        HeapSortConstruct(X,attribute); //fase de construccion: construye el heap   
        Y=HeapSortExtract(X,attribute); //fase de extraccion: extrae nodos raiz        
        return Y;
    }
     
    private void HeapSortConstruct(Persona[] X, int attribute)             
    {
        int     current, maxChildIndex;
        boolean hecho;        
        for (int i = (X.length-2) / 2; i >= 0; i--) {            
            current = i;
            hecho    = false;            
            while ( !hecho ) {                
                if ( 2*current+1 > X.length-1 ) {
                    //nodo actual no tiene hijos, termina
                    hecho = true;
                }
                else {
                    //el nodo actual tiene al menos un hijo, obtenga el índice del hijo más grande
                    maxChildIndex = HeapSortMaxChild(X,attribute,current, X.length-1 );                    
                    if ( X[current].compareTo(X[maxChildIndex],attribute) < 0 ) {                          
                        Intercambio( X,current, maxChildIndex );
                        current = maxChildIndex;
                    }
                    else { //la restricción de la relación de valor se cumple, terminar                        
                        hecho = true;
                    }
                }
            }
        }
    }
    
    private Persona[] HeapSortExtract(Persona[] X, int attribute)
    {
        int     current, maxChildIndex;
        boolean hecho;
        Persona[] Y= new Persona[X.length];//sortedList                
        for (int i = X.length-1; i >= 0; i--) {            
            //remover data del nodo raiz
            Y[i] = X[ 0 ];            
            //mover el ultimo nodo a la raiz
            X[ 0 ] = X[i];            
            //reconstruir
            current = 0;
            hecho    = false;            
            while ( !hecho ) {                
                if ( 2*current+1 > i ) {
                    //si actual nodo no tiene hijos, deternerse
                    hecho = true;
                }
                else {
                    //si nodo actual tiene al menos un hijo, obtener el indice del hijo mas grande
                    maxChildIndex = HeapSortMaxChild(X,attribute,current, i );                    
                    if ( X[current].compareTo(X[maxChildIndex],attribute) < 0 ) {   
                        Intercambio( X,current, maxChildIndex );
                        current = maxChildIndex;
                    }
                    else { //la restricción de la relación de valor se cumple, terminar   
                        hecho = true;
                    }
                }
            }
            //testPrint( size ); //TEMP        
        }
        return Y;
    }
    
    private int HeapSortMaxChild(Persona[] X,int attribute,int loc, int end )
    {   //Precondition: nodo de la ubicacion tiene al menos un hijo, //Iz=leftChildIndex,Der=rightChildIndex
        int result, Izq,Der;        
        Der = 2*loc + 2;
        Izq  = 2*loc + 1;        
        if ( Der <= end &&
             X[Izq].compareTo(X[Der],attribute) < 0) {
            
            result = Der;
        }
        else {
            result = Izq;
        }       
        return result;
    }
    
    private void Intercambio(Persona[] X, int p, int q) {
        Persona temp = X[p];
        X[p] = X[q];
        X[q] = temp;
    }
}