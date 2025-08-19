package com.ss.android.ugc.aweme.flux.component.lifecycle;

import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry$_eventFlow$1$1", f = "FluxComponentLifecycleRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxComponentLifecycleRegistry$_eventFlow$1$1 extends SuspendLambda implements Function3<FluxComponentLifecycle.State, FluxComponentLifecycle.State, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ FluxComponentLifecycleRegistry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentLifecycleRegistry$_eventFlow$1$1(FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry, Continuation<? super FluxComponentLifecycleRegistry$_eventFlow$1$1> continuation) {
        super(3, continuation);
        this.this$0 = fluxComponentLifecycleRegistry;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FluxComponentLifecycle.State state, FluxComponentLifecycle.State state2, Continuation<? super Unit> continuation) {
        FluxComponentLifecycleRegistry$_eventFlow$1$1 fluxComponentLifecycleRegistry$_eventFlow$1$1 = new FluxComponentLifecycleRegistry$_eventFlow$1$1(this.this$0, continuation);
        fluxComponentLifecycleRegistry$_eventFlow$1$1.L$0 = state;
        fluxComponentLifecycleRegistry$_eventFlow$1$1.L$1 = state2;
        return fluxComponentLifecycleRegistry$_eventFlow$1$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.h.invoke(this.L$0, this.L$1);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
