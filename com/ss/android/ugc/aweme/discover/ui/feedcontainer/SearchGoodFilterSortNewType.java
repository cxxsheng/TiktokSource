package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodFilterSortNewType extends AbstractC739802nx {
    public static volatile SearchGoodFilterSortNewType LIZ;

    public static SearchGoodFilterSortNewType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodFilterSortNewType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodFilterSortNewType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "143";
    }
}
