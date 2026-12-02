package dic02;

public class Clock {
	
    public double currentTime;

    public void displayPartOfDay() {
    	
    	if (currentTime >= 6 && currentTime <= 6.59 || 
    			currentTime >= 7 && currentTime <= 7.59 || 
    				currentTime >= 8 && currentTime <= 8.59 || 
    					currentTime >= 9 && currentTime <= 9.59 ||
    						currentTime >= 10 && currentTime <= 10.59 ||
    							currentTime >= 11 && currentTime <= 11.59 ) {
    		System.out.println("Mattina");
    			
    	} else if (currentTime >= 12 && currentTime <= 12.59 || 
    				currentTime >= 13 && currentTime <= 13.59 || 
    					currentTime >= 14 && currentTime <= 14.59 || 
    						currentTime >= 15 && currentTime <= 15.59 ||
    							currentTime >= 16 && currentTime <= 16.59 ||
    								currentTime >= 17 && currentTime <= 17.59 ) {
    			System.out.println("Pomeriggio");
    		
    		}	else if (currentTime >= 18 && currentTime <= 18.59 || 
    						currentTime >= 19 && currentTime <= 19.59 || 
    							currentTime >= 20 && currentTime <= 20.59 || 
    								currentTime >= 21 && currentTime <= 21.59 ||
    									currentTime >= 22 && currentTime <= 22.59 ) {
    				System.out.println("Sera");
    		
    			} else if (currentTime >= 23 && currentTime <= 23.59 || 
    						currentTime >= 0 && currentTime <= 0.59 ||
    							currentTime >= 1 && currentTime <= 1.59 || 
    								currentTime >= 2 && currentTime <= 2.59 || 
    									currentTime >= 3 && currentTime <= 3.59 ||
    										currentTime >= 4 && currentTime <= 4.59 ||
    											currentTime >= 5 && currentTime <= 5.59 ) {
    					System.out.println("Notte");
    				
    				} else {
    						System.out.println("Errore, orario incorretto!");
    						
    	}

    }
}