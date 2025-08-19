package com.ss.android.ugc.aweme.homepage.tab.business;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class DualRecommendHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile DualRecommendHomeTabConfigExtension LIZ;

    public static DualRecommendHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (DualRecommendHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new DualRecommendHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<DualRecommendHomeTab> LIZ() {
        return DualRecommendHomeTab.class;
    }
}
