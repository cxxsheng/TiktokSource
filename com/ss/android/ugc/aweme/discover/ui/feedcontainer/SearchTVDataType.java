package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchTVDataType implements CachalotCardDataType {
    public static volatile SearchTVDataType LIZ;

    public static SearchTVDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchTVDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchTVDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "26";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
