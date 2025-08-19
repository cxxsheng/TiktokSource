package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodRecommendDataType extends AbstractC739802nx {
    public static volatile SearchGoodRecommendDataType LIZ;

    public static SearchGoodRecommendDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodRecommendDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodRecommendDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "2001";
    }
}
