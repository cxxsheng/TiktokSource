package com.ss.android.ugc.aweme.flux.core.data;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.core.data.FluxDataCoreViewModel$emitEvent$2", f = "FluxDataCoreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FluxDataCoreViewModel$emitEvent$2 extends SuspendLambda implements Function2<FluxComponentDataAction, Continuation<? super FluxComponentDataAction>, Object> {
    public final /* synthetic */ FluxComponentDataAction $action;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxDataCoreViewModel$emitEvent$2(FluxComponentDataAction fluxComponentDataAction, Continuation<? super FluxDataCoreViewModel$emitEvent$2> continuation) {
        super(2, continuation);
        this.$action = fluxComponentDataAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FluxDataCoreViewModel$emitEvent$2(this.$action, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FluxComponentDataAction fluxComponentDataAction, Continuation<? super FluxComponentDataAction> continuation) {
        return ((BaseContinuationImpl) create(fluxComponentDataAction, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return this.$action;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
