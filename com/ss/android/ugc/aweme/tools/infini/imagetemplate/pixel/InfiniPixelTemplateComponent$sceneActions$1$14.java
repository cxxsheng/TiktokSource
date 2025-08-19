package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS7S0100200_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$14 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$14(Object obj) {
        super(0, obj, InfiniPixelTemplateComponent.class, "onShowAnimDone", "onShowAnimDone()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        Long l = infiniPixelTemplateComponent.E;
        if (l != null) {
            CreativeMonitorExperiment.LJII("tool_performance_image_template_panel_enter", new ALambdaS7S0100200_16(SystemClock.elapsedRealtime(), l.longValue(), infiniPixelTemplateComponent, 4));
        }
        infiniPixelTemplateComponent.E = null;
    }
}
