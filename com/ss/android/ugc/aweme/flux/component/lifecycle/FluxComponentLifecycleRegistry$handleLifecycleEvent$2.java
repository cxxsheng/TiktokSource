package com.ss.android.ugc.aweme.flux.component.lifecycle;

import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry$handleLifecycleEvent$2", f = "FluxComponentLifecycleRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FluxComponentLifecycleRegistry$handleLifecycleEvent$2 extends SuspendLambda implements Function2<FluxComponentLifecycle.State, Continuation<? super FluxComponentLifecycle.State>, Object> {
    public final /* synthetic */ FluxComponentLifecycle.Event $event;
    public int label;
    public final /* synthetic */ FluxComponentLifecycleRegistry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentLifecycleRegistry$handleLifecycleEvent$2(FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry, FluxComponentLifecycle.Event event, Continuation<? super FluxComponentLifecycleRegistry$handleLifecycleEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = fluxComponentLifecycleRegistry;
        this.$event = event;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FluxComponentLifecycleRegistry$handleLifecycleEvent$2(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FluxComponentLifecycle.State state, Continuation<? super FluxComponentLifecycle.State> continuation) {
        return ((BaseContinuationImpl) create(state, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry = this.this$0;
            FluxComponentLifecycle.Event event = this.$event;
            fluxComponentLifecycleRegistry.g = event;
            return event.targetState();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
