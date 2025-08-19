package com.ss.android.ugc.aweme.miniapp.ad;

import X.C192K;
import X.C19HY;
import X.C19HZ;
import X.InterfaceC21472918tw;
import X.InterfaceC215108190d;
import Y.AObjectS143S0000000_53;
import Y.AObjectS333S0100000_44;
import Y.ARunnableS371S0100000_35;
import Y.ARunnableS380S0100000_44;
import Y.ARunnableS87S0300000_35;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteOpenHandler;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdTrackUrlsHandler;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IImageLoadListener;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.sdk.ICustomToastListener;
import com.ss.android.excitingvideo.track.ITrackerListener;
import com.ss.android.ugc.aweme.miniapp.MiniAppService;
import com.ss.android.ugc.aweme.miniapp.ad.download.MiniAppTTDownloaderDepend;
import com.ss.android.ugc.aweme.miniapp.live.LivePlayerInitHelper;
import com.ss.android.ugc.aweme.miniapp_api.depend.IAdDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IBaseLibDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.IPopToastDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdDependParams;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.trust.BdpDynamicContainerSettingsHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.ad.AbsBdpAdDependService;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class BdpAdDependServiceImpl extends AbsBdpAdDependService {
    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final ITrackerListener createTrackerListener() {
        return null;
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService, com.tt.miniapp.ad.service.BdpAdDependService
    public final VideoPatchAdManager createVideoPatchAdManager(VideoPatchAdManager.Callback callback) {
        return null;
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public final Bundle getAdConfig() {
        return null;
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final void initInMainProcess(INetworkListener iNetworkListener, IDownloadListener iDownloadListener, C19HZ c19hz, ITrackerListener iTrackerListener) {
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final C192K createOpenLiveListener() {
        return RewardedAdLiveServiceImpl.LIZ;
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final C19HY createAdEventListener() {
        return new AdEventImpl();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final IImageLoadListener createImageLoadListener() {
        return new FrescoImageLoadImpl();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final INetworkListener createNetworkListener() {
        return super.createNetworkListener();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final InterfaceC215108190d createOpenVideoDetailListener() {
        return new InterfaceC215108190d() { // from class: com.ss.android.ugc.aweme.miniapp.ad.BdpAdDependServiceImpl.1
            @Override // X.InterfaceC215108190d
            public final void openCreative(Activity activity, BaseAd baseAd, JSONObject jSONObject) {
            }

            @Override // X.InterfaceC215108190d
            public final void preloadForm(Activity activity, BaseAd baseAd) {
            }

            @Override // X.InterfaceC215108190d
            public final void openVideoDetail(Activity activity, VideoAd videoAd) {
                BdpLogger.e("BdpAdDependService", "openVideoDetail:Unsupported Action");
            }
        };
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final InterfaceC21472918tw createOpenWebListener() {
        return new RewardedAdVideoOpenWebImpl();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final C19HZ createResourcePreloadListener() {
        return new RewardedAdResourcePreloadListenerCompat();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final IDownloadListener createDownloadListener() {
        IDownloadListener iDownloadListenerCreateInnerDownloadListenerInBdpProcess = MiniAppTTDownloaderDepend.createInnerDownloadListenerInBdpProcess();
        if (iDownloadListenerCreateInnerDownloadListenerInBdpProcess != null) {
            return iDownloadListenerCreateInnerDownloadListenerInBdpProcess;
        }
        return super.createDownloadListener();
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public final AdSiteOpenHandler createAdSiteOpenHandler() {
        IAdDepend adDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getAdDepend();
        if (adDepend != null) {
            return adDepend.createAdSiteOpenHandler();
        }
        return null;
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public final AdTrackUrlsHandler createAdTrackUrlsHandler() {
        IAdDepend adDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getAdDepend();
        if (adDepend != null) {
            return adDepend.createAdTrackUrlsHandler();
        }
        return null;
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final boolean isSupportAdInMainProcess() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 19))).booleanValue();
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService, com.tt.miniapp.ad.service.BdpAdDependService
    public final void initAdDepend() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (!ProcessUtils.isMiniAppProcess()) {
            super.initAdDepend();
            RewardedAdSdkService.LIZ().ensureInitialized(hostApplication);
            return;
        }
        if (!BdpDynamicContainerSettingsHelper.INSTANCE.getEnable()) {
            LynxIniterKt.LIZ(hostApplication);
            XBridgeServiceInitializer.initialize();
        }
        BdpLynxServiceInitUtils.LIZ.getClass();
        BdpLynxServiceInitUtils.LIZ(hostApplication);
        MiniAppBDASdkRuntimeInitHelper.INSTANCE.ensureInit();
        super.initAdDepend();
        ExcitingVideoAd.setCustomToastListener(new ICustomToastListener() { // from class: com.ss.android.ugc.aweme.miniapp.ad.i
            @Override // com.ss.android.excitingvideo.sdk.ICustomToastListener
            public final void toast(Context context, String str) {
                IPopToastDepend popToastDepend;
                if ((context instanceof Activity) && (popToastDepend = MiniAppService.inst().getPopToastDepend()) != null) {
                    popToastDepend.showToast((Activity) context, str);
                }
            }
        });
        IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
        RewardedAdDependParams.Builder builder = new RewardedAdDependParams.Builder();
        builder.miniAppProcessDepend(new RewardedAdMiniAppProcessDepend());
        iRewardedAdSdkServiceLIZ.init(hostApplication, builder.build(), true);
        LivePlayerInitHelper livePlayerInitHelper = LivePlayerInitHelper.INSTANCE;
        Objects.requireNonNull(livePlayerInitHelper);
        BdpPool.execute(new ARunnableS380S0100000_44(livePlayerInitHelper, 78));
    }

    /* renamed from: com.ss.android.ugc.aweme.miniapp.ad.BdpAdDependServiceImpl$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[AdType.values().length];
            LIZ = iArr;
            try {
                iArr[AdType.APP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_PANGLE_BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_EXCITING_VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_INTERSTITIAL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_OPEN_SCREEN.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_FLOW_AD.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_FLOW_AD_FORCE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                LIZ[AdType.APP_DRAW_AD.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.m.ad.BdpAdDependServiceImpl$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final void processAdDownloadModel(AdDownloadModel adDownloadModel) {
        DeepLink deepLink;
        if (adDownloadModel != null && (deepLink = adDownloadModel.getDeepLink()) != null && !TextUtils.isEmpty(deepLink.getOpenUrl()) && deepLink.getOpenUrl().contains("__back_url__")) {
            deepLink.setOpenUrl(deepLink.getOpenUrl().replace("__back_url__", MiniAppAdOpenUtils.LIZ));
            IBaseLibDepend baseLibDepend = MiniAppService.inst().getBaseLibDepend();
            if (baseLibDepend != null) {
                baseLibDepend.callInBackground(new ARunnableS371S0100000_35(adDownloadModel, 14));
            }
        }
    }

    @Override // com.tt.miniapphost.ad.AbsBdpAdDependService
    public final boolean isHostSupportAd(BdpAppContext bdpAppContext, AdType adType) {
        switch (AnonymousClass2.LIZ[adType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            case 6:
            case 7:
            case 8:
                return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS143S0000000_53(4))).booleanValue();
            default:
                return false;
        }
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public final void adSourceStayPage(Long l, Long l2, JSONObject jSONObject, Long l3) {
        JSONObject jSONObject2 = new JSONObject();
        JsonUtils.safePutObj(jSONObject2, "log_extra", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        JsonUtils.safePutObj(jSONObject3, "duration", l3);
        JsonUtils.safePutObj(jSONObject2, "ad_extra_data", jSONObject3);
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS87S0300000_35(l, l2, jSONObject2, 2));
    }
}
