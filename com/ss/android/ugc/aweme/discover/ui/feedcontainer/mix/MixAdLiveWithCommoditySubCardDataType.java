package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class MixAdLiveWithCommoditySubCardDataType implements CachalotCardDataType {
    public static volatile MixAdLiveWithCommoditySubCardDataType LIZ;

    public static MixAdLiveWithCommoditySubCardDataType LIZ() {
        if (LIZ == null) {
            synchronized (MixAdLiveWithCommoditySubCardDataType.class) {
                if (LIZ == null) {
                    LIZ = new MixAdLiveWithCommoditySubCardDataType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "8264576";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
