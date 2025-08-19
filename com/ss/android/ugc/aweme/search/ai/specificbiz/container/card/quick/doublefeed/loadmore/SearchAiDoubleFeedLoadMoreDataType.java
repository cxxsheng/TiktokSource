package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore;

import X.C1208790hS6;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiDoubleFeedLoadMoreDataType implements CachalotCardDataType {
    public static volatile SearchAiDoubleFeedLoadMoreDataType LIZ;

    public static SearchAiDoubleFeedLoadMoreDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiDoubleFeedLoadMoreDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiDoubleFeedLoadMoreDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666790";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1208790hS6.class;
    }
}
