package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore;

import X.C957403hx;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchAiViewMoreDataType implements CachalotCardDataType {
    public static volatile SearchAiViewMoreDataType LIZ;

    public static SearchAiViewMoreDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiViewMoreDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiViewMoreDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666553";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C957403hx.class;
    }
}
