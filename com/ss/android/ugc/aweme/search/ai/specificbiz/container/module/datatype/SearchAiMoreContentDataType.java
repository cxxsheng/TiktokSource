package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.datatype;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.moremix.SearchAiMoreContentTitleCardInfo;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiMoreContentDataType implements CachalotCardDataType {
    public static volatile SearchAiMoreContentDataType LIZ;

    public static SearchAiMoreContentDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiMoreContentDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiMoreContentDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666778";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchAiMoreContentTitleCardInfo.class;
    }
}
