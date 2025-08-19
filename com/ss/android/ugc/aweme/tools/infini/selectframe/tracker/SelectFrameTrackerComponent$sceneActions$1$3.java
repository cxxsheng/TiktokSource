package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker;

import X.InterfaceC766750Tvi;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1S0010100_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFrameTrackerComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<Long, Boolean, Unit> {
    public SelectFrameTrackerComponent$sceneActions$1$3(Object obj) {
        super(2, obj, SelectFrameTrackerComponent.class, "onScroll", "onScroll(JZ)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Boolean bool) {
        invoke(l.longValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j, boolean z) {
        SelectFrameTrackerComponent selectFrameTrackerComponent = (SelectFrameTrackerComponent) this.receiver;
        selectFrameTrackerComponent.getClass();
        selectFrameTrackerComponent.setState(new ALambdaS1S0010100_18(j, z, 1));
        ((InterfaceC766750Tvi) selectFrameTrackerComponent.c.getValue(selectFrameTrackerComponent, SelectFrameTrackerComponent.f[1])).seek(j);
    }
}
