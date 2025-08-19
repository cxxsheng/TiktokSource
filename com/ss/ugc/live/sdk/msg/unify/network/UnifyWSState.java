package com.ss.ugc.live.sdk.msg.unify.network;

import X.AbstractC2258041DJn;
import X.C1DHT;
import X.C1DJ1;
import X.C1DJK;
import X.C1DJL;
import X.C1DJO;
import X.C1DJS;
import X.C1DJX;
import X.C1DJY;
import X.C2258031DJm;
import X.C909770Zfo;
import X.InterfaceC2256891DFc;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UnifyWSState implements InterfaceC2256891DFc {
    public long LIZ;
    public C1DJS LIZIZ;
    public InterfaceC2256891DFc LIZJ;
    public final StateMachine<AbstractC2258041DJn, C1DJL, C1DJO> LIZLLL;
    public final IUnifyWSClient LJ;
    public final C1DHT LJFF;

    @Override // X.InterfaceC2256891DFc
    public final void onWSConnected() {
        this.LIZLLL.LIZLLL(C1DJY.LIZ);
    }

    public final boolean LIZJ() {
        C1DJS c1djs;
        if (Intrinsics.areEqual(this.LIZLLL.LIZIZ(), C2258031DJm.LIZ) && (c1djs = this.LIZIZ) != null && c1djs.isWsConnected()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2256891DFc
    public final void LIZ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        InterfaceC2256891DFc interfaceC2256891DFc = this.LIZJ;
        if (interfaceC2256891DFc != null) {
            interfaceC2256891DFc.LIZ(payloadItem);
        }
    }

    public final void LIZLLL(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        C1DJS c1djs = this.LIZIZ;
        if (c1djs != null) {
            c1djs.send(payloadItem);
        }
    }

    @Override // X.InterfaceC2256891DFc
    public final void onWSDisconnected(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZLLL.LIZLLL(new C1DJK(reason));
    }

    public UnifyWSState(IUnifyWSClient wsClient, C1DHT unifyTracer) {
        Intrinsics.checkNotNullParameter(wsClient, "wsClient");
        Intrinsics.checkNotNullParameter(unifyTracer, "unifyTracer");
        this.LJ = wsClient;
        this.LJFF = unifyTracer;
        C909770Zfo c909770Zfo = StateMachine.LIZJ;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 505);
        c909770Zfo.getClass();
        this.LIZLLL = C909770Zfo.LIZ(aLambdaS932S0100000_48);
    }

    public final void LIZIZ(String url, Map params, C1DJ1 OnUnifyWSListener, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(OnUnifyWSListener, "OnUnifyWSListener");
        this.LIZJ = OnUnifyWSListener;
        this.LIZIZ = this.LJ.connect(url, params, this, str);
        this.LIZLLL.LIZLLL(C1DJX.LIZ);
    }
}
