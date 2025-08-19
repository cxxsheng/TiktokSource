package com.ss.android.ugc.aweme.ad.service;

import X.C193E;
import com.ss.android.ugc.aweme.commercialize.feed.IFpsMonitorAdInfoService;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes40.dex */
public final class FpsMonitorAdInfoService implements IFpsMonitorAdInfoService {
    public static volatile FpsMonitorAdInfoService LIZ;

    public static FpsMonitorAdInfoService LIZIZ() {
        if (LIZ == null) {
            synchronized (FpsMonitorAdInfoService.class) {
                if (LIZ == null) {
                    LIZ = new FpsMonitorAdInfoService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IFpsMonitorAdInfoService
    public final boolean LIZ(Aweme aweme) {
        return C193E.LIZIZ(aweme);
    }
}
