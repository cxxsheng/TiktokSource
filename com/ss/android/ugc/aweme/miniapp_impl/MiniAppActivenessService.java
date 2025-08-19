package com.ss.android.ugc.aweme.miniapp_impl;

import com.bytedance.bdp.appbase.strategy.BdpAppStrategyService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService;

/* loaded from: classes21.dex */
public final class MiniAppActivenessService implements IMiniAppActivenessService {
    public static volatile MiniAppActivenessService LIZ;

    public static MiniAppActivenessService LIZ() {
        if (LIZ == null) {
            synchronized (MiniAppActivenessService.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppActivenessService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppActivenessService
    public final boolean isHighActivenessUserForColdBoot() {
        if (((BdpAppStrategyService) BdpManager.getInst().getService(BdpAppStrategyService.class)).getActiveUserForColdBoot() == 3) {
            return true;
        }
        return false;
    }
}
