package okio.internal;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class _Utf8Kt {
    public static final byte[] commonAsUtf8ToByteArray(String str) {
        int i;
        int i2;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt2 = str.charAt(i3);
            if (Intrinsics.compare((int) cCharAt2, 128) >= 0) {
                int length2 = str.length();
                int i4 = i3;
                while (i3 < length2) {
                    char cCharAt3 = str.charAt(i3);
                    if (Intrinsics.compare((int) cCharAt3, 128) < 0) {
                        byte b = (byte) cCharAt3;
                        int i5 = i4 + 1;
                        bArr[i4] = b;
                        i3++;
                        while (true) {
                            i4 = i5;
                            if (i3 >= length2 || Intrinsics.compare((int) str.charAt(i3), 128) >= 0) {
                                break;
                            }
                            i5++;
                            bArr[i4] = (byte) str.charAt(i3);
                            i3++;
                        }
                    } else {
                        if (Intrinsics.compare((int) cCharAt3, 2048) < 0) {
                            int i6 = i4 + 1;
                            bArr[i4] = (byte) ((cCharAt3 >> 6) | 192);
                            byte b2 = (byte) ((cCharAt3 & '?') | 128);
                            i = i6 + 1;
                            bArr[i6] = b2;
                        } else if (55296 <= cCharAt3 && cCharAt3 < 57344 && 1 != 0) {
                            if (Intrinsics.compare((int) cCharAt3, 56319) <= 0 && length2 > (i2 = i3 + 1) && 56320 <= (cCharAt = str.charAt(i2)) && cCharAt < 57344) {
                                int iCharAt = ((cCharAt3 << '\n') + str.charAt(i2)) - 56613888;
                                int i7 = i4 + 1;
                                bArr[i4] = (byte) ((iCharAt >> 18) | ReportExperiment.MASK_REPORT);
                                int i8 = i7 + 1;
                                bArr[i7] = (byte) (((iCharAt >> 12) & 63) | 128);
                                int i9 = i8 + 1;
                                bArr[i8] = (byte) (((iCharAt >> 6) & 63) | 128);
                                byte b3 = (byte) ((iCharAt & 63) | 128);
                                i = i9 + 1;
                                bArr[i9] = b3;
                                i3 += 2;
                                i4 = i;
                            } else {
                                i = i4 + 1;
                                bArr[i4] = 63;
                            }
                        } else {
                            int i10 = i4 + 1;
                            bArr[i4] = (byte) ((cCharAt3 >> '\f') | 224);
                            int i11 = i10 + 1;
                            bArr[i10] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            byte b4 = (byte) ((cCharAt3 & '?') | 128);
                            i = i11 + 1;
                            bArr[i11] = b4;
                        }
                        i3++;
                        i4 = i;
                    }
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr, i4);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                return bArrCopyOf;
            }
            bArr[i3] = (byte) cCharAt2;
            i3++;
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr, str.length());
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf2, "copyOf(...)");
        return bArrCopyOf2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        if ((r12[r0] & 192) == 128) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00db, code lost:
    
        if ((r12[r0] & 192) == 128) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String commonToUtf8String(byte[] r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal._Utf8Kt.commonToUtf8String(byte[], int, int):java.lang.String");
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = bArr.length;
        }
        return commonToUtf8String(bArr, i, i2);
    }
}
