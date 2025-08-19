package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchWeakBannerType extends AbstractC739802nx {
    public static volatile SearchWeakBannerType LIZ;

    public static SearchWeakBannerType LIZ() {
        if (LIZ == null) {
            synchronized (SearchWeakBannerType.class) {
                if (LIZ == null) {
                    LIZ = new SearchWeakBannerType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "141";
    }
}
