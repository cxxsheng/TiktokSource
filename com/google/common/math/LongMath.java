package com.google.common.math;

import X.C186Z;

/* loaded from: classes39.dex */
public final class LongMath {
    public static long checkedAdd(long j, long j2) {
        boolean z;
        long j3 = j + j2;
        boolean z2 = true;
        if ((j ^ j2) < 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        C186Z.LIZIZ(j, j2, "checkedAdd", z | z2);
        return j3;
    }

    public static long checkedSubtract(long j, long j2) {
        boolean z;
        long j3 = j - j2;
        boolean z2 = true;
        if ((j ^ j2) >= 0) {
            z = true;
        } else {
            z = false;
        }
        if ((j ^ j3) < 0) {
            z2 = false;
        }
        C186Z.LIZIZ(j, j2, "checkedSubtract", z | z2);
        return j3;
    }

    public static long checkedMultiply(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j2);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        if (iNumberOfLeadingZeros >= 64) {
            z = true;
        } else {
            z = false;
        }
        C186Z.LIZIZ(j, j2, "checkedMultiply", z);
        if (j >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (j2 != Long.MIN_VALUE) {
            z3 = true;
        } else {
            z3 = false;
        }
        C186Z.LIZIZ(j, j2, "checkedMultiply", z2 | z3);
        long j3 = j * j2;
        if (j != 0 && j3 / j != j2) {
            z4 = false;
        } else {
            z4 = true;
        }
        C186Z.LIZIZ(j, j2, "checkedMultiply", z4);
        return j3;
    }
}
