package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchKYAlbumDataType implements CachalotCardDataType {
    public static volatile SearchKYAlbumDataType LIZ;

    public static SearchKYAlbumDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchKYAlbumDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchKYAlbumDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "7448832";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
