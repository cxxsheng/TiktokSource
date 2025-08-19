package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1", f = "FeedPaymentAnnieXCardPresenter.kt", i = {}, l = {316, 320}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FeedPaymentAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1(FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter, Continuation<? super FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1> continuation) {
        super(2, continuation);
        this.this$0 = feedPaymentAnnieXCardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 2
            r2 = 1
            if (r0 == 0) goto L2c
            if (r0 == r2) goto L42
            if (r0 != r3) goto L65
            kotlin.ResultKt.throwOnFailure(r6)
        L11:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r0 = r5.this$0
            boolean r0 = r0.LJJLJ()
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r0 = r5.this$0
            r0.LJJLIL()
        L1e:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r0 = r5.this$0
            r0.LJLIIIL(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r0 = r5.this$0
            r0.LJJLIIJ()
            goto L1e
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r1 = r5.this$0
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r1.getQContext()
            android.content.Context r0 = r0.context()
            r5.label = r2
            java.lang.Object r0 = r1.LJJLIIIJLLLLLLLZ(r0, r5)
            if (r0 != r4) goto L45
            return r4
        L42:
            kotlin.ResultKt.throwOnFailure(r6)
        L45:
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r0 = r5.this$0
            android.net.Uri r0 = r0.K
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            if (r0 != 0) goto L11
            com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter r1 = r5.this$0
            r5.label = r3
            java.lang.String r0 = "asyncPageSelected"
            java.lang.Object r0 = r1.LJJZZI(r0, r5)
            if (r0 != r4) goto L11
            return r4
        L65:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter$asyncPageSelected$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
