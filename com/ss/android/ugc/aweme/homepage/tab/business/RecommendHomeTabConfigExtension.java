package com.ss.android.ugc.aweme.homepage.tab.business;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class RecommendHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile RecommendHomeTabConfigExtension LIZ;

    public static RecommendHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (RecommendHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new RecommendHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<RecommendHomeTab> LIZ() {
        return RecommendHomeTab.class;
    }
}
