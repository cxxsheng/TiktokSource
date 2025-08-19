package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchHotSpotDiscussDataType implements CachalotCardDataType {
    public static volatile SearchHotSpotDiscussDataType LIZ;

    public static SearchHotSpotDiscussDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchHotSpotDiscussDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchHotSpotDiscussDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "3152128";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
