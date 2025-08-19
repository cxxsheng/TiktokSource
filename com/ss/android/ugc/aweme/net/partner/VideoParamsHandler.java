package com.ss.android.ugc.aweme.net.partner;

import X.C1690690tzM;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class VideoParamsHandler implements InterfaceC1291470jbS {
    public static final VideoParamsHandler LIZ = new VideoParamsHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (Cbof.LJI && Intrinsics.areEqual(request.LIZIZ.LJFF.LIZ(), "/aweme/v2/feed/")) {
            int iLJII = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJII();
            int iLJIIIIZZ = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIIZZ();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("powerMode", String.valueOf(iLJII));
            jsonObject.addProperty("thermalStatus", String.valueOf(iLJIIIIZZ));
            request.LIZIZ.LJI.LJ("client_status", jsonObject.toString());
        }
    }
}
