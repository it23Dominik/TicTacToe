package org.example;

import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        char[] board = {
           ' ',' ',' ',
           ' ',' ',' ',
           ' ',' ',' '
        };

            System.out.println("Welcome to Tic-Tac-Toe!");
            System.out.println("-----------------------");
            System.out.println("Positions are numbered 1-9:");
            printPositions();


        while (true) {
            printBoard(board);
            System.out.print("Player X, enter position (1-9): ");

            if (!scanner.hasNextInt()){
                System.out.println("Invalid Input");
                scanner.next();
                continue;
            }

            int position = scanner.nextInt();

            if (position < 1 || position > 9){
                System.out.println("Position must be between 1 and 9");
                continue;
            }

            if (board[position - 1] != ' '){
                System.out.println("Position already taken");
                continue;
            }
            board[position - 1] = 'X';

        }

        }

        static void printPositions() {
            System.out.println(" 1 | 2 | 3");
            System.out.println("---+---+---");
            System.out.println(" 4 | 5 | 6");
            System.out.println("---+---+---");
            System.out.println(" 7 | 8 | 9");
            System.out.println();
        }

        static void printBoard(char[] b) {
            System.out.println(" " + b[0] + " | " + b[1] + " | " +b [2]);
            System.out.println("---+---+---");
            System.out.println(" " + b[3] + " | " + b[4] + " | " +b [5]);
            System.out.println("---+---+---");
            System.out.println(" " + b[6] + " | " + b[7] + " | " +b [8]);
        }
    }

