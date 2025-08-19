package kotlinx.serialization.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class InternalHexConverter {
    public static final InternalHexConverter INSTANCE = new InternalHexConverter();

    private final int hexToInt(char c) {
        if ('0' > c) {
            return -1;
        }
        if (c < ':') {
            return c - '0';
        }
        char c2 = 'A';
        if ('A' > c) {
            return -1;
        }
        if (c >= 'G') {
            c2 = 'a';
            if ('a' > c || c >= 'g') {
                return -1;
            }
        }
        return (c - c2) + 10;
    }

    public final String toHexString(int i) {
        byte[] bArr = new byte[4];
        int i2 = 0;
        do {
            bArr[i2] = (byte) (i >> (24 - (i2 * 8)));
            i2++;
        } while (i2 < 4);
        String strTrimStart = StringsKt__StringsKt.trimStart(printHexBinary(bArr, true), '0');
        if (strTrimStart.length() <= 0) {
            return "0";
        }
        return strTrimStart;
    }

    public final byte[] parseHexBinary(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        int length = s.length();
        if (length % 2 == 0) {
            byte[] bArr = new byte[length / 2];
            for (int i = 0; i < length; i += 2) {
                int iHexToInt = hexToInt(s.charAt(i));
                int i2 = i + 1;
                int iHexToInt2 = hexToInt(s.charAt(i2));
                if (iHexToInt != -1 && iHexToInt2 != -1) {
                    bArr[i / 2] = (byte) ((iHexToInt << 4) + iHexToInt2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Invalid hex chars: ");
                    sb.append(s.charAt(i));
                    sb.append(s.charAt(i2));
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
            }
            return bArr;
        }
        "HexBinary string must be even length".toString();
        throw new IllegalArgumentException("HexBinary string must be even length");
    }

    public final String printHexBinary(byte[] data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte b : data) {
            sb.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        if (z) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static /* synthetic */ String printHexBinary$default(InternalHexConverter internalHexConverter, byte[] bArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return internalHexConverter.printHexBinary(bArr, z);
    }
}
