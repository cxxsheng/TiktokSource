package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.ContentFilterCardStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchContentFilterFactoryDataType implements CachalotCardDataType {
    public static volatile SearchContentFilterFactoryDataType LIZ;

    public static SearchContentFilterFactoryDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchContentFilterFactoryDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchContentFilterFactoryDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "1587968";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return ContentFilterCardStruct.class;
    }
}
