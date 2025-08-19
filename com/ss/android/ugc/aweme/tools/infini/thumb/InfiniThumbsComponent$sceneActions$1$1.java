package com.ss.android.ugc.aweme.tools.infini.thumb;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniThumbsComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniThumbsComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniThumbsComponent.class, "onShow", "onShow()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniThumbsComponent infiniThumbsComponent = (InfiniThumbsComponent) this.receiver;
        infiniThumbsComponent.getClass();
        CreativeMonitorExperiment.LJII("show_select_frame", new ALambdaS902S0100000_18(infiniThumbsComponent, 793));
    }
}
