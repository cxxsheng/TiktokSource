package com.ss.android.ugc.aweme.commerce.sdk.mall.service;

import X.C1018350cUw;
import com.ss.android.ugc.aweme.commerce.service.IMallLandingService;

/* loaded from: classes17.dex */
public final class MallLandingServiceImpl implements IMallLandingService {
    public static volatile MallLandingServiceImpl LIZ;

    public static MallLandingServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (MallLandingServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MallLandingServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.IMallLandingService
    public final C1018350cUw LIZ() {
        if (C1018350cUw.a == null) {
            C1018350cUw.a = new C1018350cUw();
        }
        return C1018350cUw.a;
    }
}
