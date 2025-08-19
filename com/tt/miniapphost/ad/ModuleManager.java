package com.tt.miniapphost.ad;

import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapphost.ad.banner.AdViewServiceImpl;
import com.tt.miniapphost.ad.ctrl.banner.IAdViewService;
import com.tt.miniapphost.ad.ctrl.interstitial.IInterstitialService;
import com.tt.miniapphost.ad.ctrl.patch.IVideoPatchService;
import com.tt.miniapphost.ad.ctrl.site.IAdSiteDxAppService;
import com.tt.miniapphost.ad.ctrl.video.IVideoService;
import com.tt.miniapphost.ad.interstitial.InterstitialServiceThrottle;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import com.tt.miniapphost.ad.site.AdSiteDxppServiceImpl;
import com.tt.miniapphost.ad.video.VideoAdServiceThrottle;

/* loaded from: classes43.dex */
public class ModuleManager {
    public static IVideoPatchService newVideoPatchService(VideoPatchAdManager.Callback callback) {
        return null;
    }

    public static IAdSiteDxAppService newAdSiteDxAppService() {
        return new AdSiteDxppServiceImpl();
    }

    public static IAdViewService newAdViewService(AdViewManager.Callback callback) {
        return new AdViewServiceImpl(callback);
    }

    public static IInterstitialService newInterstitialService(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        return InterstitialServiceThrottle.newInterstitialAdService(miniAppAdManagerImpl, callback);
    }

    public static IVideoService newVideoService(MiniAppAdManagerImpl miniAppAdManagerImpl, MiniAppAdManager.Callback callback) {
        return VideoAdServiceThrottle.newVideoAdService(miniAppAdManagerImpl, callback);
    }
}
