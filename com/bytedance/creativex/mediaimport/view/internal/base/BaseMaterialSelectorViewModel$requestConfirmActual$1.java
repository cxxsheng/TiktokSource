package com.bytedance.creativex.mediaimport.view.internal.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel", f = "BaseMaterialSelectorViewModel.kt", i = {0, 0}, l = {375}, m = "requestConfirmActual", n = {"this", "list"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$requestConfirmActual$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$requestConfirmActual$1(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, Continuation<? super BaseMaterialSelectorViewModel$requestConfirmActual$1> continuation) {
        super(continuation);
        this.this$0 = baseMaterialSelectorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.kl1(null, this);
    }
}
