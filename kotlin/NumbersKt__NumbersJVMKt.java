package kotlin;

import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public class NumbersKt__NumbersJVMKt extends NumbersKt__FloorDivModKt {
    public static final int countLeadingZeroBits(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    public static final int countOneBits(long j) {
        return Long.bitCount(j);
    }

    public static final int countTrailingZeroBits(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    public static final boolean isInfinite(double d) {
        return Double.isInfinite(d);
    }

    public static final boolean isNaN(double d) {
        return Double.isNaN(d);
    }

    public static final long takeHighestOneBit(long j) {
        return Long.highestOneBit(j);
    }

    public static final long takeLowestOneBit(long j) {
        return Long.lowestOneBit(j);
    }

    public static final long toBits(double d) {
        return Double.doubleToLongBits(d);
    }

    public static final long toRawBits(double d) {
        return Double.doubleToRawLongBits(d);
    }

    public static final int countLeadingZeroBits(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    public static final int countOneBits(int i) {
        return Integer.bitCount(i);
    }

    public static final int countTrailingZeroBits(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    public static final boolean isFinite(double d) {
        if (!Double.isInfinite(d) && !Double.isNaN(d)) {
            return true;
        }
        return false;
    }

    public static final boolean isInfinite(float f) {
        return Float.isInfinite(f);
    }

    public static final boolean isNaN(float f) {
        return Float.isNaN(f);
    }

    public static final int takeHighestOneBit(int i) {
        return Integer.highestOneBit(i);
    }

    public static final int takeLowestOneBit(int i) {
        return Integer.lowestOneBit(i);
    }

    public static final int toBits(float f) {
        return Float.floatToIntBits(f);
    }

    public static final int toRawBits(float f) {
        return Float.floatToRawIntBits(f);
    }

    public static final boolean isFinite(float f) {
        if (!Float.isInfinite(f) && !Float.isNaN(f)) {
            return true;
        }
        return false;
    }

    public static final long rotateLeft(long j, int i) {
        return Long.rotateLeft(j, i);
    }

    public static final long rotateRight(long j, int i) {
        return Long.rotateRight(j, i);
    }

    public static final double fromBits(DoubleCompanionObject doubleCompanionObject, long j) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return Double.longBitsToDouble(j);
    }

    public static final int rotateLeft(int i, int i2) {
        return Integer.rotateLeft(i, i2);
    }

    public static final int rotateRight(int i, int i2) {
        return Integer.rotateRight(i, i2);
    }

    public static final float fromBits(FloatCompanionObject floatCompanionObject, int i) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return Float.intBitsToFloat(i);
    }
}
