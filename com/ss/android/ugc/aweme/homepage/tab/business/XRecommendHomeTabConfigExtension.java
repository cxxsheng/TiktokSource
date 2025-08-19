package com.ss.android.ugc.aweme.homepage.tab.business;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class XRecommendHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile XRecommendHomeTabConfigExtension LIZ;

    public static XRecommendHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (XRecommendHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new XRecommendHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<XRecommendHomeTab> LIZ() {
        return XRecommendHomeTab.class;
    }
}
