public class prueba {
    public static void main(String[] args) {
        int arr[][]= new int [4][5];

        for(int i=0;i<arr.length;i++){
            for(int y=0;y<arr.length;y++){
                arr[i][y]=1;
                System.out.print(i+"-"+y+"="+arr[i][y]+" ");
            }
            System.out.println();
        }
    }
}
