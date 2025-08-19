package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchLiveDataType implements CachalotCardDataType {
    public static volatile SearchLiveDataType LIZ;

    public static SearchLiveDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchLiveDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchLiveDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "74";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchLiveStruct.class;
    }
}
