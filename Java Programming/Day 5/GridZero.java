
public class GridZero{
    public static void main(String[] args) {
        int[][]arr={
            {1,1,1},
            {1,0,1},
            {1,1,1}
        };
        int rows=arr.length;
        int cols=arr[0].length;
        boolean[] zeroRows=new boolean[rows];
        boolean[] zeroCols=new boolean[cols];
        //original zeros find kr liye
        for (int i=0;i<rows;i++) {
            for (int j=0;j<cols;j++) {
                if (arr[i][j]==0) {
                    zeroRows[i]=true;
                    zeroCols[j]=true;
                }
            }
        }
        //rows and columns make zero
        for (int i=0;i<rows;i++) {
            for (int j=0;j<cols;j++) {

                if (zeroRows[i]||zeroCols[j]) {
                    arr[i][j]=0;
                }
            }
        }

        // Print updated matrix
        for (int i=0; i<rows;i++) {
            for (int j=0;j<cols;j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
