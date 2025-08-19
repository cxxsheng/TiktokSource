package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodNormalDataType extends AbstractC739802nx {
    public static volatile SearchGoodNormalDataType LIZ;

    public static SearchGoodNormalDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodNormalDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodNormalDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "129";
    }
}
