package com.ss.android.ugc.aweme.familiar.card;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter", f = "FamiliarFeedMateInserter.kt", i = {0, 0}, l = {108}, m = "tryInsertListWhenDataEmpty", n = {"this", "list"}, s = {"L$0", "L$1"})
/* loaded from: classes17.dex */
public final class FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FamiliarFeedMateInserter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1(FamiliarFeedMateInserter familiarFeedMateInserter, Continuation<? super FamiliarFeedMateInserter$tryInsertListWhenDataEmpty$1> continuation) {
        super(continuation);
        this.this$0 = familiarFeedMateInserter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, false, this);
    }
}
