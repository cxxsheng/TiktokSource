package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodUserDataType extends AbstractC739802nx {
    public static volatile SearchGoodUserDataType LIZ;

    public static SearchGoodUserDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodUserDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodUserDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "132";
    }
}
