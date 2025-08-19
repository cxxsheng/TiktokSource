package com.ss.android.ugc.aweme.discover.discuss.model;

import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class DiscussFilterModelDataType implements CachalotCardDataType {
    public static volatile DiscussFilterModelDataType LIZ;

    public static DiscussFilterModelDataType LIZ() {
        if (LIZ == null) {
            synchronized (DiscussFilterModelDataType.class) {
                if (LIZ == null) {
                    LIZ = new DiscussFilterModelDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "500983";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return DiscussFilterModel.class;
    }
}
