package com.ss.android.ugc.aweme.discover.hotspot_ai;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.ugc.android.cachalot.common.CachalotCardDataType;

/* loaded from: classes12.dex */
public final class HotSpotDynamicTabCardDateType implements CachalotCardDataType {
    public static volatile HotSpotDynamicTabCardDateType LIZ;

    public static HotSpotDynamicTabCardDateType LIZ() {
        if (LIZ == null) {
            synchronized (HotSpotDynamicTabCardDateType.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotDynamicTabCardDateType();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final String getType() {
        return "888903";
    }

    @Override // com.ss.ugc.android.cachalot.common.CachalotCardDataType
    public final Class<?> getDataType() {
        return SearchMixFeed.class;
    }
}
