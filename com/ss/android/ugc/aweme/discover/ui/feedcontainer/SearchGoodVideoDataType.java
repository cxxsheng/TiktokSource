package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodVideoDataType extends AbstractC739802nx {
    public static volatile SearchGoodVideoDataType LIZ;

    public static SearchGoodVideoDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodVideoDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodVideoDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "130";
    }
}
