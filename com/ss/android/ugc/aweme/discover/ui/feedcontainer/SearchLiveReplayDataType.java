package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchLiveReplayDataType implements CachalotCardDataType {
    public static volatile SearchLiveReplayDataType LIZ;

    public static SearchLiveReplayDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchLiveReplayDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchLiveReplayDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "75";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchLiveStruct.class;
    }
}
