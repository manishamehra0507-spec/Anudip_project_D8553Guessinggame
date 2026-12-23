// Online Java Compiler (Editor)
// Write and run Java online using this editor.

import java.util.Random;
import java.util.Scanner;

class guessingGame{
    int scretNo;
    int attempt;
    //constructor
    guessingGame(){
        Random ran = new Random();
        scretNo = ran.nextInt (100) +1;
        attempt=0;
    }
    void startGame(){
        int guess;
        System.out.println("=======================");
        System.out.println("  GAME START           ");
        System.out.println("====================================");
        
    
    do{
        Scanner sc = new Scanner(System.in);
    guess=sc.nextInt();
    attempt++;
    if(guess>scretNo){
        System.out.println("Too High");
        
    }
    else if(guess<scretNo){
        System.out.println("Too Low");
        
    }
    else{
        System.out.println("Congratulation You Won!");
        System.out.println(" No of Attempt: ="+ attempt);
        System.out.println(" Th Scret no was=" + scretNo);
        }
    
    }while(guess != scretNo);
    
     System.out.println("=======================");
        System.out.println("  GAME OVER        ");
        System.out.println("====================================");
       
    }
        
}
public class Main{
    public static void main(String[] args){
        guessingGame game = new guessingGame();
        game.startGame();
    }
}
