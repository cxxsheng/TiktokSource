package com.ss.android.ugc.aweme.commerce.sdk.assistant;

import X.C2324421Frx;
import X.InterfaceC1101290eei;
import X.InterfaceC2325201FtD;
import X.InterfaceC2325281FtL;
import X.InterfaceC2325401FtX;
import X.InterfaceC2326351Fv4;
import Y.ACallableS436S0100000_50;
import bolts.Task;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NormalStartTask implements InterfaceC2325281FtL {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final InterfaceC2326351Fv4 LIZJ;
    public final InterfaceC2325201FtD LIZLLL;
    public final InterfaceC2325401FtX LJ;
    public final Function0<Unit> LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final List<InterfaceC1101290eei> LJIIIZ;

    @Override // X.InterfaceC2325281FtL
    public final void LIZ() {
        this.LJIIIIZZ = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        if (!this.LJI || !this.LJII || !this.LJIIIIZZ || ((ArrayList) this.LJIIIZ).isEmpty()) {
            return;
        }
        this.LJ.LJIILJJIL(this.LJIIIZ);
        Task.call(new ACallableS436S0100000_50((Function0) new ALambdaS881S0100000_50(this, 182), 5), Task.UI_THREAD_EXECUTOR);
        ((ArrayList) this.LJIIIZ).clear();
        this.LJFF.invoke();
    }

    @Override // X.InterfaceC2325281FtL
    public final void start(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZ) {
            this.LIZJ.LJI(new ALambdaS934S0100000_50(this, 132), true);
        } else {
            this.LJI = true;
        }
        this.LIZLLL.LIZIZ(sessionId, new ALambdaS934S0100000_50(this, 133), true ^ this.LIZ, this.LIZIZ);
    }

    public NormalStartTask(boolean z, boolean z2, HistoryMsgAIMiddleware historyMiddleware, InterfaceC2325201FtD systemMsgMiddleware, C2324421Frx uiListOperator, Function0 onInitSuccess) {
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        Intrinsics.checkNotNullParameter(systemMsgMiddleware, "systemMsgMiddleware");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(onInitSuccess, "onInitSuccess");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = historyMiddleware;
        this.LIZLLL = systemMsgMiddleware;
        this.LJ = uiListOperator;
        this.LJFF = onInitSuccess;
        this.LJIIIZ = new ArrayList();
    }
}
