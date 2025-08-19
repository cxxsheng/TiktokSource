package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.SearchExperienceFilterStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchExperienceFilterDataType implements CachalotCardDataType {
    public static volatile SearchExperienceFilterDataType LIZ;

    public static SearchExperienceFilterDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchExperienceFilterDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchExperienceFilterDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "256";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchExperienceFilterStruct.class;
    }
}
