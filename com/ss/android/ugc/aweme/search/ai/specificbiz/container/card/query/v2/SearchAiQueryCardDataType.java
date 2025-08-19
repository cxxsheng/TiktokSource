package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiQueryCardDataType implements CachalotCardDataType {
    public static volatile SearchAiQueryCardDataType LIZ;

    public static SearchAiQueryCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiQueryCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiQueryCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666779";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchAiQueryData.class;
    }
}
