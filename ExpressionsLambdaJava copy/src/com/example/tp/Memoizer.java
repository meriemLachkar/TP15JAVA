package com.example.tp;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {
	public static void main(String[] args) {
		/*
		 * Function<Integer, Long> fibonacci = n -> { if (n <= 1) return (long) n;
		 * System.out.println("Calcul de fibonacci(" + n + ")"); return
		 * fibonacci.apply(n - 1) + fibonacci.apply(n - 2); };
		 */
		Function<Integer, Long> fibonacciMemoized = memoize(self -> n -> {
			if (n <= 1)
				return (long) n;
			System.out.println("Calcul de fibonacci(" + n + ")");
			return self.apply(n - 1) + self.apply(n - 2);
		});

		System.out.println("Version non-memoized:");
		long start = System.currentTimeMillis();
		//System.out.println("fibonacci(10) = " + fibonacci.apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

		System.out.println("\nVersion memoized:");
		start = System.currentTimeMillis();
		System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");

		System.out.println("\nDeuxième appel memoized:");
		start = System.currentTimeMillis();
		System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
		System.out.println("Temps: " + (System.currentTimeMillis() - start) + "ms");
	}

	public static <T, R> Function<T, R> memoize(Function<Function<T, R>, Function<T, R>> function) {
		Map<T, R> cache = new ConcurrentHashMap<>();
		final Function<T, R>[] m = new Function[1];
		m[0] = t -> cache.computeIfAbsent(t, k -> function.apply(m[0]).apply(k));
		return m[0];
	}
}
