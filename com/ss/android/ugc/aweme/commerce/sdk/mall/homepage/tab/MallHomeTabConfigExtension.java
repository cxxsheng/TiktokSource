package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class MallHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile MallHomeTabConfigExtension LIZ;

    public static MallHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (MallHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new MallHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<MallHomeTab> LIZ() {
        return MallHomeTab.class;
    }
}
