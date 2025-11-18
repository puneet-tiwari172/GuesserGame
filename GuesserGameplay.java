package Game;
import java.util.Scanner;
class Guesser{
	int GuesserNum;
	public  int Guess(){
		Scanner scan=new Scanner(System.in);
		System.out.println("Guesser select a number : ");
		GuesserNum=scan.nextInt();
		return GuesserNum;
	}
}


class Player{
	int PlayerNum;
	public  int Guess(){
		Scanner scan=new Scanner(System.in);
		System.out.println("Player1 select a number : ");
		PlayerNum=scan.nextInt();
		return PlayerNum;
	}
  }



class Umpair{
	int Guessernum;
	 int Playernum1;
	 int Playernum2;
	 int Playernum3;
	public void CollectGuesser() {
		Guesser gu=new Guesser();
		Guessernum=gu.Guess();
	}
	public void Collectplayer(){
		Player p1=new Player();
	    Playernum1=	p1.Guess();
		Player p2=new Player();
		Playernum2=p2.Guess();
		Player p3=new Player();
		Playernum3=p3.Guess();
	 }
	
	public void Compare() {
	// check which player won the game
	if(Playernum1==Guessernum) {
	   if(Playernum2==Guessernum && Playernum3==Guessernum) {
		   System.out.println("All player won the game .... ");
	   }
	   else if(Playernum2==Guessernum) {
		   System.out.println("player 1 and 2 won the game ....");
	   }
	   else {
		   System.out.println("player 1 and 3 won the game ....");
	   }
		
	}
	else if(Playernum2==Guessernum) {
		
		
		if(Playernum3==Guessernum) {
			System.out.println("player 2 and 3 won the game ....");
		}
		else System.out.println("player 2 won the game ....");
	}
	else if(Playernum3==Guessernum) {
		System.out.println("player 3 won the game ....");
		
	}
	else System.out.println("All player lose the game ");
	
	
	
	}
}






public class GuesserGameplay {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	while(true) {
	System.out.println(".......Game is start .......");
	Umpair um=new Umpair();
	um.CollectGuesser();
	um.Collectplayer();
	um.Compare();
	System.out.println("If you game continue press  y ortherwise  n : ");
	char ch=sc.next().charAt(0);
	if(ch=='N'||ch=='n')break;
	
}
	System.out.println(".......Game is end .......");
	}
}
