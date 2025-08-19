package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.operation;

import X.C1208190hR8;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiCanvasOperationDataType implements CachalotCardDataType {
    public static volatile SearchAiCanvasOperationDataType LIZ;

    public static SearchAiCanvasOperationDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiCanvasOperationDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiCanvasOperationDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "999681";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1208190hR8.class;
    }
}
