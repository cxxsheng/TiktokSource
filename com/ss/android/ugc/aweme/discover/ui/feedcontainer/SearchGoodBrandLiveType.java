package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodBrandLiveType extends AbstractC739802nx {
    public static volatile SearchGoodBrandLiveType LIZ;

    public static SearchGoodBrandLiveType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodBrandLiveType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodBrandLiveType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "139";
    }
}
