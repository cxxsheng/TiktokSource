package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMixFusionDataType implements CachalotCardDataType {
    public static volatile SearchMixFusionDataType LIZ;

    public static SearchMixFusionDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixFusionDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixFusionDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "996";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
