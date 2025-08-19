package com.bytedance.ies.ugc.aweme.classroom.course.video.resolution;

import X.AbstractC374180Eez;
import X.C842500Wub;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes14.dex */
public final class ResolutionChangeViewModel extends AbstractC374180Eez<C842500Wub> {
    public int b;
    public final MutableSharedFlow<C842500Wub> c = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
    public boolean d;

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<C842500Wub> Yk1() {
        return this.c;
    }

    public final void gl1() {
        el1(AFLambdaS318S0000000_20.get$arr$(60));
    }
}
