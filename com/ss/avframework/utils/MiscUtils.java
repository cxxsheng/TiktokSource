package com.ss.avframework.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class MiscUtils {
    public static AtomicInteger mUUIDSuffix = new AtomicInteger(0);

    public static String getUUID(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(mUUIDSuffix.incrementAndGet());
        String strRelease = StringBuilderCache.release(sb);
        if (str != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(strRelease);
            return StringBuilderCache.release(sb2);
        }
        return strRelease;
    }

    public static boolean chooseBestResolution(int i, int i2, int i3, int i4, int[] iArr, boolean z) {
        int i5;
        int i6;
        int i7;
        int i8;
        if (iArr == null || iArr.length < 2) {
            return false;
        }
        int i9 = iArr[0];
        int i10 = iArr[1];
        if (i10 > 1 && i9 > 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Using default adapted resolution(");
            sb.append(i9);
            sb.append("x");
            sb.append(i10);
            sb.append(")");
            AVLog.iod("MiscUtils", StringBuilderCache.release(sb));
            return true;
        }
        if (i >= 1 && i2 >= 1) {
            if (i3 < 1 || i4 < 1) {
                char c = 0;
                iArr[c] = i;
                iArr[1] = i2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Using source resolution as adapted resolution(");
                sb2.append(i);
                sb2.append("x");
                sb2.append(i2);
                sb2.append(")");
                AVLog.iod("MiscUtils", StringBuilderCache.release(sb2));
                return true;
            }
        } else if (i3 < 1 || i4 < 1) {
            return false;
        }
        if (i < 1 || i2 < 1) {
            char c2 = 0;
            iArr[c2] = i3;
            iArr[1] = i4;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Using reference resolution as adapted resolution(");
            sb3.append(i3);
            sb3.append("x");
            sb3.append(i4);
            sb3.append(")");
            AVLog.iod("MiscUtils", StringBuilderCache.release(sb3));
            return true;
        }
        if (z) {
            iArr[0] = i3;
            iArr[1] = i4;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Using reference resolution as adapted resolution(");
            sb4.append(i3);
            sb4.append("x");
            sb4.append(i4);
            sb4.append("). to avoid redraw when frame arrive mixer module");
            AVLog.iod("MiscUtils", StringBuilderCache.release(sb4));
            return true;
        }
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        while (true) {
            i5 = iMax;
            iMax = iMin;
            if (iMin == 0) {
                break;
            }
            iMin = i5 % iMin;
        }
        int i11 = i / i5;
        int i12 = i2 / i5;
        int i13 = i4 * i3;
        float f = ((i3 * 1.0f) / i4) / ((i * 1.0f) / i2);
        if (f >= 1.0f) {
            i6 = i3 / i11;
        } else {
            i6 = i4 / i12;
        }
        while (true) {
            if (i6 <= i5) {
                i7 = i11 * i6;
                i8 = i12 * i6;
                if (i7 * i8 >= i13 && ((f >= 1.0f && i7 >= i3) || (f <= 1.0f && i8 >= i4))) {
                    break;
                }
                i6++;
            } else {
                if (i6 < i5) {
                    return false;
                }
                i7 = i;
                i8 = i2;
            }
        }
        int i14 = ((i7 + 1) / 2) * 2;
        int i15 = ((i8 + 1) / 2) * 2;
        iArr[0] = i14;
        iArr[1] = i15;
        String str = String.format("adapted resolution(%dx%d) aspect(%dx%d) cap(%dx%d) ref(%dx%d)", Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Find best ");
        sb5.append(str);
        AVLog.iod("MiscUtils", StringBuilderCache.release(sb5));
        return true;
    }

    public static boolean cropAndScaleResolution(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2, int[] iArr3) {
        if (i < 1 || i2 < 1 || i4 < 1 || i3 < 1) {
            return false;
        }
        float f = i;
        float f2 = i2;
        float f3 = (f * 1.0f) / f2;
        float f4 = (i3 * 1.0f) / i4;
        iArr3[0] = i3;
        iArr3[1] = i4;
        if (f3 == f4) {
            iArr[1] = 0;
            iArr[0] = 0;
            iArr2[0] = i;
            iArr2[1] = i2;
            return true;
        }
        if (f3 > f4) {
            int i5 = (int) (f4 * f2);
            iArr2[0] = i5;
            iArr2[1] = i2;
            iArr[0] = (i - i5) / 2;
            iArr[1] = 0;
            return true;
        }
        iArr2[0] = i;
        int i6 = (int) (f / f4);
        iArr2[1] = i6;
        iArr[0] = 0;
        iArr[1] = (i2 - i6) / 2;
        return true;
    }
}
