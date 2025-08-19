package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchFunctionCardType extends AbstractC739802nx {
    public static volatile SearchFunctionCardType LIZ;

    public static SearchFunctionCardType LIZ() {
        if (LIZ == null) {
            synchronized (SearchFunctionCardType.class) {
                if (LIZ == null) {
                    LIZ = new SearchFunctionCardType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "142";
    }
}
