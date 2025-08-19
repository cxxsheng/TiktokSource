package com.bytedance.ies.ugc.aweme.network.partner;

import X.C03S9;
import X.C1289040jXX;
import X.C489101oc;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.NetworkCommonParams;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes21.dex */
public final class CommonParamsHandler implements InterfaceC1291470jbS {
    public static final CommonParamsHandler LIZ = new CommonParamsHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!request.LIZ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLIZ = C03S9.LIZ(request);
        String str = request.LIZIZ.LIZLLL;
        Intrinsics.checkNotNullExpressionValue(str, "getHost(...)");
        NetworkCommonParams.loadTo$default(linkedHashMap, strLIZ, str, true, null, null, 48, null);
        C1289040jXX c1289040jXX = request.LIZIZ.LJI;
        Intrinsics.checkNotNullExpressionValue(c1289040jXX, "getQuery(...)");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c1289040jXX.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
        String strLIZ2 = C03S9.LIZ(request);
        Regex regex = C489101oc.LIZ;
        String stringValue = ABManager.getInstance().getStringValue(true, "aweme_request_hpack_optimization_v2", 31744, "");
        if (!Intrinsics.areEqual(stringValue, C489101oc.LIZ.getPattern())) {
            Intrinsics.checkNotNull(stringValue);
            C489101oc.LIZ = new Regex(stringValue);
        }
        if (C489101oc.LIZ.matches(strLIZ2)) {
            request.LIZJ.LJFF("force_tt_hpack_optimization", "true");
        }
    }
}
