package com.ss.android.ugc.aweme.feed.plato.business.experience.sequence;

import X.C03B3;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.SequenceUploadHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SingleFeatureUploadHandler implements InterfaceC1291470jbS {
    public static final SingleFeatureUploadHandler LIZ = new SingleFeatureUploadHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        SequenceUploadHandlerOld.LIZ.LJI(request, chain);
        SequenceUploadHandler.LIZ.LJI(request, chain);
        C03B3.LIZ.LIZJ(request.LIZIZ.LJFF.LIZ());
    }
}
