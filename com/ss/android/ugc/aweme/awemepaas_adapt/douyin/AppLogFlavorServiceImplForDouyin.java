package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLogFlavorService;

/* loaded from: classes.dex */
public final class AppLogFlavorServiceImplForDouyin implements IAppLogFlavorService {
    public static volatile AppLogFlavorServiceImplForDouyin LIZ;

    public static AppLogFlavorServiceImplForDouyin LIZ() {
        if (LIZ == null) {
            synchronized (AppLogFlavorServiceImplForDouyin.class) {
                if (LIZ == null) {
                    LIZ = new AppLogFlavorServiceImplForDouyin();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IAppLogFlavorService
    public final boolean localTestReportAppLogFunCaller() {
        return true;
    }
}
