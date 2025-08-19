package com.ss.android.ugc.aweme.listen.v2.presenter.cover;

import android.graphics.Bitmap;
import com.bytedance.dux.image.DuxImageView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1", f = "ListenAwemeBaseCoverPresenter.kt", i = {0, 1}, l = {71, 73}, m = "invokeSuspend", n = {"start$iv", "start$iv"}, s = {"J$0", "J$0"})
/* loaded from: classes45.dex */
public final class ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Bitmap $bitmap;
    public final /* synthetic */ DuxImageView $target;
    public long J$0;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1(Bitmap bitmap, DuxImageView duxImageView, Continuation<? super ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$target = duxImageView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1(this.$bitmap, this.$target, continuation);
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
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r8 = 2
            r1 = 1
            if (r0 == 0) goto L3f
            if (r0 == r1) goto L39
            if (r0 != r8) goto L7c
            long r3 = r9.J$0
            java.lang.Object r6 = r9.L$0
            androidx.appcompat.widget.AppCompatImageView r6 = (androidx.appcompat.widget.AppCompatImageView) r6
            kotlin.ResultKt.throwOnFailure(r10)
        L17:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 == 0) goto L1e
            r6.setImageBitmap(r10)
        L1e:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "gauss time: "
            r1.<init>(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "ListenAwemeCoverPresenter"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L39:
            long r3 = r9.J$0
            kotlin.ResultKt.throwOnFailure(r10)
            goto L1e
        L3f:
            kotlin.ResultKt.throwOnFailure(r10)
            android.graphics.Bitmap r5 = r9.$bitmap
            com.bytedance.dux.image.DuxImageView r6 = r9.$target
            long r3 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.listen.v2.experiment.LAFeedBackgroundOptAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.listen.v2.util.ColorUtil r0 = com.ss.android.ugc.aweme.listen.v2.util.ColorUtil.LIZ
            r9.J$0 = r3
            r9.label = r1
            java.lang.Object r0 = r0.LIZIZ(r5, r6, r9)
            if (r0 != r7) goto L1e
            return r7
        L65:
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()
            com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1$1$1 r1 = new com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1$1$1
            r0 = 0
            r1.<init>(r6, r5, r0)
            r9.L$0 = r6
            r9.J$0 = r3
            r9.label = r8
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r9)
            if (r10 != r7) goto L17
            return r7
        L7c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.listen.v2.presenter.cover.ListenAwemeBaseCoverPresenter$imageListener$1$onCompleted$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
