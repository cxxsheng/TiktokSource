package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchToutiaoWebDataType implements CachalotCardDataType {
    public static volatile SearchToutiaoWebDataType LIZ;

    public static SearchToutiaoWebDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchToutiaoWebDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchToutiaoWebDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "898944";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
