package com.ss.android.ugc.aweme.payment.qpresenter.payment;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.qpresenter.payment.PlayletAnnieXCardPresenter", f = "PlayletAnnieXCardPresenter.kt", i = {0, 0, 0}, l = {224}, m = "processUrl", n = {"this", "aweme", "sourceTag"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes13.dex */
public final class PlayletAnnieXCardPresenter$processUrl$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletAnnieXCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletAnnieXCardPresenter$processUrl$1(PlayletAnnieXCardPresenter playletAnnieXCardPresenter, Continuation<? super PlayletAnnieXCardPresenter$processUrl$1> continuation) {
        super(continuation);
        this.this$0 = playletAnnieXCardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.X(null, null, null, this);
    }
}
