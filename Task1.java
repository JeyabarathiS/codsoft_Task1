import java.util.*;
public class Task1{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		Random rand=new Random();
		int score=0;
		String playagain;
		do{
			int randomInt=rand.nextInt(100)+1;
			int attempt=0,max_attempt=5;
			boolean guessed=false;
		while(attempt<max_attempt){
			System.out.println("Guess the random number:");
			int a=sc.nextInt();
			attempt++;
		if(randomInt==a){
			System.out.println("Guess is Correct");
			guessed=true;
			score=score+10;
			break;
		}
		else if(randomInt<a)
			System.out.println("Guess is too high");
		else
			System.out.println("Guess is too low");
		}
		if(!guessed)
			System.out.println("Out of attempts Random number is :"+randomInt);
		System.out.println("Do you want to playagain(y/n): ");
		playagain=sc.next();
		}while(playagain.equalsIgnoreCase("y"));

		System.out.println("Thanks for Playing your score is : "+score);
	}
}