package com.ss.android.ugc.pendant_base.dylite_video_task;

import X.C1106430en0;
import X.C1106440en1;
import X.InterfaceC1101640efH;
import X.InterfaceC1102150eg6;
import X.InterfaceC1102410egW;
import X.InterfaceC1106450en2;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DyliteVideoTaskTrigger implements InterfaceC1102150eg6, InterfaceC1106450en2 {
    public static final C1106440en1 Companion = new Object() { // from class: X.0en1
    };
    public InterfaceC1101640efH delegate;

    @Override // X.InterfaceC1102150eg6
    public void onDestory() {
        ALog.i("DyliteVideoTaskTrigger", "onDestory");
        if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            C1106430en0.b.remove(this);
        } else {
            LuckyBirdServiceImpl.LIZ().LJIILLIIL(this);
        }
    }

    @Override // X.InterfaceC1106450en2
    public void onPause() {
        ALog.i("DyliteVideoTaskTrigger", "onPause");
        InterfaceC1101640efH interfaceC1101640efH = this.delegate;
        if (interfaceC1101640efH != null) {
            interfaceC1101640efH.LIZJ("");
        }
    }

    @Override // X.InterfaceC1106450en2
    public void onStart() {
        ALog.i("DyliteVideoTaskTrigger", "onStart");
        InterfaceC1101640efH interfaceC1101640efH = this.delegate;
        if (interfaceC1101640efH != null) {
            interfaceC1101640efH.LIZIZ("");
        }
    }

    @Override // X.InterfaceC1102150eg6
    public void onCreate(InterfaceC1102410egW task, InterfaceC1101640efH delegate) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ALog.i("DyliteVideoTaskTrigger", "onCreate");
        this.delegate = delegate;
        if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            C1106430en0.a.LIZLLL(this, true);
        } else {
            LuckyBirdServiceImpl.LIZ().LJIJI(this);
        }
    }
}
