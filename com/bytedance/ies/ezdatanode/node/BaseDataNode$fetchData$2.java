package com.bytedance.ies.ezdatanode.node;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezdatanode.node.BaseDataNode", f = "BaseDataNode.kt", i = {0, 0, 0, 0, 0}, l = {269}, m = "fetchData", n = {"this", "type", "triggerMillis", "isFetchSuccess", "isFetchEmpty"}, s = {"L$0", "L$1", "J$0", "I$0", "I$1"})
/* loaded from: classes24.dex */
public final class BaseDataNode$fetchData$2 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseDataNode<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNode$fetchData$2(BaseDataNode<T> baseDataNode, Continuation<? super BaseDataNode$fetchData$2> continuation) {
        super(continuation);
        this.this$0 = baseDataNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJII(false, this);
    }
}
