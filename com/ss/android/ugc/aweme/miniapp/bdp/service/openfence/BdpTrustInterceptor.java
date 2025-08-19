package com.ss.android.ugc.aweme.miniapp.bdp.service.openfence;

import com.tt.miniapp.trust.BdpTrustServiceImpl;
import com.tt.miniapp.trust.DistrustUIType;
import com.tt.miniapp.trust.DistrustedCallback;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpTrustInterceptor implements BdpOpenInterceptor {
    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpOpenInterceptor
    public final boolean LIZ(final BdpOpenInterceptorChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return new BdpTrustServiceImpl().handleAppDistrusted(chain.LIZJ, "", null, DistrustUIType.FULL_SCREEN_H5, chain.LIZLLL, new DistrustedCallback() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.openfence.BdpTrustInterceptor$onIntercept$1
            @Override // com.tt.miniapp.trust.DistrustedCallback
            public final void distrustedUIContent(boolean z, Boolean bool, ArrayList<String> arrayList) {
                if (z) {
                    chain.LIZJ(true);
                }
            }
        });
    }
}
