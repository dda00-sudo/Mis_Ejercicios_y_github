package MIO;

import java.util.ArrayList;
import java.util.Arrays;


public class Space {
    static final int NTAULER = UtilitatsConsola.llegirSencer("Mida del tauler: ");
    static final int NALIENS = UtilitatsConsola.llegirSencer("Numero de Aliens: ");
    static final char SIMBOL_BUIT = ' ';
    static final char SIMBOL_NAVE = 'O';
    static final char SIMBOL_ALIEN = '*';
    static final char SIMBOL_GUN = '.';
    static final char SIMBOL_EXPLO = 'X';
    //static int[] EXPLOSION= null;
    
    public static void main(String[] args) {
        char[][] tauler = new char[NTAULER][NTAULER];  // tauler del joc
        int[] nave = new int[2];  // posició {fila,columna} del nave
        ArrayList<int[]> aliens = new ArrayList<>();
        ArrayList<int[]> aliensMuertos = new ArrayList<>();
        ArrayList<int[]> disparo = new ArrayList<>();
        int accio;
        
        
        // Emplena el tauler amb el nave i les fulles
        inicialitzaJoc(tauler, nave, aliens);
        
        do {
            // Mostra el tauler
            UtilitatsArrays.mostraArray(nave);
            
            mostraTauler(tauler,aliens,nave,aliensMuertos,disparo);
            
            // Cambia la posició del nave
            accio = UtilitatsConsola.llegirSencer("ACCIONS: 4:ESQUERRA, 6:DRETA, 9:DISPARAR; 0:SORTIR: ");
            cambiaPosicio(tauler,nave,accio,aliens,aliensMuertos,disparo);
        } while (accio != 0);
    }
    
    public static void inicialitzaJoc(char[][] tauler, int[] nave,ArrayList<int[]> aliens) {
        // Generam una posició aleatòria pel nave
        int[] pos = UtilitatsArrays.generaArray(2, 0, NTAULER-1);
        nave[0] = 0;
        nave[1] = pos[1];
       
        // Col·loca NALIENS
        for (int i=0; i <NALIENS; i++) {//cuidado¡¡ < NO LLEVA =,sumaria uno mas
            boolean ok;
            // Col·loca alien        
            do {
                ok = true;
                pos = UtilitatsArrays.generaArray(2, 0, NTAULER-1);
                if (pos[0]>=4){
                    for(int j = 0; j < aliens.size(); j++ ){
                        if (Arrays.equals(pos, aliens.get(j))) {
                            ok=false;       
                            break;
                        }
                        
                    }
               } else
                    ok = false;
                
            } while (!ok);
            
            
            aliens.add(pos);
            // Situa alien en el tauler
            
        }
    }
    
    public static void cambiaPosicio(char[][] tauler, int[] nave, int accio,ArrayList<int[]> aliens,ArrayList<int[]> aliensMuertos,ArrayList<int[]> disparo) {
        // Calcula nova posició
        
        
        switch (accio) {
            case 4 -> nave[1] = (nave[1] == 0 ? NTAULER-1 : --nave[1]); // ESQ
            case 6 -> nave[1] = (nave[1] == NTAULER-1 ? 0 : ++nave[1]); // DRETA
            case 9 -> { 
                disparo.clear();
                for(int i = aliens.size()-1;i>=0;i--){
                     int[]alienPos = aliens.get(i);                   
                    if (nave[1] == alienPos[1]){
                       aliensMuertos.add(alienPos);                       
                      aliens.remove(i);                      
                    }     
                }
                //la estela del rayo
               for(int i = nave[0]+1;i<NTAULER;i++){
                   boolean hayAlien=false;
                   
                   for(int[]a:aliens){
                       if(a[0]==i&&a[1]==nave[1]){
                       hayAlien=true;
                       break;
                       }                   
                   }
                   
               if(!hayAlien){
                   disparo.add(new int[]{i,nave[1]});
               }
               
                
               }   
            
            }
        }
    }
    
    public static void mostraTauler(char[][] tauler, ArrayList<int[]> aliens, int[] nave,ArrayList<int[]> aliensMuertos,ArrayList<int[]>disparo) {// mostrar tabla
        
        for (int i = 0; i < NTAULER; i++) {   
            for (int j = 0; j < NTAULER; j++) {
                    tauler[i][j]=SIMBOL_BUIT;                                 
            }
        }
        
        tauler[nave[0]][nave[1]] = SIMBOL_NAVE;
        
        for (int[] a : aliens)
            tauler[a[0]][a[1]] = SIMBOL_ALIEN;
       
        for (int[] d : disparo)
            tauler[d[0]][d[1]] = SIMBOL_GUN;
        
        for (int[] x : aliensMuertos)
            tauler[x[0]][x[1]] = SIMBOL_EXPLO;
        
        
        
       // if(EXPLOSION!=null){
           // tauler[EXPLOSION[0]][EXPLOSION[1]]=SIMBOL_EXPLO;
       // }
        
        for (int i = 0; i < NTAULER; i++) {
            System.out.print('|');
            for (int j = 0; j < NTAULER; j++) {

                System.out.print(" " + tauler[i][j] + " ");
            }
            System.out.println("|");
        }
    }
    
}