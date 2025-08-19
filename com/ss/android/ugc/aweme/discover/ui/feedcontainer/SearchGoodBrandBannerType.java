package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodBrandBannerType extends AbstractC739802nx {
    public static volatile SearchGoodBrandBannerType LIZ;

    public static SearchGoodBrandBannerType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodBrandBannerType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodBrandBannerType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "138";
    }
}
