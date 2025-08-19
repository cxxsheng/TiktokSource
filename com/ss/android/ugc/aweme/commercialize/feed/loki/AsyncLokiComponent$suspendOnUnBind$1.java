package com.ss.android.ugc.aweme.commercialize.feed.loki;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent", f = "AsyncLokiComponent.kt", i = {0, 1, 2, 3}, l = {808, 815, 830, 833}, m = "suspendOnUnBind", n = {"this", "this", "this", "this"}, s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes40.dex */
public final class AsyncLokiComponent$suspendOnUnBind$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AsyncLokiComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncLokiComponent$suspendOnUnBind$1(AsyncLokiComponent asyncLokiComponent, Continuation<? super AsyncLokiComponent$suspendOnUnBind$1> continuation) {
        super(continuation);
        this.this$0 = asyncLokiComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJZZI(this);
    }
}
