package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card;

import X.C796902xA;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiBlankCardDataType implements CachalotCardDataType {
    public static volatile SearchAiBlankCardDataType LIZ;

    public static SearchAiBlankCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiBlankCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiBlankCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666981";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C796902xA.class;
    }
}
