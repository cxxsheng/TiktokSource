package com.ss.android.ugc.aweme.net.interceptor;

import X.C19343610fH;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class UserParamsHandler implements InterfaceC1291470jbS {
    public static final UserParamsHandler LIZ = new UserParamsHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (Intrinsics.areEqual(request.LIZIZ.LJFF.LIZ(), "/aweme/v1/user/")) {
            request.LIZIZ.LJI.LJ("address_book_access", String.valueOf(C19343610fH.LIZIZ.LIZIZ().LIZIZ()));
        }
    }
}
