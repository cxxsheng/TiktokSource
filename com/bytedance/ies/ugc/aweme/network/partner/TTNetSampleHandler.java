package com.bytedance.ies.ugc.aweme.network.partner;

import X.C1284570jQK;
import X.C1286200jSx;
import X.C1288920jXL;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TTNetSampleHandler implements InterfaceC1291470jbS {
    public static final TTNetSampleHandler LIZ = new TTNetSampleHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1288920jXL c1288920jXL = request.LIZJ;
        c1288920jXL.getClass();
        if (ListUtils.isEmpty((List) ((LinkedHashMap) c1288920jXL.LIZ).get(C1288920jXL.LIZLLL("x-tt-trace-log")))) {
            C1284570jQK c1284570jQK = C1286200jSx.LIZ;
            if (c1284570jQK.u) {
                if (c1284570jQK.LJIIJ() && c1284570jQK.j) {
                    request.LIZJ.LIZ("x-tt-trace-log", "01");
                } else {
                    if (c1284570jQK.i != 1 || !c1284570jQK.j) {
                        return;
                    }
                    request.LIZJ.LIZ("x-tt-trace-log", "02");
                }
            }
        }
    }
}
