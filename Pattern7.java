/*
      1 
    2 1 2
  3 2 1 2 3
4 3 2 1 2 3 4
*/

//For number patterns start row from 1, for star patterns start row from 0
public class Pattern7 {
    public static void main(String[] args) {
        pattern7(4);
    }

    static void pattern7(int n) {
        for(int row = 1; row <= n; row++){

            for(int space = 0; space < n - row; space++){
                System.out.print("  ");
            }

            for(int col = row; col >= 1 ; col--){
                System.out.print(col + " ");
            }

            for(int col = 2; col <= row; col++){
                System.out.print(col + " ");
            }
            //one row printed, add new line
            System.out.println();
        }
    }
}
