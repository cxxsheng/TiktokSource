package com.ss.android.ugc.aweme.xtab.singlefeed;

import X.C933960aIp;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class LiveHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile LiveHomeTabConfigExtension LIZ;

    public static LiveHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (LiveHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new LiveHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C933960aIp> LIZ() {
        return C933960aIp.class;
    }
}
