package com.bytedance.squirtle.security.jump.arbiter;

import X.C1235250i8m;
import X.C1236820iBJ;
import X.C1557280qWB;
import X.InterfaceC1236930iBU;
import X.InterfaceC1571670qtO;
import X.RunnableC1236920iBT;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS203S1100000_27;
import kotlin.jvm.internal.ALambdaS41S2000000_15;

/* loaded from: classes21.dex */
public final class CheckUrlSafetyProxy implements InterfaceC1571670qtO {
    public final long LIZ = System.nanoTime();
    public boolean LIZIZ;
    public boolean LIZJ;
    public RunnableC1236920iBT LIZLLL;
    public final InterfaceC1236930iBU LJ;
    public final Handler LJFF;

    public final void LIZIZ() {
        RunnableC1236920iBT runnableC1236920iBT = this.LIZLLL;
        if (runnableC1236920iBT != null) {
            QmiHandler.removeCallbacks2(this.LJFF, runnableC1236920iBT);
        }
        this.LJ.LIZ((System.nanoTime() - this.LIZ) / 1000, this.LIZIZ);
    }

    @Override // X.InterfaceC1571670qtO
    public final void LIZ(String str, C1557280qWB c1557280qWB) {
        C1235250i8m.LIZJ("SeclinkArbiter", new ALambdaS203S1100000_27(str, c1557280qWB, 3));
        int i = 0;
        if (!this.LIZJ && !this.LIZIZ) {
            this.LIZJ = true;
            if (c1557280qWB != null && c1557280qWB.LIZJ == 9) {
                this.LJ.LIZJ();
            } else {
                InterfaceC1236930iBU interfaceC1236930iBU = this.LJ;
                if (c1557280qWB != null) {
                    i = c1557280qWB.LIZJ;
                }
                interfaceC1236930iBU.LIZIZ(i);
            }
            LIZIZ();
        }
    }

    @Override // X.InterfaceC1571670qtO
    public final void onFail(String str, String str2) {
        C1235250i8m.LIZJ("SeclinkArbiter", new ALambdaS41S2000000_15(str, str2, 3));
        if (!this.LIZJ && !this.LIZIZ) {
            this.LIZJ = true;
            this.LJ.onError(-1002);
            LIZIZ();
        }
    }

    public CheckUrlSafetyProxy(Uri uri, C1236820iBJ c1236820iBJ, TransmitHandler transmitHandler) {
        this.LJ = c1236820iBJ;
        this.LJFF = transmitHandler;
    }
}
