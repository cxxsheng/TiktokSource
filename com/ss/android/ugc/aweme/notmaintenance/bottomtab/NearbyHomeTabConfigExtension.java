package com.ss.android.ugc.aweme.notmaintenance.bottomtab;

import X.C1003040c6F;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class NearbyHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile NearbyHomeTabConfigExtension LIZ;

    public static NearbyHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (NearbyHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new NearbyHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C1003040c6F> LIZ() {
        return C1003040c6F.class;
    }
}
