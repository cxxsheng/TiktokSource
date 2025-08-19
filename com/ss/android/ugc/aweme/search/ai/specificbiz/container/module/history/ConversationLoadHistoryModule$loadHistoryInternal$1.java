package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.history.ConversationLoadHistoryModule", f = "ConversationLoadHistoryModule.kt", i = {0, 0}, l = {259}, m = "loadHistoryInternal", n = {"this", "feedModel"}, s = {"L$0", "L$1"})
/* loaded from: classes20.dex */
public final class ConversationLoadHistoryModule$loadHistoryInternal$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConversationLoadHistoryModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationLoadHistoryModule$loadHistoryInternal$1(ConversationLoadHistoryModule conversationLoadHistoryModule, Continuation<? super ConversationLoadHistoryModule$loadHistoryInternal$1> continuation) {
        super(continuation);
        this.this$0 = conversationLoadHistoryModule;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.O0(this);
    }
}
