package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMixFeedDataType implements CachalotCardDataType {
    public static volatile SearchMixFeedDataType LIZ;

    public static SearchMixFeedDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMixFeedDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMixFeedDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
