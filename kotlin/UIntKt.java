package kotlin;

/* loaded from: classes17.dex */
public final class UIntKt {
    public static final int toUInt(byte b) {
        UInt.m1961constructorimpl(b);
        return b;
    }

    public static final int toUInt(double d) {
        return UnsignedKt.doubleToUInt(d);
    }

    public static final int toUInt(short s) {
        UInt.m1961constructorimpl(s);
        return s;
    }

    public static final int toUInt(int i) {
        UInt.m1961constructorimpl(i);
        return i;
    }

    public static final int toUInt(long j) {
        int i = (int) j;
        UInt.m1961constructorimpl(i);
        return i;
    }

    public static final int toUInt(float f) {
        return UnsignedKt.doubleToUInt(f);
    }
}
