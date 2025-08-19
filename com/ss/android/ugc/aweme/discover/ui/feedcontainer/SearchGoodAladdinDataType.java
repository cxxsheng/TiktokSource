package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodAladdinDataType extends AbstractC739802nx {
    public static volatile SearchGoodAladdinDataType LIZ;

    public static SearchGoodAladdinDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodAladdinDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodAladdinDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "133";
    }
}
