package com.ss.android.ugc.aweme.search.model;

import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AIFusionCardDataType implements CachalotCardDataType {
    public static volatile AIFusionCardDataType LIZ;

    public static AIFusionCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (AIFusionCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new AIFusionCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "994";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return FusionCardData.class;
    }
}
