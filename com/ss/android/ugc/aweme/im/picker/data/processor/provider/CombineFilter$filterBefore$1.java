package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter", f = "CombineFilter.kt", i = {0}, l = {15}, m = "filterBefore", n = {"dataContext"}, s = {"L$0"})
/* loaded from: classes49.dex */
public final class CombineFilter$filterBefore$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineFilter<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineFilter$filterBefore$1(CombineFilter<DataType> combineFilter, Continuation<? super CombineFilter$filterBefore$1> continuation) {
        super(continuation);
        this.this$0 = combineFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
