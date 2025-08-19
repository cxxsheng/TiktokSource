package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class StringDataType implements CachalotCardDataType {
    public static volatile StringDataType LIZ;

    public static StringDataType LIZ() {
        if (LIZ == null) {
            synchronized (StringDataType.class) {
                if (LIZ == null) {
                    LIZ = new StringDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "123456";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return String.class;
    }
}
