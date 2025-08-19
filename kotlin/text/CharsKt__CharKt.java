package kotlin.text;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class CharsKt__CharKt extends CharsKt__CharJVMKt {
    public static boolean isSurrogate(char c) {
        return 55296 <= c && c < 57344;
    }

    public static String titlecase(char c) {
        return _OneToManyTitlecaseMappingsKt.titlecaseImpl(c);
    }

    public static final Integer digitToIntOrNull(char c) {
        Integer numValueOf = Integer.valueOf(CharsKt__CharJVMKt.digitOf(c, 10));
        if (numValueOf.intValue() < 0) {
            return null;
        }
        return numValueOf;
    }

    public static final char digitToChar(int i) {
        if (i >= 0 && i < 10) {
            return (char) (i + 48);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Int ");
        sb.append(i);
        sb.append(" is not a decimal digit");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final int digitToInt(char c) {
        int iDigitOf = CharsKt__CharJVMKt.digitOf(c, 10);
        if (iDigitOf >= 0) {
            return iDigitOf;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Char ");
        sb.append(c);
        sb.append(" is not a decimal digit");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final String plus(char c, String other) {
        Intrinsics.checkNotNullParameter(other, "other");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c);
        sb.append(other);
        return StringBuilderCache.release(sb);
    }

    public static final int digitToInt(char c, int i) {
        Integer numDigitToIntOrNull = digitToIntOrNull(c, i);
        if (numDigitToIntOrNull != null) {
            return numDigitToIntOrNull.intValue();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Char ");
        sb.append(c);
        sb.append(" is not a digit in the given radix=");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static final Integer digitToIntOrNull(char c, int i) {
        CharsKt.checkRadix(i);
        Integer numValueOf = Integer.valueOf(CharsKt__CharJVMKt.digitOf(c, i));
        if (numValueOf.intValue() < 0) {
            return null;
        }
        return numValueOf;
    }

    public static final char digitToChar(int i, int i2) {
        int i3;
        if (2 <= i2 && i2 < 37) {
            if (i >= 0 && i < i2) {
                if (i < 10) {
                    i3 = i + 48;
                } else {
                    i3 = ((char) (i + 65)) - '\n';
                }
                return (char) i3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Digit ");
            sb.append(i);
            sb.append(" does not represent a valid digit in radix ");
            sb.append(i2);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Invalid radix: ");
        sb2.append(i2);
        sb2.append(". Valid radix values are in range 2..36");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    public static boolean equals(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        if (upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean equals$default(char c, char c2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return equals(c, c2, z);
    }
}
