package com.tt.miniapp.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public class HexUtils {
    public static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0010, code lost:
    
        if (r3 <= 'f') goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0015, code lost:
    
        return (r3 - r1) + 10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x001c, code lost:
    
        if (r3 <= 'F') goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int decodeHexDigit(char r3) {
        /*
            r1 = 48
            if (r3 < r1) goto L1f
            r0 = 57
            if (r3 > r0) goto La
            int r3 = r3 - r1
            return r3
        La:
            r1 = 97
            if (r3 < r1) goto L16
            r0 = 102(0x66, float:1.43E-43)
            if (r3 > r0) goto L1f
        L12:
            int r3 = r3 - r1
            int r0 = r3 + 10
            return r0
        L16:
            r1 = 65
            if (r3 < r1) goto L1f
            r0 = 70
            if (r3 > r0) goto L1f
            goto L12
        L1f:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Unexpected hex digit: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.util.HexUtils.decodeHexDigit(char):int");
    }

    public static String encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = HEX_DIGITS;
            cArr[i] = cArr2[(b >> 4) & 15];
            i = i2 + 1;
            cArr[i2] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    public static byte[] decodeHex(String str) {
        if (str != null) {
            if (str.length() % 2 == 0) {
                int length = str.length() / 2;
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = (byte) ((decodeHexDigit(str.charAt(i2)) << 4) + decodeHexDigit(str.charAt(i2 + 1)));
                }
                return bArr;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected hex string: ");
            sb.append(str);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        throw new IllegalArgumentException("hex == null");
    }
}
