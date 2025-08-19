package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar;

import X.C2274291DtI;
import X.C680870QgU;
import X.InterfaceC680880QgV;
import X.InterfaceC692890Qzs;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class AIGCTopBarUIComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCTopBarUIComponent$sceneActions$1$1(Object obj) {
        super(0, obj, C680870QgU.class, "back", "back()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C680870QgU c680870QgU = (C680870QgU) this.receiver;
        InterfaceC680880QgV interfaceC680880QgVS0 = c680870QgU.s0();
        if (interfaceC680880QgVS0 != null && interfaceC680880QgVS0.exit()) {
            return;
        }
        ((InterfaceC692890Qzs) c680870QgU.f.getValue(c680870QgU, C680870QgU.l[2])).closeRecording();
        C2274291DtI.LJ(c680870QgU).finish();
    }
}
