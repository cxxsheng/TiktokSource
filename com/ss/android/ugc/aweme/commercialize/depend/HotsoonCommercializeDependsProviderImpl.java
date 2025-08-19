package com.ss.android.ugc.aweme.commercialize.depend;

import com.ss.android.ugc.aweme.hotsoon.ad.api.depend.HotsoonCommercializeDependsProvider;

/* loaded from: classes12.dex */
public final class HotsoonCommercializeDependsProviderImpl implements HotsoonCommercializeDependsProvider {
    public static volatile HotsoonCommercializeDependsProviderImpl LIZ;

    public static HotsoonCommercializeDependsProviderImpl LIZ() {
        if (LIZ == null) {
            synchronized (HotsoonCommercializeDependsProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new HotsoonCommercializeDependsProviderImpl();
                }
            }
        }
        return LIZ;
    }
}
