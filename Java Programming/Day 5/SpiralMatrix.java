
public class SpiralMatrix {
    public static void main(String[] args) {

        int[][] arr={
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int top=0;
        int bottom=2;
        int left=0;
        int right=2;
        System.out.print("Spiral Order: [");

        while (top <=bottom && left <=right) {

    //top row
            for (int i=left ;i<=right; i++) {
                System.out.print(arr[top][i] + " ");
            }
            top++;

            //top to bottom
            for (int i=top; i<= bottom; i++) {
                System.out.print(arr[i][right] + " ");
            }
            right--;

            //bottom row 
            if (top<=bottom) {
                for (int i=right;i>=left;i--) {
                    System.out.print(arr[bottom][i]+ " ");
                }
                bottom--;
            }

            //left column 
            if (left<=right) {
                for (int i=bottom; i>=top; i--) {
                    System.out.print(arr[i][left] + " ");
                }
                left++;
            }
        }

        System.out.println("]");
    }
}
