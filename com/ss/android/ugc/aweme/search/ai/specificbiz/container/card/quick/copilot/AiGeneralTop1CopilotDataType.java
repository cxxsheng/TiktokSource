package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.copilot;

import X.C1205460hMj;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class AiGeneralTop1CopilotDataType implements CachalotCardDataType {
    public static volatile AiGeneralTop1CopilotDataType LIZ;

    public static AiGeneralTop1CopilotDataType LIZ() {
        if (LIZ == null) {
            synchronized (AiGeneralTop1CopilotDataType.class) {
                if (LIZ == null) {
                    LIZ = new AiGeneralTop1CopilotDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666368";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1205460hMj.class;
    }
}
