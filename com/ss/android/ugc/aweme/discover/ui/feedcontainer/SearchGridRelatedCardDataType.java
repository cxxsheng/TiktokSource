package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchGridRelatedCardDataType implements CachalotCardDataType {
    public static volatile SearchGridRelatedCardDataType LIZ;

    public static SearchGridRelatedCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGridRelatedCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGridRelatedCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "66668";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
