package com.ss.android.ugc.aweme.live;

import Y.ACallableS428S0100000_41;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;

/* loaded from: classes37.dex */
public final class LiveTabRecomCacheService implements ILiveTabRecomCacheService {
    public static volatile LiveTabRecomCacheService LJ;
    public final String LIZ = "LiveTabRecomCacheService_Keva";
    public final String LIZIZ = "LiveTabRecomCacheService_Install";
    public final String LIZJ = "LiveTabRecomCacheService_Nearby";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 194));

    public static LiveTabRecomCacheService LJFF() {
        if (LJ == null) {
            synchronized (LiveTabRecomCacheService.class) {
                if (LJ == null) {
                    LJ = new LiveTabRecomCacheService();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveTabRecomCacheService
    public final long LIZ() {
        Keva kevaLJI = LJI();
        if (kevaLJI == null) {
            return -1L;
        }
        return kevaLJI.getLong(this.LIZJ, -1L);
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveTabRecomCacheService
    public final long LIZLLL() {
        Keva kevaLJI = LJI();
        if (kevaLJI == null) {
            return -1L;
        }
        return kevaLJI.getLong(this.LIZIZ, -1L);
    }

    public final Keva LJI() {
        return (Keva) this.LIZLLL.getValue();
    }

    public static ILiveTabRecomCacheService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILiveTabRecomCacheService.class, false);
        if (serviceFromMap != null) {
            return (ILiveTabRecomCacheService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveTabRecomCacheService
    public final void LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "live_keva_when_open_opt", 31744, false)) {
            Task.callInBackground(new ACallableS428S0100000_41(this, 10));
            return;
        }
        Keva kevaLJI = LJI();
        if (kevaLJI == null) {
            return;
        }
        kevaLJI.storeLong(this.LIZJ, System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.live.ILiveTabRecomCacheService
    public final void LIZJ() {
        Keva kevaLJI;
        if (ABManager.getInstance().getBooleanValue(true, "live_keva_when_open_opt", 31744, false)) {
            Task.callInBackground(new ACallableS428S0100000_41(this, 9));
            return;
        }
        Keva kevaLJI2 = LJI();
        if (kevaLJI2 == null || kevaLJI2.contains(this.LIZIZ) || (kevaLJI = LJI()) == null) {
            return;
        }
        kevaLJI.storeLong(this.LIZIZ, System.currentTimeMillis());
    }
}
