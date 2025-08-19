package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.AbstractC374180Eez;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class ClassroomPreloadViewModel extends AbstractC374180Eez<InitiativeLoad> {
    public final MutableSharedFlow<InitiativeLoad> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<InitiativeLoad> Yk1() {
        return this.b;
    }

    public final void gl1(InitiativeLoadType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        el1(new ALambdaS850S0100000_19(type, 67));
    }
}
