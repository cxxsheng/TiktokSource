package com.ss.android.ugc.aweme.homepage.tab.business;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class ActivityHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile ActivityHomeTabConfigExtension LIZ;

    public static ActivityHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (ActivityHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new ActivityHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<ActivityHomeTab> LIZ() {
        return ActivityHomeTab.class;
    }
}
