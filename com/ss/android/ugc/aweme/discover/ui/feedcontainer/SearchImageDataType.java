package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C0Y0H;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchImageDataType implements CachalotCardDataType {
    public static volatile SearchImageDataType LIZ;

    public static SearchImageDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchImageDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchImageDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "11";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C0Y0H.class;
    }
}
