package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.FoldConversationFilter", f = "FoldConversationFilter.kt", i = {}, l = {14, 20}, m = "filterOut", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FoldConversationFilter$filterOut$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FoldConversationFilter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldConversationFilter$filterOut$1(FoldConversationFilter foldConversationFilter, Continuation<? super FoldConversationFilter$filterOut$1> continuation) {
        super(continuation);
        this.this$0 = foldConversationFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
