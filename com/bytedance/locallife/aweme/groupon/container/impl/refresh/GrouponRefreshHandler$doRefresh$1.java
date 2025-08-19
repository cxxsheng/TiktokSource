package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.GrouponRefreshHandler", f = "GrouponRefreshEngine.kt", i = {0, 0, 1, 1}, l = {259, 261}, m = "doRefresh", n = {"this", "event", "this", "data"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes17.dex */
public final class GrouponRefreshHandler$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ GrouponRefreshHandler<Data, ReqParams> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponRefreshHandler$doRefresh$1(GrouponRefreshHandler<Data, ReqParams> grouponRefreshHandler, Continuation<? super GrouponRefreshHandler$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = grouponRefreshHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
