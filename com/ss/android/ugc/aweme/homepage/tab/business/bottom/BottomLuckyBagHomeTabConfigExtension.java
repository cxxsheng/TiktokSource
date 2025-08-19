package com.ss.android.ugc.aweme.homepage.tab.business.bottom;

import X.C841903Ao;
import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class BottomLuckyBagHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile BottomLuckyBagHomeTabConfigExtension LIZ;

    public static BottomLuckyBagHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (BottomLuckyBagHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new BottomLuckyBagHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<C841903Ao> LIZ() {
        return C841903Ao.class;
    }
}
