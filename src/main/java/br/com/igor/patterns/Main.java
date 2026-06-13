package br.com.igor.patterns;

import br.com.igor.patterns.adapter.Application;
import br.com.igor.patterns.adapter.LegacyLogger;
import br.com.igor.patterns.adapter.LegacyLoggerAdapter;
import br.com.igor.patterns.adapter.Logger;
import br.com.igor.patterns.builder.Computador;
import br.com.igor.patterns.builder.ComputadorBuilder;
import br.com.igor.patterns.strategy.Cart;
import br.com.igor.patterns.strategy.FixedDiscount;
import br.com.igor.patterns.strategy.NoDiscount;
import br.com.igor.patterns.strategy.PercentageDiscount;

public class Main {
    public static void main(String[] args) {
        demonstrarBuilder();
        demonstrarAdapter();
        demonstrarStrategy();
    }

    private static void demonstrarBuilder() {
        Computador computadorBasico = new ComputadorBuilder()
                .processador("Intel Core i5")
                .memoriaRam("8GB")
                .armazenamento("256GB SSD")
                .build();

        Computador computadorGamer = new ComputadorBuilder()
                .processador("Intel Core i9")
                .memoriaRam("32GB")
                .armazenamento("1TB SSD")
                .placaDeVideo("NVIDIA RTX 4070")
                .build();

        System.out.println("=== Computador Básico ===");
        System.out.println(computadorBasico);
        System.out.println();

        System.out.println("=== Computador Gamer ===");
        System.out.println(computadorGamer);
        System.out.println();
    }

    private static void demonstrarAdapter() {
        LegacyLogger legacy = new LegacyLogger();
        Logger logger = new LegacyLoggerAdapter(legacy);
        Application app = new Application(logger);

        app.run();
        System.out.println();
    }

    private static void demonstrarStrategy() {
        Cart cart = new Cart(200.0, new NoDiscount());
        System.out.println("Total (sem desconto): " + cart.total());

        cart.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("Total (10%): " + cart.total());

        cart.setDiscountStrategy(new FixedDiscount(20));
        System.out.println("Total (-20): " + cart.total());
    }
}
