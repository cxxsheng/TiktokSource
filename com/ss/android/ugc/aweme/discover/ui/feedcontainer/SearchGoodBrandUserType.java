package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodBrandUserType extends AbstractC739802nx {
    public static volatile SearchGoodBrandUserType LIZ;

    public static SearchGoodBrandUserType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodBrandUserType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodBrandUserType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "134";
    }
}
