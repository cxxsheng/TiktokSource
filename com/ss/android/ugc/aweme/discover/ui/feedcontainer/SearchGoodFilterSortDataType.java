package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodFilterSortDataType extends AbstractC739802nx {
    public static volatile SearchGoodFilterSortDataType LIZ;

    public static SearchGoodFilterSortDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodFilterSortDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodFilterSortDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "2002";
    }
}
