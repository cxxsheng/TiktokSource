package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C0Y0L;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchExperienceDataType implements CachalotCardDataType {
    public static volatile SearchExperienceDataType LIZ;

    public static SearchExperienceDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchExperienceDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchExperienceDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "12";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C0Y0L.class;
    }
}
