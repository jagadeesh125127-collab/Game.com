import java.util.Arrays;
import java.util.Scanner;

enum Status{
    RED,BLUE,RED_WIN,BLUE_WIN
}

public class ModifiedConnect4 {
    public static void main(String[] args){

        System.out.println("*******************");
        System.out.println("Welcome to Connect4");
        System.out.println("*******************");

        System.out.println();
        
        char[][] board = new char[6][7];

        for(char[] chars : board){
            Arrays.fill(chars,' ');
        }
        display_board(board);
        Status status = Status.RED;
        int count = 0;

        Scanner scanner = new Scanner(System.in);

        while(true){

            int col = get_col(board,status,scanner) - 1;
            if(col == 98){
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println("The player Red is WIN......!");
                System.out.println("+++++++++++++++++++++++++++");
                break;
            }
            else if(col == 21){
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println("The player Blue is WIN......!");
                System.out.println("+++++++++++++++++++++++++++");
                break;
            }
            int row = insert(col,board,status);
            status = check_all(row,col,board,status);
            display_board(board);
            count += 1;


            if(status == Status.RED_WIN){
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println("The player Red is WIN......!");
                System.out.println("+++++++++++++++++++++++++++");
                break;
            }
            else if(status == Status.BLUE_WIN){
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println("The player Blue is WIN......!");
                System.out.println("+++++++++++++++++++++++++++");
                break;
            }
            else if(count == 42){
                System.out.println("+++++++++++++++++++++++++++");
                System.out.println("The Match is Draw......!");
                System.out.println("+++++++++++++++++++++++++++");
                break;
            }
        }
    }

    public static void display_board(char[][] board) {
        final String RESET = "\u001B[0m";
        final String RED   = "\u001B[31m";
        final String BLUE  = "\u001B[34m";
        final String BOLD = "\u001b[1m";

        for (char[] row : board) {
            for (char cell : row) {
                if (cell == 'X') {
                    System.out.print("┃"+RED + BOLD + "O" + RESET);
                } else if (cell == 'O') {
                    System.out.print("┃"+BLUE + BOLD + "O" + RESET);
                } else {
                    System.out.print("┃"+cell);
                }
            }
            System.out.println("┃");
        }
        System.out.println("┗━┻━┻━┻━┻━┻━┻━┛");
    }

    public static int get_col(char[][] board,Status status,Scanner scanner){

        if(Status.RED == status){
            System.out.println("Chance for player Red...!");
        } else if(Status.BLUE == status){
            System.out.println("Chance for player Blue..!");
        }

        while(true){
            System.out.print("Enter your col: ");
            String user_input = scanner.nextLine().trim();

            if(user_input.equals("99")){
                return 99;
            }

            if(user_input.equals("22")){
                return 22;
            }

            if(user_input.length() > 1){
                System.out.println("Enter a valid single Digit..!");
                continue;
            }

            if(!Character.isDigit(user_input.charAt(0))){
                System.out.println("Enter a valid Digit...!");
                continue;
            }

            int checked_input = Integer.parseInt(user_input);
            if(checked_input < 1 || checked_input > 7){
                System.out.println("Enter a Number between(1-7)..! ");
                continue;
            }

            if(board[0][checked_input-1] != ' '){
                System.out.println("Enter a valid col,this column is full..!");
                continue;
            }

            return checked_input;
        }
    }

    public static int insert(int col,char[][] board,Status status){
        int row = 0;

        for(row = board.length-1; row >= 0; row--){
            if(board[row][col] == ' '){
                break;
            }
        }

        if(Status.RED == status){
            board[row][col] = 'X';
        }
        else{
            board[row][col] = 'O';
        }

        return row;
    }



    public static Status check_all(int row,int col,char[][] board,Status status){

//        boolean top_bottom = check_top_bottom(row,col,board);
//        boolean left_right = check_left_right(row,col,board);
//        boolean left_digonal = check_left_digonal(row,col,board);
//        boolean right_digonal = check_right_digonal(row,col,board);
//
//        if(top_bottom || left_right || left_digonal || right_digonal){
//            if(status == Status.RED) return Status.RED_WIN;
//            else return Status.BLUE_WIN;
//        }
//        else if (Status.RED == status) return Status.BLUE;
//        else return Status.RED;

        if(check_top_bottom(row,col,board)){
           return status == Status.RED ? Status.RED_WIN:Status.BLUE_WIN;
        }
        else if(check_left_right(row,col,board)){
            return status == Status.RED ? Status.RED_WIN:Status.BLUE_WIN;
        }
        else if(check_left_digonal(row,col,board)){
            return status == Status.RED ? Status.RED_WIN:Status.BLUE_WIN;
        }
        else if(check_right_digonal(row,col,board)){
            return status == Status.RED ? Status.RED_WIN:Status.BLUE_WIN;
        }
        else{
            return status == Status.RED ? Status.BLUE:Status.RED;
        }

    }



    public static boolean check_top_bottom(int row,int col,char[][] board){
        char result = board[row][col];
        var count = 0;
        if((board.length - row) >= 4){
            for(var i = row; i < board.length; i++){
                if(board[i][col] == result){
                    count += 1;
                }else{
                    break;
                }
            }
        }
        return count >= 4;
    }

    public static boolean check_left_right(int row,int col,char[][] matrix){
        char result = matrix[row][col];
        var count = 0;
        var copy_row = row;
        var copy_col = col;

        for(var i = copy_col; i >= 0; i--){
            if(matrix[copy_row][i] == result){
                count += 1;
            }else{
                break;
            }
        }

        for(var i = col; i < matrix[row].length; i++){
            if(matrix[row][i] == result){
                count += 1;
            }else{
                break;
            }
        }

        return (count-1) >= 4;
    }

    public static boolean check_left_digonal(int row,int col,char[][] board){
        char result = board[row][col];
        var count = 0;
        int copy_row = row;
        int copy_col = col;

        for(var i = copy_row; i >= 0; i--){
            if(copy_col != -1){
                if(board[i][copy_col--] == result){
                    count += 1;
                }
                else{
                    break;
                }
            }else break;
        }

        for(var i = row; i < board.length; i++){
            if(col != board[row].length){
                if(board[i][col++] == result){
                    count += 1;
                }else break;
            }else break;
        }

        return (count-1) >= 4;
    }

    public static boolean check_right_digonal(int row,int col,char[][] board){
        char result = board[row][col];
        int count = 0;
        var copy_row = row;
        var copy_col = col;

        for(var i = copy_row; i >= 0; i--){
            if(copy_col != board[copy_row].length){
                if(board[i][copy_col++] == result){
                    count += 1;
                }else break;
            }else break;
        }

        for(var i = row; i < board.length; i++){
            if(col != -1){
                if(board[i][col--] == result){
                    count += 1;
                }else break;
            }else break;
        }

        return (count-1) >= 4;
    }

}
