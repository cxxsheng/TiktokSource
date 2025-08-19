package com.ss.android.ugc.aweme.bytebench;

import com.benchmark.IBTCHConfiguration;
import com.benchmark.IByteBenchConfiguration;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;

/* loaded from: classes46.dex */
public final class IBTCHGImpl implements IByteBenchConfiguration {
    public static volatile IBTCHGImpl LIZ;

    public static IBTCHGImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (IBTCHGImpl.class) {
                if (LIZ == null) {
                    LIZ = new IBTCHGImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.benchmark.IByteBenchConfiguration
    public final IBTCHConfiguration LIZ() {
        return (IBTCHConfiguration) ServiceManagerExt.getOrNull(IBTCHConfiguration.class);
    }
}
