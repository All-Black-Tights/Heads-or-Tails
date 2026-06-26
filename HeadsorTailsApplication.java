class HeadsorTailsApplication{
    
    private void run(final int N){
	int h = 0, t = 0;
	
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
	    System.out.println("You won!");
	}
	else {
	    System.out.println("You lost!");	    
	}
    }

    public static void main(String[] args){
	new HeadsorTailsApplication().run(3);
    }
}
