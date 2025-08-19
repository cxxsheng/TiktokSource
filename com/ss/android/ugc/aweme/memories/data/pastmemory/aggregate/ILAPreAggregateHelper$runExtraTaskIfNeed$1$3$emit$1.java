package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import X.C09H0;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAPreAggregateHelper$runExtraTaskIfNeed$1$3", f = "ILAPreAggregateHelper.kt", i = {}, l = {78, 79}, m = "emit", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C09H0<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1(C09H0<Object> c09h0, Continuation<? super ILAPreAggregateHelper$runExtraTaskIfNeed$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = c09h0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
