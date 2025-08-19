package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodLiveDataType extends AbstractC739802nx {
    public static volatile SearchGoodLiveDataType LIZ;

    public static SearchGoodLiveDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodLiveDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodLiveDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "131";
    }
}
