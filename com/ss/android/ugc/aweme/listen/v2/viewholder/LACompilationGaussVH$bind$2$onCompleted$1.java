package com.ss.android.ugc.aweme.listen.v2.viewholder;

import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import com.bytedance.dux.image.DuxImageView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2$onCompleted$1", f = "LACompilationGaussVH.kt", i = {0, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_12, MotionEventCompat.AXIS_GENERIC_14}, m = "invokeSuspend", n = {"start$iv", "$this$launch", "start$iv"}, s = {"J$0", "L$0", "J$0"})
/* loaded from: classes45.dex */
public final class LACompilationGaussVH$bind$2$onCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ DuxImageView $target;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LACompilationGaussVH$bind$2$onCompleted$1(Bitmap bitmap, DuxImageView duxImageView, Continuation<? super LACompilationGaussVH$bind$2$onCompleted$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$target = duxImageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LACompilationGaussVH$bind$2$onCompleted$1 lACompilationGaussVH$bind$2$onCompleted$1 = new LACompilationGaussVH$bind$2$onCompleted$1(this.$bitmap, this.$target, continuation);
        lACompilationGaussVH$bind$2$onCompleted$1.L$0 = obj;
        return lACompilationGaussVH$bind$2$onCompleted$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r9 = 2
            r1 = 1
            if (r0 == 0) goto L3f
            if (r0 == r1) goto L39
            if (r0 != r9) goto L80
            long r3 = r10.J$0
            java.lang.Object r7 = r10.L$1
            androidx.appcompat.widget.AppCompatImageView r7 = (androidx.appcompat.widget.AppCompatImageView) r7
            kotlin.ResultKt.throwOnFailure(r11)
        L17:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            if (r11 == 0) goto L1e
            r7.setImageBitmap(r11)
        L1e:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "gauss time: "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "LACompilationGaussVH"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            long r3 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r11)
            goto L1e
        L3f:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r6 = r10.L$0
            android.graphics.Bitmap r5 = r10.$bitmap
            com.bytedance.dux.image.DuxImageView r7 = r10.$target
            long r3 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.listen.v2.experiment.LAFeedBackgroundOptAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.listen.v2.util.ColorUtil r0 = com.ss.android.ugc.aweme.listen.v2.util.ColorUtil.LIZ
            r10.J$0 = r3
            r10.label = r1
            java.lang.Object r0 = r0.LIZIZ(r5, r7, r10)
            if (r0 != r8) goto L1e
            return r8
        L67:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2$onCompleted$1$1$1 r1 = new com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2$onCompleted$1$1$1
            r0 = 0
            r1.<init>(r7, r5, r0)
            r10.L$0 = r6
            r10.L$1 = r7
            r10.J$0 = r3
            r10.label = r9
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r10)
            if (r11 != r8) goto L17
            return r8
        L80:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.viewholder.LACompilationGaussVH$bind$2$onCompleted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
