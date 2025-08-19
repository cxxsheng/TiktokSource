package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.strategy;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.strategy.FeedAwemeAiBusinessStrategy", f = "FeedAwemeAiBusinessStrategy.kt", i = {0, 0, 0}, l = {57}, m = "insertDefaultCards", n = {"this", "historyModule", "isNewGid"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes20.dex */
public final class FeedAwemeAiBusinessStrategy$insertDefaultCards$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FeedAwemeAiBusinessStrategy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAwemeAiBusinessStrategy$insertDefaultCards$1(FeedAwemeAiBusinessStrategy feedAwemeAiBusinessStrategy, Continuation<? super FeedAwemeAiBusinessStrategy$insertDefaultCards$1> continuation) {
        super(continuation);
        this.this$0 = feedAwemeAiBusinessStrategy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(false, false, false, this);
    }
}
