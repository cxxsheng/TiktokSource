package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1B2J;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class HotSpotChannelHomeTabProvider implements IHomeTabConfigExtension {
    public static volatile HotSpotChannelHomeTabProvider LIZ;

    public static HotSpotChannelHomeTabProvider LIZIZ() {
        if (LIZ == null) {
            synchronized (HotSpotChannelHomeTabProvider.class) {
                if (LIZ == null) {
                    LIZ = new HotSpotChannelHomeTabProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1B2J> LIZ() {
        return C1B2J.class;
    }
}
