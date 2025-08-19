package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data;

import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AiCardClientDataHolderType implements CachalotCardDataType {
    public static volatile AiCardClientDataHolderType LIZ;

    public static AiCardClientDataHolderType LIZ() {
        if (LIZ == null) {
            synchronized (AiCardClientDataHolderType.class) {
                if (LIZ == null) {
                    LIZ = new AiCardClientDataHolderType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666369";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return AiCardClientDataHolder.class;
    }
}
