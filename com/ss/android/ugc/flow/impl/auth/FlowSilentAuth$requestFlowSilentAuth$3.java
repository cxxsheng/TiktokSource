package com.ss.android.ugc.flow.impl.auth;

import androidx.core.view.MotionEventCompat;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.flow.impl.auth.FlowSilentAuth", f = "FlowSilentAuth.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "requestFlowSilentAuth", n = {}, s = {})
/* loaded from: classes45.dex */
public final class FlowSilentAuth$requestFlowSilentAuth$3 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FlowSilentAuth this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowSilentAuth$requestFlowSilentAuth$3(FlowSilentAuth flowSilentAuth, Continuation<? super FlowSilentAuth$requestFlowSilentAuth$3> continuation) {
        super(continuation);
        this.this$0 = flowSilentAuth;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, this);
    }
}
