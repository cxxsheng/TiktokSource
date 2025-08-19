package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class LifeVideoFeedDataType implements CachalotCardDataType {
    public static volatile LifeVideoFeedDataType LIZ;

    public static LifeVideoFeedDataType LIZ() {
        if (LIZ == null) {
            synchronized (LifeVideoFeedDataType.class) {
                if (LIZ == null) {
                    LIZ = new LifeVideoFeedDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "1522944";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
