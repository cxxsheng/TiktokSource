package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$onAsyncBind$2", f = "FeedPaymentAnnieXCardPresenter.kt", i = {}, l = {246, 247}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class FeedPaymentAnnieXCardPresenter$onAsyncBind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ VideoItemParams $model;
    public int label;
    public final /* synthetic */ FeedPaymentAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPaymentAnnieXCardPresenter$onAsyncBind$2(FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter, VideoItemParams videoItemParams, Continuation<? super FeedPaymentAnnieXCardPresenter$onAsyncBind$2> continuation) {
        super(2, continuation);
        this.this$0 = feedPaymentAnnieXCardPresenter;
        this.$model = videoItemParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPaymentAnnieXCardPresenter$onAsyncBind$2(this.this$0, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L52
            if (r0 == r2) goto L68
            if (r0 != r3) goto L78
            kotlin.ResultKt.throwOnFailure(r11)
        L11:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r2 = r10.this$0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = r10.$model
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r2.h
            if (r6 == 0) goto L4f
            boolean r0 = r2.LJJLJ()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.payment.experiment.WorkType r1 = com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment.LIZIZ()
            com.ss.android.ugc.aweme.payment.experiment.WorkType r0 = com.ss.android.ugc.aweme.payment.experiment.WorkType.ASYNC_BIND
            if (r1 != r0) goto L4f
            java.lang.String r1 = r2.LJJLIIIJJIZ()
            java.lang.String r0 = "tryPreloadLynxView"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r2.getQContext()
            androidx.fragment.app.FragmentActivity r3 = r0.activity()
            java.lang.String r4 = r2.i
            java.lang.String r1 = ""
            if (r4 != 0) goto L3f
            r4 = r1
        L3f:
            long r7 = X.InterfaceC1694710u5q.LIZJ
            X.0u5c r9 = new X.0u5c
            java.lang.String r0 = r2.i
            if (r0 == 0) goto L48
            r1 = r0
        L48:
            r0 = 0
            r9.<init>(r1, r0)
            X.C1694730u5s.LIZ(r3, r4, r5, r6, r7, r9)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            kotlin.ResultKt.throwOnFailure(r11)
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r1 = r10.this$0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r1.getQContext()
            android.content.Context r0 = r0.context()
            r10.label = r2
            java.lang.Object r0 = r1.LJJLIIIJLLLLLLLZ(r0, r10)
            if (r0 != r4) goto L6b
            return r4
        L68:
            kotlin.ResultKt.throwOnFailure(r11)
        L6b:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r1 = r10.this$0
            r10.label = r3
            java.lang.String r0 = "onAsyncBind"
            java.lang.Object r0 = r1.LJJZZI(r0, r10)
            if (r0 != r4) goto L11
            return r4
        L78:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$onAsyncBind$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
