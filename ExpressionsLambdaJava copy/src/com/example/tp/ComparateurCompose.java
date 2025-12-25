package com.example.tp;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ComparateurCompose {
	public static void main(String[] args) {
		List<PersonneV2> personnes = Arrays.asList(new PersonneV2("Jean", "Dupont", 30),
				new PersonneV2("Marie", "Martin", 25), new PersonneV2("Pierre", "Dupont", 40),
				new PersonneV2("Sophie", "Martin", 35), new PersonneV2("Paul", "Dupont", 20));

		Comparator<PersonneV2> comparateur = Comparator.comparing(PersonneV2::getNom)
				.thenComparing(PersonneV2::getPrenom).thenComparingInt(PersonneV2::getAge);

		System.out.println("Liste triée:");
		personnes.stream().sorted(comparateur).forEach(System.out::println);

		Comparator<PersonneV2> comparateurVariante = Comparator.comparing(PersonneV2::getNom)
				.thenComparing(PersonneV2::getAge, Comparator.reverseOrder());

		System.out.println("\nListe triée (variante):");
		personnes.stream().sorted(comparateurVariante).forEach(System.out::println);
	}
}
