public class Arreglos2Dimensiones {
    public static void main(String[] args) {

        int [][] calif= new int [9][41]; // columnas, filas
        String [][] materia= new String[1][41];

        for(int i=0; i<calif.length;i++){
            for (int j=0; j<calif.length;j++){
                calif [i] [j] = 5;
            }
        }

    }
}
