package kotlin;

/* loaded from: classes49.dex */
public final class UNumbersKt {
    /* renamed from: countLeadingZeroBits-VKZWuLQ, reason: not valid java name */
    public static final int m2113countLeadingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfLeadingZeros(j);
    }

    /* renamed from: countLeadingZeroBits-WZ4Q5Ns, reason: not valid java name */
    public static final int m2114countLeadingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfLeadingZeros(i);
    }

    /* renamed from: countOneBits-VKZWuLQ, reason: not valid java name */
    public static final int m2117countOneBitsVKZWuLQ(long j) {
        return Long.bitCount(j);
    }

    /* renamed from: countOneBits-WZ4Q5Ns, reason: not valid java name */
    public static final int m2118countOneBitsWZ4Q5Ns(int i) {
        return Integer.bitCount(i);
    }

    /* renamed from: countTrailingZeroBits-7apg3OU, reason: not valid java name */
    public static final int m2120countTrailingZeroBits7apg3OU(byte b) {
        return Integer.numberOfTrailingZeros(b | 256);
    }

    /* renamed from: countTrailingZeroBits-VKZWuLQ, reason: not valid java name */
    public static final int m2121countTrailingZeroBitsVKZWuLQ(long j) {
        return Long.numberOfTrailingZeros(j);
    }

    /* renamed from: countTrailingZeroBits-WZ4Q5Ns, reason: not valid java name */
    public static final int m2122countTrailingZeroBitsWZ4Q5Ns(int i) {
        return Integer.numberOfTrailingZeros(i);
    }

    /* renamed from: countTrailingZeroBits-xj2QHRw, reason: not valid java name */
    public static final int m2123countTrailingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfTrailingZeros(s | 65536);
    }

    /* renamed from: takeHighestOneBit-VKZWuLQ, reason: not valid java name */
    public static final long m2133takeHighestOneBitVKZWuLQ(long j) {
        long jHighestOneBit = Long.highestOneBit(j);
        ULong.m2040constructorimpl(jHighestOneBit);
        return jHighestOneBit;
    }

    /* renamed from: takeHighestOneBit-WZ4Q5Ns, reason: not valid java name */
    public static final int m2134takeHighestOneBitWZ4Q5Ns(int i) {
        int iHighestOneBit = Integer.highestOneBit(i);
        UInt.m1961constructorimpl(iHighestOneBit);
        return iHighestOneBit;
    }

    /* renamed from: takeLowestOneBit-VKZWuLQ, reason: not valid java name */
    public static final long m2137takeLowestOneBitVKZWuLQ(long j) {
        long jLowestOneBit = Long.lowestOneBit(j);
        ULong.m2040constructorimpl(jLowestOneBit);
        return jLowestOneBit;
    }

    /* renamed from: takeLowestOneBit-WZ4Q5Ns, reason: not valid java name */
    public static final int m2138takeLowestOneBitWZ4Q5Ns(int i) {
        int iLowestOneBit = Integer.lowestOneBit(i);
        UInt.m1961constructorimpl(iLowestOneBit);
        return iLowestOneBit;
    }

    /* renamed from: countLeadingZeroBits-7apg3OU, reason: not valid java name */
    public static final int m2112countLeadingZeroBits7apg3OU(byte b) {
        return Integer.numberOfLeadingZeros(b & 255) - 24;
    }

    /* renamed from: countLeadingZeroBits-xj2QHRw, reason: not valid java name */
    public static final int m2115countLeadingZeroBitsxj2QHRw(short s) {
        return Integer.numberOfLeadingZeros(s & 65535) - 16;
    }

    /* renamed from: countOneBits-7apg3OU, reason: not valid java name */
    public static final int m2116countOneBits7apg3OU(byte b) {
        int i = b & 255;
        UInt.m1961constructorimpl(i);
        return Integer.bitCount(i);
    }

    /* renamed from: countOneBits-xj2QHRw, reason: not valid java name */
    public static final int m2119countOneBitsxj2QHRw(short s) {
        int i = s & 65535;
        UInt.m1961constructorimpl(i);
        return Integer.bitCount(i);
    }

    /* renamed from: takeHighestOneBit-7apg3OU, reason: not valid java name */
    public static final byte m2132takeHighestOneBit7apg3OU(byte b) {
        byte bHighestOneBit = (byte) Integer.highestOneBit(b & 255);
        UByte.m1884constructorimpl(bHighestOneBit);
        return bHighestOneBit;
    }

    /* renamed from: takeHighestOneBit-xj2QHRw, reason: not valid java name */
    public static final short m2135takeHighestOneBitxj2QHRw(short s) {
        short sHighestOneBit = (short) Integer.highestOneBit(s & 65535);
        UShort.m2147constructorimpl(sHighestOneBit);
        return sHighestOneBit;
    }

    /* renamed from: takeLowestOneBit-7apg3OU, reason: not valid java name */
    public static final byte m2136takeLowestOneBit7apg3OU(byte b) {
        byte bLowestOneBit = (byte) Integer.lowestOneBit(b & 255);
        UByte.m1884constructorimpl(bLowestOneBit);
        return bLowestOneBit;
    }

    /* renamed from: takeLowestOneBit-xj2QHRw, reason: not valid java name */
    public static final short m2139takeLowestOneBitxj2QHRw(short s) {
        short sLowestOneBit = (short) Integer.lowestOneBit(s & 65535);
        UShort.m2147constructorimpl(sLowestOneBit);
        return sLowestOneBit;
    }

    /* renamed from: rotateLeft-JSWoG40, reason: not valid java name */
    public static final long m2124rotateLeftJSWoG40(long j, int i) {
        long jRotateLeft = Long.rotateLeft(j, i);
        ULong.m2040constructorimpl(jRotateLeft);
        return jRotateLeft;
    }

    /* renamed from: rotateLeft-LxnNnR4, reason: not valid java name */
    public static final byte m2125rotateLeftLxnNnR4(byte b, int i) {
        byte bRotateLeft = NumbersKt__NumbersKt.rotateLeft(b, i);
        UByte.m1884constructorimpl(bRotateLeft);
        return bRotateLeft;
    }

    /* renamed from: rotateLeft-V7xB4Y4, reason: not valid java name */
    public static final int m2126rotateLeftV7xB4Y4(int i, int i2) {
        int iRotateLeft = Integer.rotateLeft(i, i2);
        UInt.m1961constructorimpl(iRotateLeft);
        return iRotateLeft;
    }

    /* renamed from: rotateLeft-olVBNx4, reason: not valid java name */
    public static final short m2127rotateLeftolVBNx4(short s, int i) {
        short sRotateLeft = NumbersKt__NumbersKt.rotateLeft(s, i);
        UShort.m2147constructorimpl(sRotateLeft);
        return sRotateLeft;
    }

    /* renamed from: rotateRight-JSWoG40, reason: not valid java name */
    public static final long m2128rotateRightJSWoG40(long j, int i) {
        long jRotateRight = Long.rotateRight(j, i);
        ULong.m2040constructorimpl(jRotateRight);
        return jRotateRight;
    }

    /* renamed from: rotateRight-LxnNnR4, reason: not valid java name */
    public static final byte m2129rotateRightLxnNnR4(byte b, int i) {
        byte bRotateRight = NumbersKt__NumbersKt.rotateRight(b, i);
        UByte.m1884constructorimpl(bRotateRight);
        return bRotateRight;
    }

    /* renamed from: rotateRight-V7xB4Y4, reason: not valid java name */
    public static final int m2130rotateRightV7xB4Y4(int i, int i2) {
        int iRotateRight = Integer.rotateRight(i, i2);
        UInt.m1961constructorimpl(iRotateRight);
        return iRotateRight;
    }

    /* renamed from: rotateRight-olVBNx4, reason: not valid java name */
    public static final short m2131rotateRightolVBNx4(short s, int i) {
        short sRotateRight = NumbersKt__NumbersKt.rotateRight(s, i);
        UShort.m2147constructorimpl(sRotateRight);
        return sRotateRight;
    }
}
