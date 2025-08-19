package com.ss.android.ugc.aweme.tools.infini.filter;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS7S0100200_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniFilterUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public InfiniFilterUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniFilterUIComponent.class, "mobShowPerf", "mobShowPerf(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        InfiniFilterUIComponent infiniFilterUIComponent = (InfiniFilterUIComponent) this.receiver;
        infiniFilterUIComponent.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_edit_filter_panel_enter", new ALambdaS7S0100200_16(SystemClock.elapsedRealtime(), j, infiniFilterUIComponent, 3));
        infiniFilterUIComponent.f13336t = false;
    }
}
