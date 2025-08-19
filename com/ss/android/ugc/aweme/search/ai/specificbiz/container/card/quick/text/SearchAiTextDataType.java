package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text;

import X.C1207210hPY;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiTextDataType implements CachalotCardDataType {
    public static volatile SearchAiTextDataType LIZ;

    public static SearchAiTextDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiTextDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiTextDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "999670";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1207210hPY.class;
    }
}
