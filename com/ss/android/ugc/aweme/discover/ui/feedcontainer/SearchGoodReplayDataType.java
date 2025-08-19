package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchGoodReplayDataType extends AbstractC739802nx {
    public static volatile SearchGoodReplayDataType LIZ;

    public static SearchGoodReplayDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGoodReplayDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGoodReplayDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "137";
    }
}
