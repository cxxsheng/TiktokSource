package com.ss.android.ugc.aweme.player.sdk.psmv3.arch;

import X.C20072813Zb;
import X.C20108113fI;
import X.C20109213fT;
import X.C20109713fY;
import X.InterfaceC20091613cd;
import X.InterfaceC20109613fX;
import X.InterfaceC20110413ff;
import X.InterfaceC20110713fi;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.model.PrepareData;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ColdBootAsyncSessionProvider implements InterfaceC20110713fi {
    public final PlayerConfig.Type LIZ;
    public final IPlayInfoCallback LIZIZ;
    public InterfaceC20110413ff LIZJ;

    @Override // X.InterfaceC20110713fi
    public final void release() {
        throw null;
    }

    @Override // X.InterfaceC20110713fi
    public final PlaySessionV3 LIZIZ(PrepareData prepareData) {
        InterfaceC20110413ff interfaceC20110413ffLIZIZ = this.LIZJ;
        if (interfaceC20110413ffLIZIZ == null) {
            InterfaceC20109613fX.LIZ.getClass();
            interfaceC20110413ffLIZIZ = C20109713fY.LIZ().LIZIZ("coldBootAsyncPlayThread");
            this.LIZJ = interfaceC20110413ffLIZIZ;
        }
        C20108113fI.LIZ("ColdBootAsyncSessionProvider", new ALambdaS871S0100000_40(interfaceC20110413ffLIZIZ, 219));
        return new C20109213fT(this.LIZ, interfaceC20110413ffLIZIZ, new AccelerateSessionCallback(), this.LIZIZ);
    }

    public ColdBootAsyncSessionProvider(PlayerConfig.Type playerType, IPlayInfoCallback iPlayInfoCallback) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        this.LIZ = playerType;
        this.LIZIZ = iPlayInfoCallback;
    }

    public static final class AccelerateSessionCallback implements InterfaceC20091613cd {
        @Override // X.InterfaceC20091613cd
        public final void LJI(C20072813Zb c20072813Zb, final InterfaceC20110413ff interfaceC20110413ff) {
            if (interfaceC20110413ff == null) {
                return;
            }
            if (Intrinsics.areEqual(interfaceC20110413ff.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                C20108113fI.LIZ("ColdBootAsyncSessionProvider", AFLambdaS338S0000000_40.get$arr$(753));
                return;
            }
            if (c20072813Zb != null) {
                c20072813Zb.LJIIJ = true;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "UtilsKt_quitHandlerThread");
            transmitHandler.post(new Runnable() { // from class: X.13fW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20109613fX.LIZ.getClass();
                    C20109713fY.LIZ().LIZ(interfaceC20110413ff);
                }
            });
        }
    }
}
