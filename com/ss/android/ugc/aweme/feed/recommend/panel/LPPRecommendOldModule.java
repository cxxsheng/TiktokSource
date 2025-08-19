package com.ss.android.ugc.aweme.feed.recommend.panel;

import X.C0UP2;
import X.C1092800eR1;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPLayoutOldExtension;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LPPRecommendOldModule implements LPPLayoutOldExtension {
    public static volatile LPPRecommendOldModule LIZ;

    public static LPPRecommendOldModule LIZIZ() {
        if (LIZ == null) {
            synchronized (LPPRecommendOldModule.class) {
                if (LIZ == null) {
                    LIZ = new LPPRecommendOldModule();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPLayoutOldExtension
    public final void type() {
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.LPPLayoutOldExtension
    public final C1092800eR1 LIZ(C0UP2 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C1092800eR1(params.LIZ);
    }
}
