import java.util.Scanner;

class HeadsorTailsApplication{
    private String user_name = "Player_1";

    private void run(final int N){
	int h = 0, t = 0;
	this.user_name = WhoAreYou();
	
	System.out.println("Tossing a coin...");
	for(int i = 0; i < N; i++){
	    
	    System.out.print("Round" + (i+1) + ": ");
	    if (Math.random() >= 0.5) {
		System.out.println("Heads");
		h++;
	    }
	    else {
		System.out.println("Tails");
		t++;
	    }
	}
	
	System.out.println("Heads: " + h + ", Tails: " + t);
	if (h >= t) {
	    System.out.println(user_name + " won!");
	}
	else {
	    System.out.println(user_name + " lost!");	    
	}
    }

    
    private String WhoAreYou(){
	Scanner sc = new Scanner(System.in);
	String name = new String();

	System.out.println("Who are you?");
	name = sc.next();
	System.out.println("Hello, " + name + "!");
	return name;
	}
    

    public static void main(String[] args){
	new HeadsorTailsApplication().run(3);
    }
}
