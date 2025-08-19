package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMixMovieDataType implements CachalotCardDataType {
    public static volatile SearchMixMovieDataType LIZ;

    public static SearchMixMovieDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixMovieDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixMovieDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "27";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
