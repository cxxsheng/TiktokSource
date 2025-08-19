package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchLiveUserDataType implements CachalotCardDataType {
    public static volatile SearchLiveUserDataType LIZ;

    public static SearchLiveUserDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchLiveUserDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchLiveUserDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "76";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchLiveStruct.class;
    }
}
