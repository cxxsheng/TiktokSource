package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodBrandListType extends AbstractC739802nx {
    public static volatile SearchGoodBrandListType LIZ;

    public static SearchGoodBrandListType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodBrandListType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodBrandListType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "136";
    }
}
