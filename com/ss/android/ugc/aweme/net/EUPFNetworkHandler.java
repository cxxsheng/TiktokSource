package com.ss.android.ugc.aweme.net;

import X.C03S9;
import X.C1291970jcG;
import X.C20149213lv;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.StringList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class EUPFNetworkHandler implements InterfaceC1291470jbS {
    public static final EUPFNetworkHandler LIZ = new EUPFNetworkHandler();
    public static final StringList LIZIZ = PlayerSettingCenter.getTrafficEUPFConfig().LIZLLL();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        StringList stringList;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (Cbof.LJI && (stringList = LIZIZ) != null && (!stringList.isEmpty())) {
            C1291970jcG.LIZ.getClass();
            int iLIZJ = C20149213lv.LIZJ();
            if (iLIZJ > 0) {
                Iterator<String> it = stringList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), C03S9.LIZ(request))) {
                        request.LIZIZ.LJI.LIZLLL("relay_flag", String.valueOf(iLIZJ));
                    }
                }
            }
        }
    }
}
