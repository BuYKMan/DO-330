package TQL5_Complete;


public class SafetyCalculator {
    private static final double MAX_VALUE = 1e308;
    private static final double MIN_VALUE = -1e308;

    public enum OperationResult {
        SUCCESS,
        DIVISION_BY_ZERO,
        OVERFLOW,
        UNDERFLOW,
        INVALID_INPUT
    }

    public static class CalculationResult {
        public OperationResult status;
        public double value;
        public String message;

        public CalculationResult(OperationResult status, double value, String message) {
            this.status = status;
            this.value = value;
            this.message = message;
        }
    }

    // REQ-001, REQ-002: Güvenli bölme işlemi
    public CalculationResult safeDivide(double numerator, double denominator) {
        // Condition 1: Sıfıra bölme kontrolü (REQ-002)
        if (denominator == 0.0) {
            return new CalculationResult(
                    OperationResult.DIVISION_BY_ZERO,
                    0.0,
                    "Hata: Sıfıra bölme yapılamaz"
            );
        }
        /*
        if (Double.isNaN(numerator) || Double.isNaN(denominator) ||

            Double.isInfinite(numerator) || Double.isInfinite(denominator)) {

            return new CalculationResult(

                OperationResult.INVALID_INPUT,

                0.0,

                "Hata: Geçersiz giriş değeri"

            );

        }
        */
        // Condition 2: NaN veya Infinity kontrolü
                if (Double.isNaN(numerator)) {
                    return new CalculationResult(
                            OperationResult.INVALID_INPUT,
                            0.0,
                            "Hata: bölünen değeri geçersiz"
                    );
                } else if (Double.isNaN(denominator)) {
                    return new CalculationResult(
                            OperationResult.INVALID_INPUT,
                            0.0,
                            "Hata: bölen değeri geçersiz"
                    );
                } else if (Double.isInfinite(numerator)) {
                    return new CalculationResult(
                            OperationResult.INVALID_INPUT,
                            0.0,
                            "Hata: bölünen değeri sonsuz"
                    );
                } else if (Double.isInfinite(denominator)) {
                    return new CalculationResult(
                            OperationResult.INVALID_INPUT,
                            0.0,
                            "Hata: bölen değeri sonsuz"
                    );
                }

        double result = numerator / denominator;

        // Condition 3: Overflow kontrolü (REQ-004)
        if (Double.isInfinite(result)) {
            return new CalculationResult(
                    OperationResult.OVERFLOW,
                    0.0,
                    "Hata: Sonuç çok büyük (overflow)"
            );
        }

        // REQ-001: Başarılı işlem
        return new CalculationResult(
                OperationResult.SUCCESS,
                result,
                "İşlem başarılı"
        );
    }

    // REQ-003: Negatif sayı kontrolü ile çarpma
    public CalculationResult safeMultiply(double a, double b) {
        // Condition 1: NaN kontrolü
        if (Double.isNaN(a) || Double.isNaN(b)) {
            return new CalculationResult(
                    OperationResult.INVALID_INPUT,
                    0.0,
                    "Hata: Geçersiz giriş"
            );
        }

        double result = a * b;

        // Condition 2: Overflow/Underflow kontrolü
        if (Double.isInfinite(result)) {
            return new CalculationResult(
                    OperationResult.OVERFLOW,
                    0.0,
                    "Hata: Overflow"
            );
        }

        return new CalculationResult(
                OperationResult.SUCCESS,
                result,
                "İşlem başarılı"
        );
    }
}