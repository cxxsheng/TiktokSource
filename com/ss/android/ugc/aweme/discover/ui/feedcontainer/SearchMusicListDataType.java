package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMusicListDataType implements CachalotCardDataType {
    public static volatile SearchMusicListDataType LIZ;

    public static SearchMusicListDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMusicListDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMusicListDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "22";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
