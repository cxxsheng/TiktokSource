package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter", f = "CombineFilter.kt", i = {0, 0}, l = {29}, m = "onDataAccepted", n = {"dataContext", "dataList"}, s = {"L$0", "L$1"})
/* loaded from: classes49.dex */
public final class CombineFilter$onDataAccepted$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineFilter<DataType> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineFilter$onDataAccepted$1(CombineFilter<DataType> combineFilter, Continuation<? super CombineFilter$onDataAccepted$1> continuation) {
        super(continuation);
        this.this$0 = combineFilter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, null, this);
    }
}
