package com.ss.android.ugc.aweme.mate.matelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.data.MateListDataRepo$getListByBoth$2", f = "MateListDataRepo.kt", i = {0, 0, 0, 1, 1}, l = {125, 128}, m = "emit", n = {"this", "result", "isFromNet", "this", "result"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MateListDataRepo$getListByBoth$2$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateListDataRepo$getListByBoth$2<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MateListDataRepo$getListByBoth$2$emit$1(MateListDataRepo$getListByBoth$2<? super T> mateListDataRepo$getListByBoth$2, Continuation<? super MateListDataRepo$getListByBoth$2$emit$1> continuation) {
        super(continuation);
        this.this$0 = mateListDataRepo$getListByBoth$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
