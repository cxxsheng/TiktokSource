package com.ss.android.ugc.pendant_base.new_user;

import X.AbstractC1133610fUq;
import X.C1126400fJD;
import X.C1128530fMe;
import X.C1130120fPD;
import X.C1132200fSZ;
import X.C1132340fSn;
import X.C1132450fSy;
import X.C1132470fT0;
import X.C1132990fTq;
import X.C1133630fUs;
import X.C1133640fUt;
import X.C1133650fUu;
import X.C964490b64;
import X.InterfaceC1132030fSI;
import X.InterfaceC1132210fSa;
import X.InterfaceC1132280fSh;
import X.InterfaceC1132500fT3;
import X.InterfaceC1132510fT4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.business_priority.PendantBusinessType;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes19.dex */
public final class NewUserPendantComponent extends AbstractC1133610fUq implements InterfaceC1132210fSa {
    public C964490b64 c;
    public boolean d;
    public int e;
    public C1132340fSn f;
    public final Lazy g;

    public final InterfaceC1132500fT3 LJJLJ() {
        return (InterfaceC1132500fT3) this.a.LJJ(InterfaceC1132500fT3.class);
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        InterfaceC1132510fT4 interfaceC1132510fT4 = (InterfaceC1132510fT4) GoldPendantService.INSTANCE.query(InterfaceC1132510fT4.class);
        if (interfaceC1132510fT4 != null) {
            interfaceC1132510fT4.LLJLLL(true);
        }
    }

