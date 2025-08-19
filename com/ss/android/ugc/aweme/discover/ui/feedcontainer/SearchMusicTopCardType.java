package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchMusicTopCardType implements CachalotCardDataType {
    public static volatile SearchMusicTopCardType LIZ;

    public static SearchMusicTopCardType LIZ() {
        if (LIZ == null) {
            synchronized (SearchMusicTopCardType.class) {
                if (LIZ == null) {
                    LIZ = new SearchMusicTopCardType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "8107393";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMusic.class;
    }
}
