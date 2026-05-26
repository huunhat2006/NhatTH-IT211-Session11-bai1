package com.restaurant.session11bai1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private ShippingFeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new ShippingFeeCalculator();
    }

    @Test
    void shouldCalculateFee_WhenWeightLessThanOrEqualOneKg_AndDistanceLessThan10() {
        double fee = calculator.calculateFee(1, 5);

        assertThat(fee).isEqualTo(50000);
    }

    @Test
    void shouldCalculateFee_WhenWeightGreaterThanOneKg_AndDistanceBetween10And50() {
        double fee = calculator.calculateFee(3, 20);
        assertThat(fee).isEqualTo(170000);
    }

    @Test
    void shouldCalculateFee_ForDecimalWeight_AndDistanceGreaterThan50() {
        double fee = calculator.calculateFee(2.3, 60);

        assertThat(fee).isEqualTo(314000);
    }

    @Test
    void shouldCalculateCorrectly_AtBoundary10Km() {
        double fee = calculator.calculateFee(1, 10);

        assertThat(fee).isEqualTo(100000);
    }

    @Test
    void shouldCalculateCorrectly_AtBoundary50Km() {
        double fee = calculator.calculateFee(1, 50);

        assertThat(fee).isEqualTo(254000);
    }

    @Test
    void shouldThrowException_WhenWeightInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10)).isInstanceOf(IllegalArgumentException.class).hasMessage("Weight and distance must be positive");
    }

    @Test
    void shouldThrowException_WhenDistanceInvalid() {
        assertThatThrownBy(() -> calculator.calculateFee(1, -5)).isInstanceOf(IllegalArgumentException.class).hasMessage("Weight and distance must be positive");
    }
}