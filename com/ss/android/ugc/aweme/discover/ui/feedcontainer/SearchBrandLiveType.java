package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.AbstractC739802nx;

/* loaded from: classes12.dex */
public final class SearchBrandLiveType extends AbstractC739802nx {
    public static volatile SearchBrandLiveType LIZ;

    public static SearchBrandLiveType LIZ() {
        if (LIZ == null) {
            synchronized (SearchBrandLiveType.class) {
                if (LIZ == null) {
                    LIZ = new SearchBrandLiveType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "149";
    }
}
