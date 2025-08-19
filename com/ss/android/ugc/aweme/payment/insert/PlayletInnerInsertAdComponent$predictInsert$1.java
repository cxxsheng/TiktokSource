package com.ss.android.ugc.aweme.payment.insert;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.insert.PlayletInnerInsertAdComponent", f = "PlayletInnerInsertAdComponent.kt", i = {0, 0, 1, 1}, l = {314, 339}, m = "predictInsert", n = {"this", "anchorIndex", "this", "entertainmentPredictResult"}, s = {"L$0", "I$0", "L$0", "L$1"})
/* loaded from: classes28.dex */
public final class PlayletInnerInsertAdComponent$predictInsert$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletInnerInsertAdComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletInnerInsertAdComponent$predictInsert$1(PlayletInnerInsertAdComponent playletInnerInsertAdComponent, Continuation<? super PlayletInnerInsertAdComponent$predictInsert$1> continuation) {
        super(continuation);
        this.this$0 = playletInnerInsertAdComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJLJJLL(0, null, this);
    }
}
