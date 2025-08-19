package com.ss.android.ugc.aweme.follow.tab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class FollowHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile FollowHomeTabConfigExtension LIZ;

    public static FollowHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (FollowHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new FollowHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<FollowHomeTab> LIZ() {
        return FollowHomeTab.class;
    }
}
