package com.ss.android.ugc.aweme.flux.component.lifecycle;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry", f = "FluxComponentLifecycleRegistry.kt", i = {0, 0, 0}, l = {94, 106}, m = "handleLifecycleEvent", n = {"this", "event", "targetState"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes13.dex */
public final class FluxComponentLifecycleRegistry$handleLifecycleEvent$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FluxComponentLifecycleRegistry this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FluxComponentLifecycleRegistry$handleLifecycleEvent$1(FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry, Continuation<? super FluxComponentLifecycleRegistry$handleLifecycleEvent$1> continuation) {
        super(continuation);
        this.this$0 = fluxComponentLifecycleRegistry;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
