package com.ss.android.ugc.aweme.net.partner;

import X.C03S9;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BcmChainHandler implements InterfaceC1291470jbS {
    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (request.LIZJ.LIZJ("Compressed-Bcm-Chain") != null) {
            return;
        }
        if (!Intrinsics.areEqual(request.LIZJ.LIZJ("Anniex-Prefetch"), ProfileManager.VERSION) && !Intrinsics.areEqual(request.LIZJ.LIZJ("Ec-Native-Prefetch"), ProfileManager.VERSION)) {
            z = false;
        } else {
            z = true;
        }
        String strLIZ = C03S9.LIZ(request);
        Boolean boolValueOf = Boolean.valueOf(z);
        String strLIZJ = request.LIZJ.LIZJ("prefetch-btm");
        EcomBcmTracker.LIZJ.getClass();
        String compressedBcmChain = EcomBcmTracker.LIZ().getCompressedBcmChain(strLIZ, boolValueOf, strLIZJ);
        if (compressedBcmChain != null) {
            request.LIZJ.LIZ("Compressed-Bcm-Chain", compressedBcmChain);
        }
    }
}
