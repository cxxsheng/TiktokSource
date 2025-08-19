package com.tt.miniapp.webbridge.sync.ad;

import X.C0JQ4;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.BdpAdDependService;

/* loaded from: classes4.dex */
public abstract class BaseAdContainerHandler extends C0JQ4 {
    public boolean isSupportDrawAd() {
        return ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), AdType.APP_DRAW_AD);
    }

    public boolean isSupportBannerAd() {
        BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
        if (!bdpAdDependService.isSupportAd(getAppContext(), AdType.APP_BANNER) && !bdpAdDependService.isSupportAd(getAppContext(), AdType.APP_FEED) && !bdpAdDependService.isSupportAd(getAppContext(), AdType.APP_PANGLE_BANNER)) {
            return false;
        }
        return true;
    }

    public boolean isSupportFlowAd() {
        BdpAdDependService bdpAdDependService = (BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class);
        if (!bdpAdDependService.isSupportAd(getAppContext(), AdType.APP_FLOW_AD) && !bdpAdDependService.isSupportAd(getAppContext(), AdType.APP_FLOW_AD_FORCE)) {
            return false;
        }
        return true;
    }
}
