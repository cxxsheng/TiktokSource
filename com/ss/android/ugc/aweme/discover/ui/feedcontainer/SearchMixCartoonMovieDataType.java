package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMixCartoonMovieDataType implements CachalotCardDataType {
    public static volatile SearchMixCartoonMovieDataType LIZ;

    public static SearchMixCartoonMovieDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixCartoonMovieDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixCartoonMovieDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "25";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
