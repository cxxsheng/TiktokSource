package com.ss.android.ugc.aweme.watchlater.vm.dataflow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow", f = "WatchLaterDataFlow.kt", i = {0}, l = {108}, m = "doLoadMoreDownwards", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class WatchLaterDataFlow$doLoadMoreDownwards$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WatchLaterDataFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterDataFlow$doLoadMoreDownwards$1(WatchLaterDataFlow watchLaterDataFlow, Continuation<? super WatchLaterDataFlow$doLoadMoreDownwards$1> continuation) {
        super(continuation);
        this.this$0 = watchLaterDataFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Yk1(null, this);
    }
}
