package com.ss.android.ugc.aweme.payment.insert;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent", f = "PlayletInnerInsertAdComponent.kt", i = {0}, l = {364}, m = "requestAd", n = {"this"}, s = {"L$0"})
/* loaded from: classes28.dex */
public final class PlayletInnerInsertAdComponent$requestAd$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletInnerInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerInsertAdComponent$requestAd$1(PlayletInnerInsertAdComponent playletInnerInsertAdComponent, Continuation<? super PlayletInnerInsertAdComponent$requestAd$1> continuation) {
        super(continuation);
        this.this$0 = playletInnerInsertAdComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJLL(null, 0, null, this);
    }
}
