package com.bytedance.creativex.mediaimport.view.internal.base;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectorViewModel", f = "BaseMaterialSelectorViewModel.kt", i = {}, l = {455}, m = "isAllValidates", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BaseMaterialSelectorViewModel$isAllValidates$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BaseMaterialSelectorViewModel<DATA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectorViewModel$isAllValidates$1(BaseMaterialSelectorViewModel<DATA> baseMaterialSelectorViewModel, Continuation<? super BaseMaterialSelectorViewModel$isAllValidates$1> continuation) {
        super(continuation);
        this.this$0 = baseMaterialSelectorViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.gl1(null, null, false, this);
    }
}
