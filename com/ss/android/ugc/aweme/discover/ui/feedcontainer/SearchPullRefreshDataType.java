package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchPullRefreshDataType implements CachalotCardDataType {
    public static volatile SearchPullRefreshDataType LIZ;

    public static SearchPullRefreshDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchPullRefreshDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchPullRefreshDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "1534848";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
