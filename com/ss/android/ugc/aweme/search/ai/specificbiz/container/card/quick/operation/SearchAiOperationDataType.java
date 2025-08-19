package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation;

import X.C1208190hR8;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiOperationDataType implements CachalotCardDataType {
    public static volatile SearchAiOperationDataType LIZ;

    public static SearchAiOperationDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOperationDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOperationDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "999671";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1208190hR8.class;
    }
}
