package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Company;
import entities.Individual;
import entities.Person;

public class main {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		List<Person> list = new ArrayList<>();

		System.out.print("Enter the number of tax payers: ");
		int n = sc.nextInt();

		for (int i = 1; i <= n; i++) {
			System.out.println("Tax payer #" + i + " data: ");
			System.out.print("Individual or company (i/c)? ");
			char ch = sc.next().charAt(0);
			sc.nextLine();

			if (ch == 'i') {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Anual income: ");
				double ai = sc.nextDouble();
				System.out.print("Health expenditures: ");
				double he = sc.nextDouble();
				list.add(new Individual(name, ai, he));

			} else {
				System.out.print("Name: ");
				String name = sc.nextLine();
				System.out.print("Anual income: ");
				double ai = sc.nextDouble();
				System.out.print("Number of Employees: ");
				int ne = sc.nextInt();
				list.add(new Company(name, ai, ne));
			}

		}

		System.out.print("\nTAXES PAID: ");
		for (Person p : list) {
			System.out.println(p.getName() + ":   $" + p.tax());

		}
		double soma = 0.0;
		for (Person p : list) {
			soma += p.tax();
		}
		System.out.printf("\nTOTAL TAXES: $ %.2f%n ", soma);

		sc.close();

	}

}
