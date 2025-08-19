package com.ss.android.ugc.aweme.live.livehostimpl.network;

import X.C1288920jXL;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppendPbRequestHandler implements InterfaceC1291470jbS {
    public static final AppendPbRequestHandler LIZ = new AppendPbRequestHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1288920jXL c1288920jXL = request.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(request.LIZIZ.LJIIIIZZ);
        sb.append(", ");
        sb.append(request.LIZLLL.LIZ);
        c1288920jXL.LJFF("live_monitor_cost_call_adapter_key", StringBuilderCache.release(sb));
    }
}
