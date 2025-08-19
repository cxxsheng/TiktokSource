package org.apache.commons.imaging.common;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.NumberFormat;

/* loaded from: classes41.dex */
public class RationalNumber extends Number {
    public static final long serialVersionUID = -8412262656468158691L;
    public final int divisor;
    public final int numerator;

    public static final class Option {
        public final double error;
        public final RationalNumber rationalNumber;

        public String toString() {
            return this.rationalNumber.toString();
        }

        public Option(RationalNumber rationalNumber, double d) {
            this.rationalNumber = rationalNumber;
            this.error = d;
        }

        public static Option factory(RationalNumber rationalNumber, double d) {
            return new Option(rationalNumber, Math.abs(rationalNumber.doubleValue() - d));
        }
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return this.numerator / this.divisor;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.numerator / this.divisor;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.numerator / this.divisor;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.numerator / this.divisor;
    }

    public RationalNumber negate() {
        return new RationalNumber(-this.numerator, this.divisor);
    }

    public String toDisplayString() {
        int i = this.numerator;
        int i2 = this.divisor;
        if (i % i2 == 0) {
            return Integer.toString(i / i2);
        }
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(3);
        return numberFormat.format(this.numerator / this.divisor);
    }

    public String toString() {
        if (this.divisor == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid rational (");
            sb.append(this.numerator);
            sb.append("/");
            sb.append(this.divisor);
            sb.append(")");
            return StringBuilderCache.release(sb);
        }
        NumberFormat numberFormat = NumberFormat.getInstance();
        if (this.numerator % this.divisor == 0) {
            return numberFormat.format(r2 / r1);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.numerator);
        sb2.append("/");
        sb2.append(this.divisor);
        sb2.append(" (");
        sb2.append(numberFormat.format(this.numerator / this.divisor));
        sb2.append(")");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.apache.commons.imaging.common.RationalNumber valueOf(double r11) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.imaging.common.RationalNumber.valueOf(double):org.apache.commons.imaging.common.RationalNumber");
    }

    public RationalNumber(int i, int i2) {
        this.numerator = i;
        this.divisor = i2;
    }

    public static long gcd(long j, long j2) {
        if (j2 == 0) {
            return j;
        }
        return gcd(j2, j % j2);
    }

    public static RationalNumber factoryMethod(long j, long j2) {
        if (j > 2147483647L || j < -2147483648L || j2 > 2147483647L || j2 < -2147483648L) {
            while (true) {
                if ((j <= 2147483647L && j >= -2147483648L && j2 <= 2147483647L && j2 >= -2147483648L) || Math.abs(j) <= 1 || Math.abs(j2) <= 1) {
                    break;
                }
                j >>= 1;
                j2 >>= 1;
            }
            if (j2 == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid value, numerator: ");
                sb.append(j);
                sb.append(", divisor: ");
                sb.append(j2);
                throw new NumberFormatException(StringBuilderCache.release(sb));
            }
        }
        long jGcd = gcd(j, j2);
        return new RationalNumber((int) (j / jGcd), (int) (j2 / jGcd));
    }
}
