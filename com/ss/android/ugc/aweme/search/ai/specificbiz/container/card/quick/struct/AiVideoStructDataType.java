package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.struct;

import X.C778602uD;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AiVideoStructDataType implements CachalotCardDataType {
    public static volatile AiVideoStructDataType LIZ;

    public static AiVideoStructDataType LIZ() {
        if (LIZ == null) {
            synchronized (AiVideoStructDataType.class) {
                if (LIZ == null) {
                    LIZ = new AiVideoStructDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666550";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C778602uD.class;
    }
}
