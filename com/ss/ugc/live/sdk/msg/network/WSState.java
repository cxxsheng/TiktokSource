package com.ss.ugc.live.sdk.msg.network;

import X.AbstractC2257721DIh;
import X.C1DFY;
import X.C1DHX;
import X.C1DI7;
import X.C1DI8;
import X.C1DIM;
import X.C1DIN;
import X.C1DIP;
import X.C1DJN;
import X.C2257651DIa;
import X.C2257661DIb;
import X.C2257711DIg;
import X.C2257731DIi;
import X.C909770Zfo;
import X.InterfaceC2256941DFh;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class WSState implements C1DFY, C1DHX {
    public C1DIP a;
    public C1DFY b;
    public C1DFY c;
    public final StateMachine<AbstractC2257721DIh, C1DIM, C1DJN> d;
    public final IWSClient e;

    @Override // X.C1DHX
    public final void LIZJ() {
        this.c = null;
    }

    @Override // X.C1DHX
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C1DFY
    public final void onWSConnected() {
        this.d.LIZLLL(C2257661DIb.LIZ);
    }

    public final boolean LJIIIZ() {
        return Intrinsics.areEqual(this.d.LIZIZ(), C2257731DIi.LIZ);
    }

    @Override // X.C1DHX
    public final boolean isWSConnected() {
        C1DIP c1dip;
        if (Intrinsics.areEqual(this.d.LIZIZ(), C2257711DIg.LIZ) && (c1dip = this.a) != null && c1dip.isWsConnected()) {
            return true;
        }
        return false;
    }

    @Override // X.C1DHX
    public final void LJFF(C1DFY c1dfy) {
        this.c = c1dfy;
    }

    @Override // X.C1DHX
    public final void LIZIZ(PayloadItem payloadItem) {
        C1DIP c1dip = this.a;
        if (c1dip != null) {
            c1dip.LIZIZ(payloadItem);
        }
    }

    @Override // X.C1DFY
    public final void LIZ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        C1DFY c1dfy = this.b;
        if (c1dfy != null) {
            c1dfy.LIZ(payloadItem);
        }
    }

    @Override // X.C1DFY
    public final void onWSDisconnected(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.d.LIZLLL(new C1DIN(reason));
    }

    public WSState(IWSClient wsClient) {
        Intrinsics.checkNotNullParameter(wsClient, "wsClient");
        this.e = wsClient;
        C909770Zfo c909770Zfo = StateMachine.LIZJ;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, LivePhotoEditExperiments.DEFAULT);
        c909770Zfo.getClass();
        this.d = C909770Zfo.LIZ(aLambdaS932S0100000_48);
    }

    @Override // X.C1DFY
    public final void LJ(PayloadItem payloadItem) {
        C1DFY c1dfy;
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (Intrinsics.areEqual(payloadItem.getPayloadType(), PayloadItemType.PAYLOAD_TYPE_UPLINK.getType()) && (c1dfy = this.c) != null) {
            c1dfy.LJ(payloadItem);
        }
    }

    public final void LJIIIIZZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.b = null;
        C1DIP c1dip = this.a;
        if (c1dip != null) {
            c1dip.disconnect();
        }
        this.a = null;
        this.d.LIZLLL(new C1DIN(reason));
    }

    public final void LJIIJ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (!isWSConnected()) {
            return;
        }
        C1DIP c1dip = this.a;
        if (!(c1dip instanceof IWSBridge2)) {
            c1dip = null;
        }
        IWSBridge2 iWSBridge2 = (IWSBridge2) c1dip;
        if (iWSBridge2 != null) {
            iWSBridge2.send(payloadItem);
        }
    }

    public final void LJI(String url, Map params, C1DI8 onWSListener, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
        this.b = onWSListener;
        this.a = this.e.connect(url, params, this, str);
        this.d.LIZLLL(C2257651DIa.LIZ);
    }

    public final void LJII(String url, Map params, Map headers, C1DI7 onWSListener, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(onWSListener, "onWSListener");
        this.b = onWSListener;
        IWSClient iWSClient = this.e;
        if (iWSClient != null) {
            this.a = ((InterfaceC2256941DFh) iWSClient).LIZ(url, params, headers, this, str);
            this.d.LIZLLL(C2257651DIa.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.msg.network.IWSClient2");
    }

    public final void LJIIJJI(String payloadType, byte[] payload, List headers, long j, long j2) {
        C1DIP c1dip;
        Intrinsics.checkNotNullParameter(payloadType, "payloadType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (isWSConnected() && (c1dip = this.a) != null) {
            c1dip.LIZJ(new PayloadItem(payloadType, "none", payload, headers, j, j2));
        }
    }
}
