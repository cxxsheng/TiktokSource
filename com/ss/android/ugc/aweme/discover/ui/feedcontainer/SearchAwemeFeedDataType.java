package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAwemeFeedDataType implements CachalotCardDataType {
    public static volatile SearchAwemeFeedDataType LIZ;

    public static SearchAwemeFeedDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAwemeFeedDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAwemeFeedDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "66667";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchAwemeFeed.class;
    }
}
