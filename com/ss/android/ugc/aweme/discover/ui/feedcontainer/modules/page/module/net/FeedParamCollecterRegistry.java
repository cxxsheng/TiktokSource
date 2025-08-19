package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.C1172020gUn;
import X.C1172120gUx;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FeedParamCollecterRegistry implements IParamCollectorRegistry {
    public static volatile FeedParamCollecterRegistry LIZ;

    public static FeedParamCollecterRegistry LIZIZ() {
        if (LIZ == null) {
            synchronized (FeedParamCollecterRegistry.class) {
                if (LIZ == null) {
                    LIZ = new FeedParamCollecterRegistry();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.IParamCollectorRegistry
    public final void LIZ(C1172120gUx<C1172020gUn> paramsCollector) {
        Intrinsics.checkNotNullParameter(paramsCollector, "paramsCollector");
    }
}
