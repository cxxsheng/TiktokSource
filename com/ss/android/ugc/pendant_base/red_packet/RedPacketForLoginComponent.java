package com.ss.android.ugc.pendant_base.red_packet;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1133650fUu;
import X.C1137910fbm;
import X.C1179530ggu;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1134950fX0;
import X.InterfaceC1141740fhx;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class RedPacketForLoginComponent extends AbstractC1133610fUq implements InterfaceC1141740fhx {
    public final Lazy c;

    @Override // X.InterfaceC1141740fhx
    public final void LJIIJ() {
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.c.getValue();
        if (iGoldBoosterService != null) {
            iGoldBoosterService.openLoginPage();
        }
    }

    @Override // X.InterfaceC1141740fhx
    public final void LJIIIIZZ() {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134950fX0.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1134950fX0) it.next()).LJIIIIZZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketForLoginComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(626));
    }

    @Override // X.InterfaceC1141740fhx
    public final void LJIIIZ(boolean z) {
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134950fX0.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1134950fX0) it.next()).LJIIIZ(z);
            }
        }
    }

    @Override // X.InterfaceC1141740fhx
    public final void LJ(String remindTime) {
        Intrinsics.checkNotNullParameter(remindTime, "remindTime");
        List listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134950fX0.class);
        if (listLLJZIJLIL != null) {
            Iterator it = listLLJZIJLIL.iterator();
            while (it.hasNext()) {
                ((InterfaceC1134950fX0) it.next()).LJ(remindTime);
            }
        }
    }

    @Override // X.InterfaceC1141740fhx
    public final void LJI(C1137910fbm data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<InterfaceC1134950fX0> listLLJZIJLIL = this.a.LLJZIJLIL(InterfaceC1134950fX0.class);
        if (listLLJZIJLIL != null) {
            for (InterfaceC1134950fX0 interfaceC1134950fX0 : listLLJZIJLIL) {
                interfaceC1134950fX0.LJI(data);
                interfaceC1134950fX0.LLLZIIL(new ALambdaS909S0100000_25(this, 325));
            }
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        InterfaceC1126510fJO topView;
        IGoldBoosterService iGoldBoosterService = (IGoldBoosterService) this.c.getValue();
        C1137910fbm c1137910fbmLJJIFFI = null;
        if (iGoldBoosterService != null) {
            if (c1133650fUu != null) {
                c1137910fbmLJJIFFI = c1133650fUu.LJJIFFI();
            }
            if (iGoldBoosterService.canStartAlienationTask(c1137910fbmLJJIFFI)) {
                InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) GoldPendantService.INSTANCE.query(InterfaceC1126420fJF.class);
                if (interfaceC1126420fJF != null && (topView = interfaceC1126420fJF.getTopView()) != null && topView.getView() != null) {
                    IGoldBoosterService iGoldBoosterService2 = (IGoldBoosterService) this.c.getValue();
                    if (iGoldBoosterService2 != null) {
                        iGoldBoosterService2.startAlienationTask();
                        return;
                    }
                    return;
                }
                C1179530ggu.LIZ.post(new Runnable() { // from class: com.ss.android.ugc.pendant_base.red_packet.RedPacketForLoginComponent$onProcessBar$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RedPacketForLoginComponent redPacketForLoginComponent = this.a;
                        MapModeKtxKt.runOnUiThread(redPacketForLoginComponent, 0L, new ALambdaS856S0100000_25(redPacketForLoginComponent, 479));
                    }
                });
            }
        }
    }
}
