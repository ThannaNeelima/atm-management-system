package Atm_Management_System;

public interface AtmInterface {
	
	public void viewBalance();
	public void wirhdrawAmount( double withdraAmount);// with arguments because we can take the amount by user
	public void depositAmount(double depositAmount);// we can take the amount by the user
	public void viewMiniStatement();

}
//these are abstract methods so we can create a class for providing body or implementation


