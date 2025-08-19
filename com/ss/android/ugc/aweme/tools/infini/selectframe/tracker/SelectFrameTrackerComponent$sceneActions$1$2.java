package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker;

import X.C2274291DtI;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SelectFrameTrackerComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public SelectFrameTrackerComponent$sceneActions$1$2(Object obj) {
        super(0, obj, SelectFrameTrackerComponent.class, "onCancelClick", "onCancelClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SelectFrameTrackerComponent selectFrameTrackerComponent = (SelectFrameTrackerComponent) this.receiver;
        selectFrameTrackerComponent.getClass();
        CreativeMonitorExperiment.LJII("click_select_frame_option", new ALambdaS902S0100000_18(selectFrameTrackerComponent, 754));
        C2274291DtI.LJ(selectFrameTrackerComponent).finish();
    }
}
