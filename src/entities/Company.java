package entities;

public class Company extends Person {

	private int numberofEmployees;

	public Company() {
		super();
	}

	public Company(String name, Double anualIncome, int numberofEmployees) {
		super(name, anualIncome);
		this.numberofEmployees = numberofEmployees;
	}
	

	public int getNumberofEmployees() {
		return numberofEmployees;
	}

	public void setNumberofEmployees(int numberofEmployees) {
		this.numberofEmployees = numberofEmployees;
	}

	@Override
	public double tax() {
		double basicTax;
		if(getNumberofEmployees() > 10) {
			basicTax = getAnualIncome() * 14.0 / 100;	
		}else {
			basicTax = getAnualIncome() * 16.0 / 100;
		}
		return basicTax;
	}

}
