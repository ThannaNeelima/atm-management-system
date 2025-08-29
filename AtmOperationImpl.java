package Atm_Management_System;
import java.util.HashMap;

import java.util.Map;
import java.util.Set;


//this class provides the implementation  for the  abstract methods present in AtmInterce so we can use keyword like implements  
public class AtmOperationImpl implements AtmInterface {
	//create object for Atm class to get the private variables
		Atm atm=new Atm();
		
		Map<Double,String> ministmt=new HashMap<>();  // for storing transactions
		public void viewBalance() {
				 
			
			
			System.out.println("Available Balance : "+atm.getBalance());
		}

		
		public void wirhdrawAmount(double withdrawAmount) {
			if(withdrawAmount%500==0) {// when only 500 rupee  notes are available in atm
				if(withdrawAmount<=atm.getBalance()) {
					System.out.println("collect the cash "+withdrawAmount);
				 atm.setBalance(atm.getBalance()-withdrawAmount);
				 ministmt.put(withdrawAmount," Amount withdrawn");
				 viewBalance();
					
				}
				else {
					System.out.println("Insuficient Balance");
				}
				
			}
			else {
				System.out.println(" Enter the amount in terms of 500");
			}
			
			
		}

		
		public void depositAmount(double depositAmount) {
			
			System.out.println("Deposited Amount  is : "+depositAmount);
			
			//when we deposit the amount  and setBalance is used to update the amount
			 atm.setBalance(atm.getBalance()+depositAmount);
			 ministmt.put(depositAmount,"Deposited successfully");
			 viewBalance();
		}

	
		public void viewMiniStatement() {
			// iterate the map
			Set<Double> set=ministmt.keySet();
			for(double d:set) {
				System.out.println(d+"="+ministmt.get(d)); 
				// for example when the user is deposit 500 amount
				// 500 is present in set and stored in double
				// we can fetch the value of key
			}
			
		}

	
	

}
