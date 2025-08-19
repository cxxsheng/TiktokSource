package com.ss.android.ugc.aweme.service;

import X.C934503eG;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;

/* loaded from: classes12.dex */
public final class LiveActiveInfoService implements ILiveActiveInfoService {
    public static volatile LiveActiveInfoService LIZIZ;

    public static LiveActiveInfoService LJFF() {
        if (LIZIZ == null) {
            synchronized (LiveActiveInfoService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new LiveActiveInfoService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final boolean LIZIZ() {
        if (C934503eG.LIZ == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final boolean LIZJ() {
        if (1 == C934503eG.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final boolean LIZ() {
        if (3 == C934503eG.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final boolean LIZLLL() {
        if (4 == C934503eG.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final boolean LJ() {
        if (2 == C934503eG.LIZ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.service.ILiveActiveInfoService
    public final void update() {
        int i = C934503eG.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_active_info_repo", 1).storeInt("int_value", ABManager.getInstance().getIntValue(true, "live_active_info_get_ab", 31744, 4));
    }
}
