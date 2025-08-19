package com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment3.feed.data.node.BaseMomentFeedDataNode", f = "BaseMomentFeedDataNode.kt", i = {0}, l = {85, 91}, m = "fetchDataReal$suspendImpl", n = {"$this"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class BaseMomentFeedDataNode$fetchDataReal$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseMomentFeedDataNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMomentFeedDataNode$fetchDataReal$1(BaseMomentFeedDataNode baseMomentFeedDataNode, Continuation<? super BaseMomentFeedDataNode$fetchDataReal$1> continuation) {
        super(continuation);
        this.this$0 = baseMomentFeedDataNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BaseMomentFeedDataNode.LJJIZ(this.this$0, this);
    }
}
