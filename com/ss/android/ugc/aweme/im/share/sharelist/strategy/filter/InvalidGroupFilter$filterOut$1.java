package com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.strategy.filter.InvalidGroupFilter", f = "InvalidGroupFilter.kt", i = {}, l = {12}, m = "filterOut", n = {}, s = {})
/* loaded from: classes54.dex */
public final class InvalidGroupFilter$filterOut$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ InvalidGroupFilter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvalidGroupFilter$filterOut$1(InvalidGroupFilter invalidGroupFilter, Continuation<? super InvalidGroupFilter$filterOut$1> continuation) {
        super(continuation);
        this.this$0 = invalidGroupFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
