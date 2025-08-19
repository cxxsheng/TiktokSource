package com.google.common.math;

import X.C186Z;
import X.C212713186a;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import java.math.RoundingMode;

/* loaded from: classes39.dex */
public final class IntMath {
    public static int checkedAdd(int i, int i2) {
        boolean z;
        long j = i + i2;
        int i3 = (int) j;
        if (j == i3) {
            z = true;
        } else {
            z = false;
        }
        C186Z.LIZ(i, i2, "checkedAdd", z);
        return i3;
    }

    public static int checkedSubtract(int i, int i2) {
        boolean z;
        long j = i - i2;
        int i3 = (int) j;
        if (j == i3) {
            z = true;
        } else {
            z = false;
        }
        C186Z.LIZ(i, i2, "checkedSubtract", z);
        return i3;
    }

    public static int LIZIZ(int i, RoundingMode roundingMode) {
        if (i > 0) {
            switch (C212713186a.LIZ[roundingMode.ordinal()]) {
                case 1:
                    if (((i - 1) & i) != 0) {
                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                    }
                    break;
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    return 32 - Integer.numberOfLeadingZeros(i - 1);
                case 6:
                case 7:
                case 8:
                    int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                    return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i))) >>> 31);
                default:
                    throw new AssertionError();
            }
            return 31 - Integer.numberOfLeadingZeros(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x");
        sb.append(" (");
        sb.append(i);
        sb.append(") must be > 0");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int LIZ(int i, int i2, RoundingMode roundingMode) {
        boolean z;
        boolean z2;
        Preconditions.checkNotNull(roundingMode);
        if (i2 != 0) {
            int i3 = i / i2;
            int i4 = i - (i2 * i3);
            if (i4 == 0) {
                return i3;
            }
            int i5 = ((i ^ i2) >> 31) | 1;
            switch (C212713186a.LIZ[roundingMode.ordinal()]) {
                case 1:
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                case 2:
                    return i3;
                case 3:
                    if (i5 >= 0) {
                        return i3;
                    }
                    break;
                case 4:
                    break;
                case 5:
                    if (i5 <= 0) {
                        return i3;
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i4);
                    int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                    if (iAbs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            if (roundingMode == RoundingMode.HALF_EVEN) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if ((i3 & 1) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!(z & z2)) {
                                return i3;
                            }
                        }
                    } else if (iAbs2 <= 0) {
                        return i3;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
            return i3 + i5;
        }
        throw new ArithmeticException("/ by zero");
    }
}
