package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.datatype;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.SearchAISearchMoreCardModel;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAISearchMoreDataType implements CachalotCardDataType {
    public static volatile SearchAISearchMoreDataType LIZ;

    public static SearchAISearchMoreDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAISearchMoreDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAISearchMoreDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666777";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchAISearchMoreCardModel.class;
    }
}
