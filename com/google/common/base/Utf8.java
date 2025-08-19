package com.google.common.base;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public final class Utf8 {
    public static boolean isWellFormed(byte[] bArr) {
        return isWellFormed(bArr, 0, bArr.length);
    }

    public static String unpairedSurrogateMsg(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static int encodedLength(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iEncodedLengthGeneral = length;
        while (true) {
            if (i < length) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt < 2048) {
                    iEncodedLengthGeneral += (127 - cCharAt) >>> 31;
                    i++;
                } else {
                    iEncodedLengthGeneral += encodedLengthGeneral(charSequence, i);
                    break;
                }
            } else {
                break;
            }
        }
        if (iEncodedLengthGeneral >= length) {
            return iEncodedLengthGeneral;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(iEncodedLengthGeneral + 4294967296L);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static int encodedLengthGeneral(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) != cCharAt) {
                        i++;
                    } else {
                        throw new IllegalArgumentException(unpairedSurrogateMsg(i));
                    }
                }
            }
            i++;
        }
        return i2;
    }

    public static boolean isWellFormed(byte[] bArr, int i, int i2) {
        int i3 = i2 + i;
        Preconditions.checkPositionIndexes(i, i3, bArr.length);
        while (i < i3) {
            if (bArr[i] < 0) {
                return isWellFormedSlowPath(bArr, i, i3);
            }
            i++;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isWellFormedSlowPath(byte[] r9, int r10, int r11) {
        /*
        L0:
            if (r10 < r11) goto L4
            r0 = 1
            return r0
        L4:
            int r8 = r10 + 1
            r7 = r9[r10]
            if (r7 >= 0) goto L61
            r6 = -32
            r3 = -65
            r5 = 0
            if (r7 >= r6) goto L1f
            if (r8 != r11) goto L14
            return r5
        L14:
            r0 = -62
            if (r7 < r0) goto L1e
            int r10 = r8 + 1
            r0 = r9[r8]
            if (r0 <= r3) goto L0
        L1e:
            return r5
        L1f:
            r0 = -16
            if (r7 >= r0) goto L40
            int r4 = r8 + 1
            if (r4 < r11) goto L28
            return r5
        L28:
            r2 = r9[r8]
            if (r2 > r3) goto L38
            r1 = -96
            if (r7 != r6) goto L39
            if (r2 < r1) goto L38
        L32:
            int r10 = r4 + 1
            r0 = r9[r4]
            if (r0 <= r3) goto L0
        L38:
            return r5
        L39:
            r0 = -19
            if (r7 != r0) goto L32
            if (r1 <= r2) goto L38
            goto L32
        L40:
            int r0 = r8 + 2
            if (r0 < r11) goto L45
            return r5
        L45:
            int r2 = r8 + 1
            r0 = r9[r8]
            if (r0 > r3) goto L60
            int r1 = r7 << 28
            int r0 = r0 + 112
            int r1 = r1 + r0
            int r0 = r1 >> 30
            if (r0 != 0) goto L60
            int r1 = r2 + 1
            r0 = r9[r2]
            if (r0 > r3) goto L60
            int r8 = r1 + 1
            r0 = r9[r1]
            if (r0 <= r3) goto L61
        L60:
            return r5
        L61:
            r10 = r8
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.base.Utf8.isWellFormedSlowPath(byte[], int, int):boolean");
    }
}
