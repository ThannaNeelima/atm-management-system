package Atm_Management_System;

public class Atm {
	private double balance;
	private double depositAmount;
	private double withdrawAmount;

	//default constructor we don't have any parameterized constructor 
	//because  we can get and set the values by using getters and setters
	public Atm() {	
		super();
	}
	 

	//generate getters and setters because we can give  declare the variables as private
	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getDepositAmount() {
		return depositAmount;
	}

	public void setDepositAmount(double depositAmount) {
		this.depositAmount = depositAmount;
	}

	public double getWithdrawAmount() {
		return withdrawAmount;
	}

	public void setWithdrawAmount(double withdrawAmount) {
		this.withdrawAmount = withdrawAmount;
	}



	//generate toString method
	@Override
	public String toString() {
		return "Atm [balance=" + balance + ", depositAmount=" + depositAmount + ", withdrawAmount=" + withdrawAmount + "]";
	}



}
