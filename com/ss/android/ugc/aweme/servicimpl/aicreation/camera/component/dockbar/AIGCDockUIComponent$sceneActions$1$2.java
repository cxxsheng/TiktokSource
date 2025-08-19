package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.dockbar;

import X.C681100Qgr;
import X.InterfaceC681110Qgs;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCDockUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCDockUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, C681100Qgr.class, "toPreviewPhotos", "toPreviewPhotos()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C681100Qgr c681100Qgr = (C681100Qgr) this.receiver;
        c681100Qgr.s0().TY0(c681100Qgr.s0().KQ());
        ((InterfaceC681110Qgs) c681100Qgr.f.getValue(c681100Qgr, C681100Qgr.j[3])).i31(c681100Qgr.s0().Nv());
        CreativeMonitorExperiment.LJ("aigc_role_click_view");
    }
}
