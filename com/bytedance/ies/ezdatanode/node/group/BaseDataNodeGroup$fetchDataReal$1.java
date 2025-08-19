package com.bytedance.ies.ezdatanode.node.group;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ezdatanode.node.group.BaseDataNodeGroup", f = "BaseDataNodeGroup.kt", i = {0}, l = {232}, m = "fetchDataReal", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class BaseDataNodeGroup$fetchDataReal$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseDataNodeGroup<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseDataNodeGroup$fetchDataReal$1(BaseDataNodeGroup<T> baseDataNodeGroup, Continuation<? super BaseDataNodeGroup$fetchDataReal$1> continuation) {
        super(continuation);
        this.this$0 = baseDataNodeGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIII(this);
    }
}
