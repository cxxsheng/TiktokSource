package com.ss.android.ugc.aweme.commerce.sdk.assistant;

import X.C2324421Frx;
import X.C2325971FuS;
import X.InterfaceC1101290eei;
import X.InterfaceC2325171FtA;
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
public final class DynamicStreamDataTask implements InterfaceC2325281FtL {
    public final boolean LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final InterfaceC2326351Fv4 LJ;
    public final InterfaceC2325401FtX LJFF;
    public final InterfaceC2325171FtA LJI;
    public final Function0<Unit> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final List<InterfaceC1101290eei> LJIIJJI;

    @Override // X.InterfaceC2325281FtL
    public final void LIZ() {
        this.LJIIJ = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        if (!this.LJIIIIZZ || !this.LJIIJ || ((ArrayList) this.LJIIJJI).isEmpty()) {
            return;
        }
        this.LJFF.LJIILJJIL(this.LJIIJJI);
        Task.call(new ACallableS436S0100000_50((Function0) new ALambdaS881S0100000_50(this, 181), 5), Task.UI_THREAD_EXECUTOR);
        ((ArrayList) this.LJIIJJI).clear();
        if (this.LJIIJ && this.LJIIIIZZ && this.LJIIIZ) {
            this.LJII.invoke();
        }
    }

    @Override // X.InterfaceC2325281FtL
    public final void start(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (this.LIZLLL && !this.LIZ) {
            this.LJ.LJI(new ALambdaS934S0100000_50(this, 131), this.LIZJ);
        } else {
            this.LJIIIIZZ = true;
        }
        if (this.LIZ) {
            this.LJFF.LJFF(false);
        }
        C2325971FuS.LJFF(this.LIZIZ, "request_stream_data_start");
        this.LJI.LIZ(new ALambdaS881S0100000_50(this, 180));
    }

    public DynamicStreamDataTask(boolean z, String monitorKey, boolean z2, boolean z3, HistoryMsgAIMiddleware historyMiddleware, C2324421Frx uiListOperator, InterfaceC2325171FtA msgMiddleware, Function0 onInitSuccess) {
        Intrinsics.checkNotNullParameter(monitorKey, "monitorKey");
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(msgMiddleware, "msgMiddleware");
        Intrinsics.checkNotNullParameter(onInitSuccess, "onInitSuccess");
        this.LIZ = z;
        this.LIZIZ = monitorKey;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = historyMiddleware;
        this.LJFF = uiListOperator;
        this.LJI = msgMiddleware;
        this.LJII = onInitSuccess;
        this.LJIIJJI = new ArrayList();
    }
}
