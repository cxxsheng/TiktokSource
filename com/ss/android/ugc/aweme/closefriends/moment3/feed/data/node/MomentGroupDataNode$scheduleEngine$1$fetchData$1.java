package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.MomentGroupDataNode$scheduleEngine$1", f = "MomentGroupDataNode.kt", i = {0, 0, 1, 2}, l = {188, 194, 199}, m = "fetchData", n = {"this", "dataNodeList", "this", "this"}, s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes24.dex */
public final class MomentGroupDataNode$scheduleEngine$1$fetchData$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MomentGroupDataNode$scheduleEngine$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentGroupDataNode$scheduleEngine$1$fetchData$1(MomentGroupDataNode$scheduleEngine$1 momentGroupDataNode$scheduleEngine$1, Continuation<? super MomentGroupDataNode$scheduleEngine$1$fetchData$1> continuation) {
        super(continuation);
        this.this$0 = momentGroupDataNode$scheduleEngine$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
