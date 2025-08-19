package com.ss.android.ugc.aweme.im.picker.business.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource", f = "ConversationPageDataSource.kt", i = {0, 0, 0}, l = {77}, m = "getData", n = {"this", "loaded", "count"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes31.dex */
public final class ConversationPageDataSource$getData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConversationPageDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationPageDataSource$getData$1(ConversationPageDataSource conversationPageDataSource, Continuation<? super ConversationPageDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = conversationPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
