package com.ss.android.ugc.aweme.net.partner;

import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class MarkRetrofitHandler implements InterfaceC1291470jbS {
    public static final MarkRetrofitHandler LIZ = new MarkRetrofitHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        request.LIZIZ(MarkRetrofitHandler.class, this);
    }
}
