package kotlin;

/* loaded from: classes54.dex */
public final class ULongKt {
    public static final long toULong(long j) {
        ULong.m2040constructorimpl(j);
        return j;
    }

    public static final long toULong(int i) {
        long j = i;
        ULong.m2040constructorimpl(j);
        return j;
    }

    public static final long toULong(short s) {
        long j = s;
        ULong.m2040constructorimpl(j);
        return j;
    }

    public static final long toULong(byte b) {
        long j = b;
        ULong.m2040constructorimpl(j);
        return j;
    }

    public static final long toULong(double d) {
        return UnsignedKt.doubleToULong(d);
    }

    public static final long toULong(float f) {
        return UnsignedKt.doubleToULong(f);
    }
}
