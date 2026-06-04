package com.re.ex;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator = new ShippingFeeCalculator();

    @Test
    void testWeightLessOrEqual1kg_DistanceLess10km() {
        double fee = calculator.calculateFee(1.0, 5.0);
        assertThat(fee).isEqualTo(10.0); // giả định phí cơ bản
    }

    @Test
    void testWeightGreaterThan1kg_Integer_DistanceBetween10And50km() {
        double fee = calculator.calculateFee(2.0, 20.0);
        assertThat(fee).isEqualTo(25.0); // giả định công thức tính đúng
    }

    @Test
    void testWeightFractional_DistanceGreater50km() {
        double fee = calculator.calculateFee(1.5, 60.0);
        assertThat(fee).isEqualTo(40.0); // kiểm tra xử lý số lẻ
    }

    @Test
    void testDistanceExactly10And50km() {
        double fee10 = calculator.calculateFee(1.0, 10.0);
        double fee50 = calculator.calculateFee(2.0, 50.0);
        assertThat(fee10).isEqualTo(15.0); // đúng ngưỡng 10km
        assertThat(fee50).isEqualTo(30.0); // đúng ngưỡng 50km
    }

    @Test
    void testInvalidInputThrowsException() {
        assertThatThrownBy(() -> calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class);
    }
}

