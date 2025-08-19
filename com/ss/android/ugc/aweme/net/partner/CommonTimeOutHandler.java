package com.ss.android.ugc.aweme.net.partner;

import X.C03S9;
import X.C1292530jdA;
import X.C1292550jdC;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.network.http.BaseRequestContext;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.ttnet.http.RequestContext;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CommonTimeOutHandler implements InterfaceC1291470jbS {
    public static final CommonTimeOutHandler LIZ = new CommonTimeOutHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        BaseRequestContext baseRequestContext;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1292530jdA c1292530jdA = C1292550jdC.LIZ;
        if (c1292530jdA.LIZJ().contains(C03S9.LIZ(request))) {
            Object requestContext = request.LJIIIIZZ;
            if (requestContext == null) {
                requestContext = new RequestContext();
                request.LJIIIIZZ = requestContext;
            }
            if ((requestContext instanceof BaseRequestContext) && (baseRequestContext = (BaseRequestContext) requestContext) != null) {
                baseRequestContext.protect_timeout = c1292530jdA.LIZLLL();
                baseRequestContext.socket_connect_timeout = c1292530jdA.LIZ();
                baseRequestContext.socket_read_timeout = c1292530jdA.LJ();
                baseRequestContext.socket_write_timeout = c1292530jdA.LJFF();
            }
        }
    }
}
