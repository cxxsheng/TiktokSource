package com.ss.android.ugc.aweme.resize;

import X.C384080Eux;
import X.C704590Rde;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class EffectImageResizeUtilsKt {
    public static final TargetResizeMode LIZJ(C384080Eux c384080Eux) {
        if (c384080Eux == null) {
            return TargetResizeMode.NONE;
        }
        int i = c384080Eux.LIZLLL;
        if (i >= 0) {
            if (i < 2) {
                return TargetResizeMode.NONE;
            }
            if (i == 2) {
                return TargetResizeMode.SCALE_DOWN_TARGETSIZE;
            }
        }
        return TargetResizeMode.NONE;
    }

    public static final C384080Eux LIZ(C384080Eux c384080Eux) {
        int[] iArrLJII = C704590Rde.LJII();
        if (iArrLJII == null || iArrLJII.length != 2) {
            iArrLJII = new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
        }
        List targetSize = ArraysKt___ArraysKt.toList(iArrLJII);
        if (c384080Eux != null) {
            if (LIZJ(c384080Eux) == TargetResizeMode.SCALE_DOWN_TARGETSIZE) {
                return c384080Eux;
            }
            if (LIZJ(c384080Eux) == TargetResizeMode.NONE) {
                List<Integer> minSize = c384080Eux.LIZ;
                int i = c384080Eux.LIZJ;
                int i2 = c384080Eux.LIZLLL;
                String format = c384080Eux.LJ;
                Intrinsics.checkNotNullParameter(minSize, "minSize");
                Intrinsics.checkNotNullParameter(targetSize, "targetSize");
                Intrinsics.checkNotNullParameter(format, "format");
                return new C384080Eux(i, i2, format, minSize, targetSize);
            }
        }
        return new C384080Eux(MinResizeMode.NONE.getValue(), TargetResizeMode.NONE.getValue(), "", targetSize, targetSize);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0073 A[PHI: r8
      0x0073: PHI (r8v3 float) = (r8v2 float), (r8v4 float) binds: [B:12:0x0071, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LJ(int r8, int r9, android.graphics.Bitmap r10, boolean r11) {
        /*
            int r2 = r10.getWidth()
            int r7 = r10.getHeight()
            if (r2 <= 0) goto L7e
            if (r7 <= 0) goto L7e
            X.1DWT r4 = X.C1DWT.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[resize] scaleImage, scaleUp: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", sourceSize: "
            r1.append(r0)
            r1.append(r2)
            r5 = 32
            r1.append(r5)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "aigc_unify"
            X.C1G59.LJIILJJIL(r4, r3, r0)
            float r8 = (float) r8
            float r6 = (float) r2
            float r8 = r8 / r6
            float r2 = (float) r9
            float r1 = (float) r7
            float r2 = r2 / r1
            if (r11 == 0) goto L6f
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7a
        L3f:
            float r6 = r6 * r8
            int r7 = (int) r6
            float r1 = r1 * r8
            int r6 = (int) r1
            r0 = 1
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r10, r7, r6, r0)
            java.lang.String r0 = "createScaledBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[resize] scaleImage end, scaleUp: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = ", newSize: "
            r1.append(r0)
            r1.append(r7)
            r1.append(r5)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILJJIL(r4, r3, r0)
            return r2
        L6f:
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 >= 0) goto L7a
        L73:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L3f
            return r10
        L7a:
            r8 = r2
            if (r11 != 0) goto L3f
            goto L73
        L7e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt.LJ(int, int, android.graphics.Bitmap, boolean):android.graphics.Bitmap");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6 A[PHI: r10
      0x00e6: PHI (r10v1 int) = (r10v0 int), (r10v3 int) binds: [B:26:0x00e2, B:8:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.Bitmap LIZIZ(java.lang.String r13, android.graphics.Bitmap.Config r14, X.C384080Eux r15, int[] r16) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt.LIZIZ(java.lang.String, android.graphics.Bitmap$Config, X.0Eux, int[]):android.graphics.Bitmap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZLLL(java.lang.String r13, java.lang.String r14, X.C384080Eux r15, int[] r16, kotlin.coroutines.Continuation<? super kotlin.Pair<java.lang.String, java.lang.Boolean>> r17) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.resize.EffectImageResizeUtilsKt.LIZLLL(java.lang.String, java.lang.String, X.0Eux, int[], kotlin.coroutines.Continuation):java.lang.Object");
    }
}
