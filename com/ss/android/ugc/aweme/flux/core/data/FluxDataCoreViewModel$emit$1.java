package com.ss.android.ugc.aweme.flux.core.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel", f = "FluxDataCoreViewModel.kt", i = {0, 0}, l = {116}, m = "emit", n = {"this", "currentState"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class FluxDataCoreViewModel$emit$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FluxDataCoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxDataCoreViewModel$emit$1(FluxDataCoreViewModel fluxDataCoreViewModel, Continuation<? super FluxDataCoreViewModel$emit$1> continuation) {
        super(continuation);
        this.this$0 = fluxDataCoreViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.bl1(null, null, this);
    }
}
