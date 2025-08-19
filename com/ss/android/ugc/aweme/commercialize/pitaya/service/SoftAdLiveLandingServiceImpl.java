package com.ss.android.ugc.aweme.commercialize.pitaya.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.pitaya.ISoftAdLiveLandingService;

/* loaded from: classes12.dex */
public final class SoftAdLiveLandingServiceImpl implements ISoftAdLiveLandingService {
    public static volatile SoftAdLiveLandingServiceImpl LIZIZ;
    public boolean LIZ;

    public static SoftAdLiveLandingServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (SoftAdLiveLandingServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SoftAdLiveLandingServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.ISoftAdLiveLandingService
    public final boolean LIZ() {
        return this.LIZ;
    }

    public static ISoftAdLiveLandingService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISoftAdLiveLandingService.class, false);
        if (serviceFromMap != null) {
            return (ISoftAdLiveLandingService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.pitaya.ISoftAdLiveLandingService
    public final void LIZIZ(boolean z) {
        this.LIZ = z;
    }
}
