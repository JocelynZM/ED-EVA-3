/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva3_3_busqueda_binaria;

import java.util.Scanner;

/**
 *
 * @author jozza
 */
public class EVA3_3_BUSQUEDA_BINARIA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
         
        int[] original;
          
        original = new int[10];
        double ini,fin,tiempo;
        /////////ARREGLO ORIGINAL/////////
        llenar(original);
        System.out.println("/////ARREGLO ORIGINAL//");
        imprimir(original);
        
         //SELECTION SORT
        System.out.println("///////SELECTION SORT/////////");

        selectionSort(original);
        System.out.println("ARREGLO ORDENADO: ");
        imprimir(original);
        
        //VALOR A BUSCAR
        Scanner captura = new Scanner(System.in);
        System.out.println("VALOR A BUSCAR: ");
        int val = captura.nextInt();
        System.out.println("VALOR EN LA POSICION "+ busquedaBinaria(original,val));
        
        
        


    }
     public static void llenar(int[] arreglo){
        
         for(int i = 0; i< arreglo.length; i++){
            
           arreglo[i] = (int)(Math.random()*100);
        }
        
        
        
    }
    
    
    
  
    public static void imprimir(int[] arreglo){
        
        for(int i = 0; i< arreglo.length; i++){
            
            System.out.print("[" + arreglo[i]+ "] ");
        }
        
        System.out.println("");
    }
    
     public static void selectionSort(int[] arreglo){
        
        for(int i=0;i<arreglo.length;i++){//CONTROLA LAS PASADAS
            
            int min = i;//CUANDO EMPIEZO, EL MAS PEQUEÑO ES EL PRIMER ELEMENTO
            
            for(int j=i+1;j<arreglo.length;j++){//BUSCA EL VALOR MAS PEQUEÑO
                
                if(arreglo[min] > arreglo[j])//NUEVO MINIMO
                
                    min=j; //GUARDAR NUEVA POSICION
                
            }
             //INTERCAMBIO O SWAP
             
             int temp = arreglo[min];
             arreglo[min] = arreglo[i];
            arreglo[i] = temp;
                
            }
        }
     
     
     public static int busquedaBinaria(int arreglo[], int valor){
         
         return busquedaBinariaRecu(arreglo,valor,0,arreglo.length-1);
         
         
         
     }
     
     private static int busquedaBinariaRecu(int arreglo[],int valor, int ini, int fin){
         
         int mitad = ini+((fin-ini) /2);//DETERMINA LA POSICION INTERMEDIA
         int posi = -1;//POR DEFAULT --> NO ENCONTRADO (-1 NO ES POSICION VALIDA)
         
         
         if(ini <=fin){
         
         if(valor> arreglo[mitad]){//NO ESTA --> BUSCAR DEL LADO DERECHO
             busquedaBinariaRecu(arreglo,valor,mitad+1,fin);
         }
         
         else if(valor< arreglo[mitad]){//NO ESTA --> BUSCAR DEL LADO IZQUIERDO 
             busquedaBinariaRecu(arreglo,valor,ini,mitad-1);
         }
         else{//LO ENCONTRE
             posi = mitad;
            
         }
         
         
         }
         
         return posi;//REGRESO LA POSCION DEL ELEMENTO
         
         
     }
     
     
     
    
    
    
    
}
