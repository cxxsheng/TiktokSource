package com.ss.android.ugc.aweme.listen.v2.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeListFlow", f = "ListenAwemeListFlow.kt", i = {0}, l = {91}, m = "request", n = {"this"}, s = {"L$0"})
/* loaded from: classes20.dex */
public final class ListenAwemeListFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ListenAwemeListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeListFlow$request$1(ListenAwemeListFlow listenAwemeListFlow, Continuation<? super ListenAwemeListFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = listenAwemeListFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Il1(null, null, this);
    }
}
