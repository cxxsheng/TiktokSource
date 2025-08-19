package com.bytedance.ies.ugc.aweme.classroom.outline;

import X.AbstractC374180Eez;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class OutlineOperationViewModel extends AbstractC374180Eez<OutlineOperationState> {
    public final MutableSharedFlow<OutlineOperationState> b;
    public final MutableSharedFlow<OutlineOperationState> c;

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<OutlineOperationState> Yk1() {
        return this.c;
    }

    public final void gl1() {
        el1(AFLambdaS318S0000000_20.get$arr$(68));
    }

    public OutlineOperationViewModel() {
        MutableSharedFlow<OutlineOperationState> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        this.b = MutableSharedFlow;
        this.c = MutableSharedFlow;
    }
}
