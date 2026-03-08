/*
1
12
123
1234
12345
*/

public class Pattern4 {
    public static void main(String[] args) {
        pattern4(5);
    }

    static void pattern4(int n) {
        for(int row = 1; row <= n; row++){
            //for every row, run the column
            for(int col = 1; col <= row; col++){
                System.out.print(col + " ");   //print the column number
            }
            //one row printed, add new line
            System.out.println();
        }
    }
}