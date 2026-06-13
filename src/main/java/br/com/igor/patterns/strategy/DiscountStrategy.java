package br.com.igor.patterns.strategy;

public interface DiscountStrategy {
    double apply(double subtotal);
}
