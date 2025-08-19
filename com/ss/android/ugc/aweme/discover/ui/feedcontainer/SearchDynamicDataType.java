package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchDynamicDataType implements CachalotCardDataType {
    public static volatile SearchDynamicDataType LIZ;

    public static SearchDynamicDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchDynamicDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchDynamicDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "999";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return DynamicCardData.class;
    }
}
