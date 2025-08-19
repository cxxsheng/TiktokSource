package com.bytedance.ies.ugc.aweme.classroom.lesson.vm;

import X.AbstractC374180Eez;
import X.AbstractC844450Wxk;
import X.C844640Wy3;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class ClassroomInitialRequestResultViewModel extends AbstractC374180Eez<C844640Wy3> {
    public final MutableSharedFlow<C844640Wy3> b = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<C844640Wy3> Yk1() {
        return this.b;
    }

    public final void gl1(AbstractC844450Wxk type) {
        Intrinsics.checkNotNullParameter(type, "type");
        el1(new ALambdaS851S0100000_20(type, 159));
    }
}
