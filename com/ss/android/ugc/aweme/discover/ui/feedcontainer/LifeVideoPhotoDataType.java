package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class LifeVideoPhotoDataType implements CachalotCardDataType {
    public static volatile LifeVideoPhotoDataType LIZ;

    public static LifeVideoPhotoDataType LIZ() {
        if (LIZ == null) {
            synchronized (LifeVideoPhotoDataType.class) {
                if (LIZ == null) {
                    LIZ = new LifeVideoPhotoDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "9884800";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
