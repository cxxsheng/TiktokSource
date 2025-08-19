package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.datatype;

import X.C1207200hPX;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class FormatAvatarListCardType implements CachalotCardDataType {
    public static volatile FormatAvatarListCardType LIZ;

    public static FormatAvatarListCardType LIZ() {
        if (LIZ == null) {
            synchronized (FormatAvatarListCardType.class) {
                if (LIZ == null) {
                    LIZ = new FormatAvatarListCardType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "666776";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C1207200hPX.class;
    }
}
