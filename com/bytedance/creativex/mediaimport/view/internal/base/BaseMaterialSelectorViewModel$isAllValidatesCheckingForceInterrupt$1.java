package com.bytedance.creativex.mediaimport.view.internal.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel", f = "BaseMaterialSelectorViewModel.kt", i = {0, 0, 0, 0, 0}, l = {466}, m = "isAllValidatesCheckingForceInterrupt", n = {"this", "incoming", "validator", "visible", "checkingForceInterrupt"}, s = {"L$0", "L$1", "L$3", "Z$0", "Z$1"})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, Continuation<? super BaseMaterialSelectorViewModel$isAllValidatesCheckingForceInterrupt$1> continuation) {
        super(continuation);
        this.this$0 = baseMaterialSelectorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.hl1(null, null, false, false, this);
    }
}
