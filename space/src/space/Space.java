package space;

import java.util.ArrayList;
import java.util.Arrays;


public class Space {
    static final int NTAULER = UtilitatsConsola.llegirSencer("Mida del tauler: ");
    static final int NALIENS = UtilitatsConsola.llegirSencer("Numero de Aliens: ");
    static final int SIMBOL_BUIT = ' ';
    static final int SIMBOL_NAVE = 'O';
    static final int SIMBOL_ALIEN = '*';
    
    public static void main(String[] args) {
        char[][] tauler = new char[NTAULER][NTAULER];  // tauler del joc
        int[] nave = new int[2];  // posició {fila,columna} del nave
        ArrayList<int[]> aliens = new ArrayList<>();
        int accio;
        
        // Emplena el tauler amb el nave i les fulles
        inicialitzaJoc(tauler, nave, aliens);
        
        do {
            // Mostra el tauler
            UtilitatsArrays.mostraArray(nave);
            
            mostraTauler(tauler);
            
            // Cambia la posició del nave
            accio = UtilitatsConsola.llegirSencer("ACCIONS: 8:ALT, 4:ESQUERRA, 6:DRETA, 2:BAIX; 0:SORTIR: ");
            cambiaPosicio(tauler,nave,accio,aliens);
        } while (accio != 0);
    }
    
    public static void inicialitzaJoc(int[][] tauler, int[] nave,ArrayList<int[]> aliens) {
        // Generam una posició aleatòria pel nave
        int[] pos = UtilitatsArrays.generaArray(2, 0, NTAULER-1);
        nave[0] = 0;
        nave[1] = pos[1];
        tauler[nave[0]][nave[1]] = SIMBOL_NAVE;
       
        // Col·loca NALIENS
        for (int i=0; i<=NALIENS; i++) {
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
            tauler[pos[0]][pos[1]] = SIMBOL_ALIEN;
            aliens.add(pos);
            // Situa alien en el tauler
            
        }
    }
    
    public static void cambiaPosicio(int[][] tauler, int[] nave, int accio,ArrayList<int[]> aliens) {
        tauler[nave[0]][nave[1]] = SIMBOL_BUIT;
        
        // Calcula nova posició
        switch (accio) {
            case 4 -> nave[1] = (nave[1] == 0 ? NTAULER-1 : --nave[1]); // ESQ
            case 6 -> nave[1] = (nave[1] == NTAULER-1 ? 0 : ++nave[1]); // DRETA
            case 9 -> { 
                for(int i=0; i < aliens.size(); i++){
                    int[] pos = aliens.get(i);
                    if (nave[1] == pos[1]){
                        aliens.remove(i);
                        tauler[pos[0]][pos[1]] = SIMBOL_BUIT;
                        
                    }
                }           
            }
        }
        tauler[nave[0]][nave[1]] = SIMBOL_NAVE;
    }
    
    public static void mostraTauler(int[][] tauler) {
        String car = "   ";
        for (int i = 0; i < NTAULER; i++) {
            System.out.print('|');
            for (int j = 0; j < NTAULER; j++) {
                switch (tauler[i][j]) {
                    case SIMBOL_BUIT -> car = "   ";
                    case SIMBOL_NAVE -> car = " O ";
                    case SIMBOL_ALIEN -> car = " * ";
                }
                System.out.print(car);
            }
            System.out.println("|");
        }
    }
    
}