package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter", f = "PlayletAnnieXCardPresenter.kt", i = {0, 0}, l = {152}, m = "onReceiveOpenFlow", n = {"this", "it"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class PlayletAnnieXCardPresenter$onReceiveOpenFlow$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletAnnieXCardPresenter$onReceiveOpenFlow$1(PlayletAnnieXCardPresenter playletAnnieXCardPresenter, Continuation<? super PlayletAnnieXCardPresenter$onReceiveOpenFlow$1> continuation) {
        super(continuation);
        this.this$0 = playletAnnieXCardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.V(null, this);
    }
}
