package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchBrandImageGoodType extends AbstractC739802nx {
    public static volatile SearchBrandImageGoodType LIZ;

    public static SearchBrandImageGoodType LIZ() {
        if (LIZ == null) {
            synchronized (SearchBrandImageGoodType.class) {
                if (LIZ == null) {
                    LIZ = new SearchBrandImageGoodType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "147";
    }
}
