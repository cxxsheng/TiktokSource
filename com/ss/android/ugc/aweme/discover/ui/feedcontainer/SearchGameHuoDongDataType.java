package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchGameHuoDongDataType implements CachalotCardDataType {
    public static volatile SearchGameHuoDongDataType LIZ;

    public static SearchGameHuoDongDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGameHuoDongDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGameHuoDongDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "9944320";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
