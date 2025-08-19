package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab;

import com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension;

/* loaded from: classes12.dex */
public final class BottomMallHomeTabConfigExtension implements IHomeTabConfigExtension {
    public static volatile BottomMallHomeTabConfigExtension LIZ;

    public static BottomMallHomeTabConfigExtension LIZIZ() {
        if (LIZ == null) {
            synchronized (BottomMallHomeTabConfigExtension.class) {
                if (LIZ == null) {
                    LIZ = new BottomMallHomeTabConfigExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IHomeTabConfigExtension
    public final Class<BottomMallHomeTab> LIZ() {
        return BottomMallHomeTab.class;
    }
}
