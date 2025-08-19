package com.ss.ugc.live.sdk.msg;

import X.AbstractC2257471DHi;
import X.AbstractC2258101DJt;
import X.C1DHU;
import X.C1DK1;
import X.C1DK2;
import X.C909770Zfo;
import X.InterfaceC2257431DHe;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class MessageState implements InterfaceC2257431DHe {
    public final StateMachine<C1DK2, AbstractC2257471DHi, AbstractC2258101DJt> a;
    public final C1DHU b;

    @Override // X.InterfaceC2257431DHe
    public final boolean isRunning() {
        return Intrinsics.areEqual(this.a.LIZIZ(), C1DK1.LIZ);
    }

    public MessageState(C1DHU stateListener, ILogger logger) {
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.b = stateListener;
        C909770Zfo c909770Zfo = StateMachine.LIZJ;
        ALambdaS520S0200000_48 aLambdaS520S0200000_48 = new ALambdaS520S0200000_48(this, logger, 124);
        c909770Zfo.getClass();
        this.a = C909770Zfo.LIZ(aLambdaS520S0200000_48);
    }
}
