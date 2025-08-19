package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.model.RemoteCityFilterCardStruct;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchRemoteFilterFactoryDataType implements CachalotCardDataType {
    public static volatile SearchRemoteFilterFactoryDataType LIZ;

    public static SearchRemoteFilterFactoryDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchRemoteFilterFactoryDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchRemoteFilterFactoryDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "1266048";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return RemoteCityFilterCardStruct.class;
    }
}
