package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchRecommendForYouDataType extends AbstractC739802nx {
    public static volatile SearchRecommendForYouDataType LIZ;

    public static SearchRecommendForYouDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchRecommendForYouDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchRecommendForYouDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "2006";
    }
}
