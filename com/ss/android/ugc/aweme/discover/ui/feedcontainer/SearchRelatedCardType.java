package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchRelatedCardType implements CachalotCardDataType {
    public static volatile SearchRelatedCardType LIZ;

    public static SearchRelatedCardType LIZ() {
        if (LIZ == null) {
            synchronized (SearchRelatedCardType.class) {
                if (LIZ == null) {
                    LIZ = new SearchRelatedCardType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "6";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
