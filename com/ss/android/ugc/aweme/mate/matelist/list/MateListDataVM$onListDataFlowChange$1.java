package com.ss.android.ugc.aweme.mate.matelist.list;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.MateListDataVM", f = "MateListDataVM.kt", i = {0, 0}, l = {174, 184}, m = "onListDataFlowChange", n = {"this", "change"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MateListDataVM$onListDataFlowChange$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateListDataVM$onListDataFlowChange$1(MateListDataVM mateListDataVM, Continuation<? super MateListDataVM$onListDataFlowChange$1> continuation) {
        super(continuation);
        this.this$0 = mateListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.cl1(null, this);
    }
}
