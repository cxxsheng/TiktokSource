package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchBrandShopType extends AbstractC739802nx {
    public static volatile SearchBrandShopType LIZ;

    public static SearchBrandShopType LIZ() {
        if (LIZ == null) {
            synchronized (SearchBrandShopType.class) {
                if (LIZ == null) {
                    LIZ = new SearchBrandShopType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "148";
    }
}