    @Override // X.InterfaceC1132210fSa
    public final void LLLLLLZZ() {
        InterfaceC1132500fT3 interfaceC1132500fT3LJJLJ;
        ALog.i("NewUserPendantComponent", "tryPlayEnterPendantExtend is called.");
        C1130120fPD c1130120fPD = C1132470fT0.LIZJ;
        if (!C1132470fT0.LIZ()) {
            ALog.i("NewUserPendantComponent", "rewardInfo is null.");
            return;
        }
        if (c1130120fPD != null && (interfaceC1132500fT3LJJLJ = LJJLJ()) != null) {
            interfaceC1132500fT3LJJLJ.LLIIZ(c1130120fPD);
        }
        InterfaceC1132500fT3 interfaceC1132500fT3LJJLJ2 = LJJLJ();
        if (interfaceC1132500fT3LJJLJ2 != null) {
            interfaceC1132500fT3LJJLJ2.LLLFFI(new ALambdaS856S0100000_25(this, 461));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewUserPendantComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        EventBusWrapper.register(this);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 460));
    }

    @Override // X.InterfaceC1132210fSa
    public final void LJII(Long l) {
        C1130120fPD c1130120fPD;
        if (l != null && (c1130120fPD = C1132470fT0.LIZJ) != null) {
            c1130120fPD.LJ(l);
        }
        InterfaceC1132500fT3 interfaceC1132500fT3LJJLJ = LJJLJ();
        if (interfaceC1132500fT3LJJLJ != null) {
            interfaceC1132500fT3LJJLJ.LJII(l);
        }
        InterfaceC1132280fSh interfaceC1132280fSh = (InterfaceC1132280fSh) this.g.getValue();
        if (interfaceC1132280fSh != null) {
            interfaceC1132280fSh.LJII(l);
        }
    }

    @Override // X.InterfaceC1132210fSa
    public final void LJJJJ(C1130120fPD c1130120fPD) {
        C1132470fT0.LIZIZ(3);
        C1132470fT0.LIZJ = c1130120fPD;
        InterfaceC1132030fSI interfaceC1132030fSI = (InterfaceC1132030fSI) this.a.query(InterfaceC1132030fSI.class);
        if (interfaceC1132030fSI != null) {
            interfaceC1132030fSI.LJJJJIZL();
        }
    }

    @Override // X.InterfaceC1132210fSa
    public final void LLLZ(boolean z) {
        ALog.i("NewUserPendantComponent", "tryRestoreNormalPendent is called.");
        InterfaceC1132500fT3 interfaceC1132500fT3LJJLJ = LJJLJ();
        if (interfaceC1132500fT3LJJLJ != null) {
            interfaceC1132500fT3LJJLJ.LJJJIL(z);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLuckycatSendRewardInfo(C1130120fPD rewardInfo) {
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLuckycatSendRewardInfo, rewardInfo=");
        sb.append(rewardInfo);
        ALog.i("NewUserPendantComponent", StringBuilderCache.release(sb));
        LJII(rewardInfo.LIZ());
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        boolean zLJIIIZ;
        int iIntValue;
        C1130120fPD c1130120fPDLJIILLIIL;
        C1132340fSn c1132340fSnLIZIZ;
        C1133630fUs c1133630fUsLJIIJ;
        Integer numLJFF;
        C1132990fTq c1132990fTqLJIILIIL;
        int iLJ = 0;
        if (c1133640fUt != null && (c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL()) != null) {
            zLJIIIZ = c1132990fTqLJIILIIL.LJIIIZ();
        } else {
            zLJIIIZ = false;
        }
        C1132470fT0.LIZIZ = zLJIIIZ;
        if (c1133640fUt != null && (c1133630fUsLJIIJ = c1133640fUt.LJIIJ()) != null && (numLJFF = c1133630fUsLJIIJ.LJFF()) != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        C1132470fT0.LIZIZ(iIntValue);
        C964490b64 c964490b64LJIJI = null;
        if (c1133640fUt != null) {
            c1130120fPDLJIILLIIL = c1133640fUt.LJIILLIIL();
        } else {
            c1130120fPDLJIILLIIL = null;
        }
        C1132470fT0.LIZJ = c1130120fPDLJIILLIIL;
        int i = C1132200fSZ.c;
        if (C1132450fSy.LIZ() == PendantBusinessType.NEW_USER) {
            if (c1133640fUt != null) {
                iLJ = c1133640fUt.LJ();
            }
            this.e = iLJ;
            if (c1133640fUt != null) {
                c1132340fSnLIZIZ = c1133640fUt.LIZIZ();
            } else {
                c1132340fSnLIZIZ = null;
            }
            this.f = c1132340fSnLIZIZ;
            this.d = true;
        }
        if (c1133640fUt != null) {
            c964490b64LJIJI = c1133640fUt.LJIJI();
        }
        this.c = c964490b64LJIJI;
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        boolean zLJIIIZ;
        int iIntValue;
        C1130120fPD c1130120fPDLJJIII;
        Integer numLJFF;
        C1133630fUs c1133630fUsLJIIL;
        Integer numLJFF2;
        InterfaceC1132510fT4 interfaceC1132510fT4;
        C1132990fTq c1132990fTqLJIJI;
        if (c1133650fUu != null && (c1132990fTqLJIJI = c1133650fUu.LJIJI()) != null) {
            zLJIIIZ = c1132990fTqLJIJI.LJIIIZ();
        } else {
            zLJIIIZ = false;
        }
        C1132470fT0.LIZIZ = zLJIIIZ;
        if (c1133650fUu != null && (c1133630fUsLJIIL = c1133650fUu.LJIIL()) != null && (numLJFF2 = c1133630fUsLJIIL.LJFF()) != null) {
            iIntValue = numLJFF2.intValue();
            if (iIntValue >= 0 && iIntValue != C1132470fT0.LIZ && (interfaceC1132510fT4 = (InterfaceC1132510fT4) GoldPendantService.INSTANCE.query(InterfaceC1132510fT4.class)) != null) {
                interfaceC1132510fT4.LLJLLL(false);
            }
        } else {
            iIntValue = -1;
        }
        C1132470fT0.LIZIZ(iIntValue);
        C964490b64 c964490b64LJJIJ = null;
        if (c1133650fUu != null) {
            c1130120fPDLJJIII = c1133650fUu.LJJIII();
        } else {
            c1130120fPDLJJIII = null;
        }
        C1132470fT0.LIZJ = c1130120fPDLJJIII;
        if (c1133650fUu != null) {
            C1133630fUs c1133630fUsLJIIL2 = c1133650fUu.LJIIL();
            if (c1133630fUsLJIIL2 != null && (numLJFF = c1133630fUsLJIIL2.LJFF()) != null) {
                int iIntValue2 = numLJFF.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("widget_style:");
                sb.append(iIntValue2);
                sb.append(". from process bar");
                C1128530fMe.LIZ(StringBuilderCache.release(sb));
                if (iIntValue2 <= 3) {
                    HashMap map = new HashMap();
                    map.put("widget_style", String.valueOf(iIntValue2));
                    TrackerAttributionWrapper.LIZJ("new_landing_pendant_show", "com.ss.android.ugc.pendant_base.util.MobNewUserPendantHelper", "com.ss.android.ugc.pendant_base.util.MobNewUserPendantHelper", "mobNewLandingPendantShowEvent", "(I)V", "0", map);
                }
            }
            c964490b64LJJIJ = c1133650fUu.LJJIJ();
        }
        this.c = c964490b64LJJIJ;
    }
}
