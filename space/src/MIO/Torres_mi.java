package MIO;



public class Torres_mi {

    static int NTAULER;
    static int NTORRES;
    static final int SIMBOL_BUIT = 0;
    static final int SIMBOL_TORRE = 9;
    static final int SIMBOL_MATA = 1;
    static int[][] tauler;
    static int[] torre;

    public static void main(String[] args) {
        NTAULER = UtilitatsConsola.llegirSencer("Mida del tauler: ");
        NTORRES = UtilitatsConsola.llegirSencer("Nombre de torres: ");
        tauler = new int[NTAULER][NTAULER];  // matriu NTAULERxNTAULER
        int i = 0;

        while (i < NTORRES) {

            torre = afegeixTorre(tauler, torre);

            emplenaTauler(tauler, torre);
            mataTorre(tauler, torre);

            i++;
        }
        muestraMatrizSinCeros(tauler);
    }

    public static int[] afegeixTorre(int[][] tauler, int[] torre) {
        boolean oktorre;
        int[] nuevaTorre;

        do {
            oktorre = true;
            nuevaTorre = UtilitatsArrays.generaArray(2, 0, NTAULER - 1);
            if (tauler[nuevaTorre[0]][nuevaTorre[1]] == SIMBOL_TORRE) {
                oktorre = false;
            }

        } while (!oktorre);

        return nuevaTorre;

    }

    public static void emplenaTauler(int[][] tauler, int[] torre) {

        tauler[torre[0]][torre[1]] = SIMBOL_TORRE;

        /* for (int i = 0; i < NTAULER ; i++) {
            System.out.print('|');
            for (int j = 0; j < NTAULER; j++) 
                System.out.print(" " + tauler[i][j] + " ");
            System.out.println("|");
        }*/
    }

    public static void mataTorre(int[][] tauler, int[] torre) {
        for (int i = 0; i < NTAULER; i++) {
            if (tauler[torre[0]][i] != SIMBOL_TORRE) {
                tauler[torre[0]][i] = SIMBOL_MATA;
            } else if (i != torre[1]) {
                System.out.println("Torre (" + torre[0] + "," + torre[1] + ") mata a torre (" + torre[0] + "," + i + ")");
            }
        }
        for (int j = 0; j < NTAULER; j++) {
            if (tauler[j][torre[1]] != SIMBOL_TORRE) {
                tauler[j][torre[1]] = SIMBOL_MATA;
            } else if (j != torre[0]) {
                System.out.println("torre (" + torre[0] + "," + torre[1] + " ) mata a torre (" + j + "," + torre[1] + ")");
            }
        }

    }

    public static void muestraMatrizSinCeros(int[][] tauler) {
  
        for (int i = 0; i < tauler.length; i++) {
            System.out.print('|');
            for (int j = 0; j < tauler[i].length; j++) {
                if(tauler[i][j]==SIMBOL_BUIT){
                    System.out.print("   ");
                    }else{
                       System.out.print(" " + tauler[i][j] + " ");
                    }
                 
                }
               System.out.println("|");
            }
            
        }
      
        
       /* String separador = "  ";
        System.out.println('[');
        for (int i = 0; i < matriu.length; i++) {
            System.out.print(separador);
            UtilitatsArrays.mostraArray(matriu[i]);
            separador = ", ";
            

        }
        System.out.println(']');*/
    

}
