package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SingleCommentDataType implements CachalotCardDataType {
    public static volatile SingleCommentDataType LIZ;

    public static SingleCommentDataType LIZ() {
        if (LIZ == null) {
            synchronized (SingleCommentDataType.class) {
                if (LIZ == null) {
                    LIZ = new SingleCommentDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "240418";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
