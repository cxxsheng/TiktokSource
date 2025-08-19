package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodBrandVideoType extends AbstractC739802nx {
    public static volatile SearchGoodBrandVideoType LIZ;

    public static SearchGoodBrandVideoType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodBrandVideoType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodBrandVideoType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "135";
    }
}
