package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1", f = "PadChannelNewYearShowVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super GradientDrawable>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1(Bitmap bitmap, Continuation<? super PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1(this.$bitmap, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super GradientDrawable> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[PHI: r1
      0x0048: PHI (r1v7 float) = (r1v6 float), (r1v10 float) binds: [B:12:0x003f, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            if (r0 != 0) goto L9b
            kotlin.ResultKt.throwOnFailure(r10)
            android.graphics.Bitmap r1 = r9.$bitmap
            java.lang.String r0 = "bitmap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r8 = 0
            com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy r0 = com.ss.android.ugc.aweme.serviceimpl.FamiliarToolsToolsServiceImpl.LJIIIZ()     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L1c
            r0.LJFF()     // Catch: java.lang.Exception -> L7f
            goto L1e
        L1c:
            r0 = r8
            goto L20
        L1e:
            X.1D8m r0 = X.C2255171D8m.LIZ
        L20:
            if (r0 == 0) goto L9a
            int r0 = r0.LJFF(r1)     // Catch: java.lang.Exception -> L7f
            r7 = 3
            float[] r3 = new float[r7]     // Catch: java.lang.Exception -> L7f
            int r2 = android.graphics.Color.red(r0)     // Catch: java.lang.Exception -> L7f
            int r1 = android.graphics.Color.green(r0)     // Catch: java.lang.Exception -> L7f
            int r0 = android.graphics.Color.blue(r0)     // Catch: java.lang.Exception -> L7f
            androidx.core.graphics.ColorUtils.RGBToHSL(r2, r1, r0, r3)     // Catch: java.lang.Exception -> L7f
            r6 = 2
            r2 = r3[r6]     // Catch: java.lang.Exception -> L7f
            r1 = 1056964608(0x3f000000, float:0.5)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L48
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 <= 0) goto L49
        L48:
            r2 = r1
        L49:
            r3[r6] = r2     // Catch: java.lang.Exception -> L7f
            int r1 = androidx.core.graphics.ColorUtils.HSLToColor(r3)     // Catch: java.lang.Exception -> L7f
            r0 = 1065353216(0x3f800000, float:1.0)
            int r5 = com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils.LIZLLL(r0, r1)     // Catch: java.lang.Exception -> L7f
            r0 = 1063675494(0x3f666666, float:0.9)
            int r4 = com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils.LIZLLL(r0, r1)     // Catch: java.lang.Exception -> L7f
            r0 = 0
            int r3 = com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils.LIZLLL(r0, r1)     // Catch: java.lang.Exception -> L7f
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable     // Catch: java.lang.Exception -> L7f
            r2.<init>()     // Catch: java.lang.Exception -> L7f
            r0 = 0
            r2.setGradientType(r0)     // Catch: java.lang.Exception -> L7f
            r2.setShape(r0)     // Catch: java.lang.Exception -> L7f
            int[] r1 = new int[r7]     // Catch: java.lang.Exception -> L7f
            r1[r0] = r3     // Catch: java.lang.Exception -> L7f
            r0 = 1
            r1[r0] = r4     // Catch: java.lang.Exception -> L7f
            r1[r6] = r5     // Catch: java.lang.Exception -> L7f
            r2.setColors(r1)     // Catch: java.lang.Exception -> L7f
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM     // Catch: java.lang.Exception -> L7f
            r2.setOrientation(r0)     // Catch: java.lang.Exception -> L7f
            return r2
        L7f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pad.cha1.ut.pad19"
            java.lang.String r2 = "gcolmas"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "ToolUtils#colorMask:"
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "ToolUtils"
            X.C109X.LIZIZ(r0, r1)
        L9a:
            return r8
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewholder.PadChannelNewYearShowVH$setData$5$1$1$1$onCompleted$1$mask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
