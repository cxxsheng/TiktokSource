package com.ss.android.ugc.aweme.main.landing;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.main.landing.push.IPushLandingService;
import com.ss.android.ugc.aweme.main.landing.push.PushLandingServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LandingServiceImpl implements ILandingService {
    public static volatile LandingServiceImpl LIZIZ;
    public LandingType LIZ = LandingType.BOOT;

    public static LandingServiceImpl LJ() {
        if (LIZIZ == null) {
            synchronized (LandingServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LandingServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.ILandingService
    public final LandingType LIZIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.ILandingService
    public final IBootLandingService LIZ() {
        IBootLandingService iBootLandingServiceLJIIIZ = BootLandingServiceImpl.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(iBootLandingServiceLJIIIZ, "getService(...)");
        return iBootLandingServiceLJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.ILandingService
    public final IPushLandingService LIZJ() {
        IPushLandingService iPushLandingServiceLIZLLL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPushLandingService.class, false);
        if (serviceFromMap != null) {
            iPushLandingServiceLIZLLL = (IPushLandingService) serviceFromMap;
        } else {
            iPushLandingServiceLIZLLL = PushLandingServiceImpl.LIZLLL();
        }
        Intrinsics.checkNotNullExpressionValue(iPushLandingServiceLIZLLL, "getService(...)");
        return iPushLandingServiceLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.main.landing.ILandingService
    public final void LIZLLL(LandingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
    }
}
