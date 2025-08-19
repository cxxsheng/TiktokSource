package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.dockbar;

import X.C1496380ovx;
import X.C681100Qgr;
import X.C683080Qk3;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.AIGCLoraCameraZoomConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS20S0100001_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCDockUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCDockUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, C681100Qgr.class, "clickSwitchCamera", "clickSwitchCamera()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        float fLIZ;
        C681100Qgr c681100Qgr = (C681100Qgr) this.receiver;
        if (c681100Qgr.t0().getCameraFacing() == 1) {
            c681100Qgr.setState(AFLambdaS371S0000000_16.get$arr$(168));
            z = false;
        } else {
            c681100Qgr.setState(AFLambdaS371S0000000_16.get$arr$(169));
            z = true;
        }
        C683080Qk3 c683080Qk3 = (C683080Qk3) AIGCLoraCameraZoomConfig.LIZIZ.getValue();
        if (z) {
            fLIZ = c683080Qk3.LIZIZ();
        } else {
            fLIZ = c683080Qk3.LIZ();
        }
        c681100Qgr.t0().l0().getIRecorder().getCameraController().LLLFFI(new ALambdaS20S0100001_16(fLIZ, c681100Qgr, 0));
        c681100Qgr.t0().Ah1(false);
        c681100Qgr.t0().RD(false, C1496380ovx.LIZ("bpea-camera_tools_record_toolbar_switch"), "shoot_icon", false);
    }
}
