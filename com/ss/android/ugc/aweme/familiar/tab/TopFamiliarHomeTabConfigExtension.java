package com.ss.android.ugc.aweme.familiar.tab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class TopFamiliarHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile TopFamiliarHomeTabConfigExtension LIZ;

    public static TopFamiliarHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (TopFamiliarHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new TopFamiliarHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<TopFamiliarHomeTab> LIZ() {
        return TopFamiliarHomeTab.class;
    }
}
