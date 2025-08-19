package com.ss.android.ugc.aweme.commerce.sdk.assistant;

import X.C2324421Frx;
import X.InterfaceC1101290eei;
import X.InterfaceC2325281FtL;
import X.InterfaceC2325401FtX;
import X.InterfaceC2326351Fv4;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ReStartInShortTimeTask implements InterfaceC2325281FtL {
    public final InterfaceC2326351Fv4 LIZ;
    public final InterfaceC2325401FtX LIZIZ;
    public final Function0<Unit> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public final List<InterfaceC1101290eei> LJFF;

    @Override // X.InterfaceC2325281FtL
    public final void LIZ() {
        this.LJ = true;
        LIZIZ();
    }

    public final void LIZIZ() {
        if (!this.LIZLLL || !this.LJ || ((ArrayList) this.LJFF).isEmpty()) {
            return;
        }
        this.LIZIZ.LJIILJJIL(this.LJFF);
        this.LIZIZ.LJII(true);
        ((ArrayList) this.LJFF).clear();
        this.LIZJ.invoke();
    }

    @Override // X.InterfaceC2325281FtL
    public final void start(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ.LJI(new ALambdaS934S0100000_50(this, 134), false);
    }

    public ReStartInShortTimeTask(HistoryMsgAIMiddleware historyMiddleware, C2324421Frx uiListOperator, Function0 onInitSuccess) {
        Intrinsics.checkNotNullParameter(historyMiddleware, "historyMiddleware");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(onInitSuccess, "onInitSuccess");
        this.LIZ = historyMiddleware;
        this.LIZIZ = uiListOperator;
        this.LIZJ = onInitSuccess;
        this.LJFF = new ArrayList();
    }
}
