package com.ss.android.ugc.aweme.im.picker.business.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.ConversationPageDataSource", f = "ConversationPageDataSource.kt", i = {0}, l = {87}, m = "getOriginPageList", n = {"this"}, s = {"L$0"})
/* loaded from: classes31.dex */
public final class ConversationPageDataSource$getOriginPageList$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ConversationPageDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationPageDataSource$getOriginPageList$1(ConversationPageDataSource conversationPageDataSource, Continuation<? super ConversationPageDataSource$getOriginPageList$1> continuation) {
        super(continuation);
        this.this$0 = conversationPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(0, 0, this);
    }
}
