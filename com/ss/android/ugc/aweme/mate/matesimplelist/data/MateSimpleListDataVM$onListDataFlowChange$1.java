package com.ss.android.ugc.aweme.mate.matesimplelist.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM", f = "MateSimpleListDataVM.kt", i = {0, 0}, l = {154, 164}, m = "onListDataFlowChange", n = {"this", "change"}, s = {"L$0", "L$1"})
/* loaded from: classes54.dex */
public final class MateSimpleListDataVM$onListDataFlowChange$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MateSimpleListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListDataVM$onListDataFlowChange$1(MateSimpleListDataVM mateSimpleListDataVM, Continuation<? super MateSimpleListDataVM$onListDataFlowChange$1> continuation) {
        super(continuation);
        this.this$0 = mateSimpleListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.dl1(null, this);
    }
}
