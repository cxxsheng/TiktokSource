package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter", f = "FeedPaymentAnnieXCardPresenter.kt", i = {0, 0}, l = {1065}, m = "initAnnieEnv", n = {"this", "_context"}, s = {"L$0", "L$1"})
/* loaded from: classes28.dex */
public final class FeedPaymentAnnieXCardPresenter$initAnnieEnv$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FeedPaymentAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPaymentAnnieXCardPresenter$initAnnieEnv$1(FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter, Continuation<? super FeedPaymentAnnieXCardPresenter$initAnnieEnv$1> continuation) {
        super(continuation);
        this.this$0 = feedPaymentAnnieXCardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJLIIIJLLLLLLLZ(null, this);
    }
}
