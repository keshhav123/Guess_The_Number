import java.util.Random;
import java.util.Scanner;

class game
{
    public int compinput, guess_no=0, userinput;

    // constructor for random inputs by the computer...
    public game(){
        Random random = new Random();
        compinput = random.nextInt(20);
    }

    //take input by the user...
    public void takeUserinput(int n) {
        userinput = n;
    }

    // whole game was based on this function...
    public boolean isCorrectNumber(){

        if(userinput>compinput) {                     // check the user input is lesser or greater than computer itnput.
            System.out.println("Your no. is greater");
            guess_no = guess_no + 1;                // for counts the no. of guess.
            return false;
        }
        else if(userinput<compinput) {            // check the user input is lesser or greater than computer itnput.
            System.out.println("Your no. is less");
            guess_no = guess_no + 1;            // for counts the no. of guess.
            return false;
        }
        else {//if the user guess is correct program is finish.
            System.out.println("Your guess is correct");
            guess_no = guess_no + 1;         // for counts the no. of guess.
            System.out.println("You guess "+guess_no+" times");
            return true;
        }
    }
}
public class Guess_The_Number{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        game p1=new game();                     // object for "game" class.
        System.out.println("Guess the no.between 10 to 20:");
        p1.takeUserinput(sc.nextInt());        // this method take input by the user.


        while(!p1.isCorrectNumber())           // if user input is wrong then this will give the next chance to guess.
        {
            System.out.println("Guess again...");
            p1.takeUserinput(sc.nextInt());
        }
    }
}
