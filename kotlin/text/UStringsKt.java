package kotlin.text;

import kotlin.KotlinNothingValueException;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.UnsignedKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class UStringsKt {
    public static final UByte toUByteOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUByteOrNull(str, 10);
    }

    public static final UInt toUIntOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUIntOrNull(str, 10);
    }

    public static final ULong toULongOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toULongOrNull(str, 10);
    }

    public static final UShort toUShortOrNull(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return toUShortOrNull(str, 10);
    }

    public static final short toUShort(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UShort uShortOrNull = toUShortOrNull(str);
        if (uShortOrNull != null) {
            return uShortOrNull.m2197unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final byte toUByte(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UByte uByteOrNull = toUByteOrNull(str);
        if (uByteOrNull != null) {
            return uByteOrNull.m1934unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final int toUInt(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str);
        if (uIntOrNull != null) {
            return uIntOrNull.m2013unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final long toULong(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongOrNull = toULongOrNull(str);
        if (uLongOrNull != null) {
            return uLongOrNull.m2092unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    /* renamed from: toString-JSWoG40, reason: not valid java name */
    public static final String m3327toStringJSWoG40(long j, int i) {
        CharsKt.checkRadix(i);
        return UnsignedKt.ulongToString(j, i);
    }

    /* renamed from: toString-LxnNnR4, reason: not valid java name */
    public static final String m3328toStringLxnNnR4(byte b, int i) {
        CharsKt.checkRadix(i);
        String string = Integer.toString(b & 255, i);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: toString-V7xB4Y4, reason: not valid java name */
    public static final String m3329toStringV7xB4Y4(int i, int i2) {
        CharsKt.checkRadix(i2);
        return UnsignedKt.ulongToString(i & 4294967295L, i2);
    }

    /* renamed from: toString-olVBNx4, reason: not valid java name */
    public static final String m3330toStringolVBNx4(short s, int i) {
        CharsKt.checkRadix(i);
        String string = Integer.toString(s & 65535, i);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final byte toUByte(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UByte uByteOrNull = toUByteOrNull(str, i);
        if (uByteOrNull != null) {
            return uByteOrNull.m1934unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final int toUInt(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull != null) {
            return uIntOrNull.m2013unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final long toULong(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        ULong uLongOrNull = toULongOrNull(str, i);
        if (uLongOrNull != null) {
            return uLongOrNull.m2092unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final UByte toUByteOrNull(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int iM2013unboximpl = uIntOrNull.m2013unboximpl();
        UInt.m1961constructorimpl(255);
        if (Integer.compare(iM2013unboximpl ^ Integer.MIN_VALUE, -2147483393) > 0) {
            return null;
        }
        byte b = (byte) iM2013unboximpl;
        UByte.m1884constructorimpl(b);
        return UByte.m1878boximpl(b);
    }

    public static final short toUShort(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UShort uShortOrNull = toUShortOrNull(str, i);
        if (uShortOrNull != null) {
            return uShortOrNull.m2197unboximpl();
        }
        StringsKt__StringNumberConversionsKt.numberFormatError(str);
        throw new KotlinNothingValueException();
    }

    public static final UShort toUShortOrNull(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UInt uIntOrNull = toUIntOrNull(str, i);
        if (uIntOrNull == null) {
            return null;
        }
        int iM2013unboximpl = uIntOrNull.m2013unboximpl();
        UInt.m1961constructorimpl(65535);
        if (Integer.compare(iM2013unboximpl ^ Integer.MIN_VALUE, -2147418113) > 0) {
            return null;
        }
        short s = (short) iM2013unboximpl;
        UShort.m2147constructorimpl(s);
        return UShort.m2141boximpl(s);
    }

    public static final UInt toUIntOrNull(String str, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            i2 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i2 = 0;
        }
        UInt.m1961constructorimpl(i);
        int i4 = 119304647;
        int i5 = 119304647;
        while (i2 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i2), i);
            if (iDigitOf < 0) {
                return null;
            }
            int i6 = i3 ^ Integer.MIN_VALUE;
            if (Integer.compare(i6, i5 ^ Integer.MIN_VALUE) > 0) {
                if (i5 == i4) {
                    i5 = (int) (((-1) & 4294967295L) / (i & 4294967295L));
                    if (Integer.compare(i6, i5 ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int i7 = i3 * i;
            UInt.m1961constructorimpl(i7);
            UInt.m1961constructorimpl(iDigitOf);
            int i8 = iDigitOf + i7;
            UInt.m1961constructorimpl(i8);
            if (Integer.compare(i8 ^ Integer.MIN_VALUE, i7 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            i3 = i8;
            i4 = 119304647;
        }
        return UInt.m1955boximpl(i3);
    }

    public static final ULong toULongOrNull(String str, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        CharsKt.checkRadix(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (Intrinsics.compare((int) cCharAt, 48) < 0) {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i2 = 1;
        } else {
            i2 = 0;
        }
        long j = i;
        ULong.m2040constructorimpl(j);
        long j2 = 0;
        long j3 = 0;
        long j4 = 512409557603043100L;
        while (i2 < length) {
            int iDigitOf = CharsKt__CharJVMKt.digitOf(str.charAt(i2), i);
            if (iDigitOf < 0) {
                return null;
            }
            long j5 = j3 ^ Long.MIN_VALUE;
            if (Long.compare(j5, j4 ^ Long.MIN_VALUE) > 0) {
                if (j4 == 512409557603043100L) {
                    if (j < j2) {
                        if (Long.MAX_VALUE < (j ^ Long.MIN_VALUE)) {
                            j4 = 0;
                        } else {
                            j4 = 1;
                        }
                    } else {
                        int i3 = 1;
                        long j6 = (Long.MAX_VALUE / j) << 1;
                        if ((((-1) - (j6 * j)) ^ Long.MIN_VALUE) < (j ^ Long.MIN_VALUE)) {
                            i3 = 0;
                        }
                        j4 = j6 + i3;
                    }
                    if (Long.compare(j5, j4 ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long j7 = j3 * j;
            ULong.m2040constructorimpl(j7);
            UInt.m1961constructorimpl(iDigitOf);
            long j8 = iDigitOf & 4294967295L;
            ULong.m2040constructorimpl(j8);
            j3 = j8 + j7;
            ULong.m2040constructorimpl(j3);
            if (Long.compare(j3 ^ Long.MIN_VALUE, j7 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i2++;
            j2 = 0;
        }
        return ULong.m2034boximpl(j3);
    }
}
