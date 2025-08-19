package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class SearchGuideSearchDataType implements CachalotCardDataType {
    public static volatile SearchGuideSearchDataType LIZ;

    public static SearchGuideSearchDataType LIZ() {
        if (LIZ == null) {
            synchronized (SearchGuideSearchDataType.class) {
                if (LIZ == null) {
                    LIZ = new SearchGuideSearchDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "2005";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return GuideSearchData.class;
    }
}
