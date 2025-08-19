package com.ss.android.ugc.aweme.homepage_lite;

import com.bytedance.nita.api.AbsGlobalNitaView;

/* loaded from: classes19.dex */
public final class HomePageOptServiceDummy implements IHomePageOptService {
    public static volatile HomePageOptServiceDummy LIZ;

    public static HomePageOptServiceDummy LIZ() {
        if (LIZ == null) {
            synchronized (HomePageOptServiceDummy.class) {
                if (LIZ == null) {
                    LIZ = new HomePageOptServiceDummy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public final AbsGlobalNitaView getIconFrameNitaView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public final String getIconFrameNitaViewTag() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public final boolean isOpenOptLuckyBag() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage_lite.IHomePageOptService
    public final boolean isOpenOptPendant() {
        return false;
    }
}
