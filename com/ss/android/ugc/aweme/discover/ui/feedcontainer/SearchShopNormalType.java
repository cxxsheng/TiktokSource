package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchShopNormalType extends AbstractC739802nx {
    public static volatile SearchShopNormalType LIZ;

    public static SearchShopNormalType LIZ() {
        if (LIZ == null) {
            synchronized (SearchShopNormalType.class) {
                if (LIZ == null) {
                    LIZ = new SearchShopNormalType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "140";
    }
}
