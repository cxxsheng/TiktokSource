package com.ss.android.ugc.aweme.discover.interest.model;

import X.C407700Frx;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchInterestFilterCardDataType implements CachalotCardDataType {
    public static volatile SearchInterestFilterCardDataType LIZ;

    public static SearchInterestFilterCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchInterestFilterCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchInterestFilterCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "355";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C407700Frx.class;
    }
}
