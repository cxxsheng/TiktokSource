package com.bytedance.ies.ugc.aweme.network.partner;

import X.C1289040jXX;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class DevicesNonNullHandler implements InterfaceC1291470jbS {
    public static final DevicesNonNullHandler LIZ = new DevicesNonNullHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1289040jXX c1289040jXX = request.LIZIZ.LJI;
        Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
        String strLIZJ = c1289040jXX.LIZJ("device_id");
        if (strLIZJ == null || StringsKt__StringsKt.isBlank(strLIZJ)) {
            c1289040jXX.LIZ.remove("device_id");
        }
    }
}
