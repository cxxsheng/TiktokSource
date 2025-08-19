package com.ss.android.ugc.aweme.net.partner;

import X.C03S9;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.android.btm.api.tool.BtmDebugTool;
import com.bytedance.android.btm.api.tool.ToolNetRequestModel;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BtmDebugHandler implements InterfaceC1291470jbS {
    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        BtmDebugTool btmDebugTool = BtmDebugTool.INSTANCE;
        String strLIZ = C03S9.LIZ(request);
        Object objLIZ = request.LIZLLL.LIZ();
        if (objLIZ == null) {
            objLIZ = new Object();
        }
        btmDebugTool.onRequestIntercepted(new ToolNetRequestModel(strLIZ, objLIZ, request.LIZLLL.LIZ));
    }
}
