package com.ss.android.ugc.aweme.follow.tab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class BottomFollowHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile BottomFollowHomeTabConfigExtension LIZ;

    public static BottomFollowHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (BottomFollowHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new BottomFollowHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<BottomFollowHomeTab> LIZ() {
        return BottomFollowHomeTab.class;
    }
}
