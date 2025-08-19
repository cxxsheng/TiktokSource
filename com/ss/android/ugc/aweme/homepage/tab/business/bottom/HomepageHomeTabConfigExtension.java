package com.ss.android.ugc.aweme.homepage.tab.business.bottom;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class HomepageHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile HomepageHomeTabConfigExtension LIZ;

    public static HomepageHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (HomepageHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new HomepageHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<HomepageHomeTab> LIZ() {
        return HomepageHomeTab.class;
    }
}
