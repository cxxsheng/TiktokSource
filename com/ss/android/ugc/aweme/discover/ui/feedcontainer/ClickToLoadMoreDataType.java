package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C777802u5;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class ClickToLoadMoreDataType implements CachalotCardDataType {
    public static volatile ClickToLoadMoreDataType LIZ;

    public static ClickToLoadMoreDataType LIZ() {
        if (LIZ == null) {
            synchronized (ClickToLoadMoreDataType.class) {
                if (LIZ == null) {
                    LIZ = new ClickToLoadMoreDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "223344";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return C777802u5.class;
    }
}
