package com.ss.android.ugc.aweme.listen.v2.util;

import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ColorUtil {
    public static final ColorUtil LIZ = new ColorUtil();

    public static float LIZ(float f) {
        float f2;
        float f3;
        float f4;
        float f5;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        if (fCoerceIn >= 0.5f) {
            f2 = (1.0f - fCoerceIn) / 0.5f;
            float f6 = 1 - f2;
            f3 = 3 * f6;
            f4 = f6 * f3 * f2;
            f5 = 0.6f;
        } else {
            f2 = fCoerceIn / 0.5f;
            float f7 = 1 - f2;
            f3 = 3 * f7;
            f4 = f7 * f3 * f2;
            f5 = 0.25f;
        }
        return ((f4 * f5) + (f3 * f2 * f2 * 0.7f) + (f2 * f2 * f2 * 1.0f)) * 1.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(android.graphics.Bitmap r7, com.bytedance.dux.image.DuxImageView r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$1
            if (r0 == 0) goto L46
            r5 = r9
            com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$1 r5 = (com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L46
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L4c
            java.lang.Object r8 = r5.L$0
            android.view.View r8 = (android.view.View) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
            r8.setBackground(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$2 r1 = new com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$2
            r0 = 0
            r1.<init>(r7, r0)
            r5.L$0 = r8
            r5.label = r3
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r5)
            if (r1 != r4) goto L26
            return r4
        L46:
            com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$1 r5 = new com.ss.android.ugc.aweme.listen.v2.util.ColorUtil$overlayGradientOnBlackBackground$1
            r5.<init>(r6, r9)
            goto L12
        L4c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.util.ColorUtil.LIZIZ(android.graphics.Bitmap, com.bytedance.dux.image.DuxImageView, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
