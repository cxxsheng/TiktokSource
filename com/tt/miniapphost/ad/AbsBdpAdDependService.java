package com.tt.miniapphost.ad;

import X.C0JH0;
import X.C192K;
import X.C19E0;
import X.C19HY;
import X.C19HZ;
import X.InterfaceC21472918tw;
import X.InterfaceC215108190d;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.ad.AdSiteDxppManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IImageLoadFactory;
import com.ss.android.excitingvideo.IImageLoadListener;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.track.ITrackerListener;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.ad.manager.DrawAdManager;
import com.tt.miniapp.ad.manager.MiniAppAdManager;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.ad.ctrl.draw.DrawAdManagerImpl;
import com.tt.miniapphost.ad.ctrl.site.AdSiteDxAppCtrl;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcEventListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcOpenWebListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcPreloadListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcSiteOpenHandler;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackUrlsHandler;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcTrackerListener;
import com.tt.miniapphost.ad.ipc.wrapper.AdIpcVideoListener;
import com.tt.miniapphost.ad.manager.impl.AdViewManagerImpl;
import com.tt.miniapphost.ad.manager.impl.MiniAppAdManagerImpl;
import com.tt.miniapphost.ad.manager.impl.VideoPatchAdManagerImpl;
import com.tt.miniapphost.ad.support.AdDownloadListener;
import com.tt.miniapphost.ad.support.AdDownloadModelProcessor;
import com.tt.miniapphost.ad.support.AdNetworkListener;
import com.tt.miniapphost.ad.support.MockAdContext;
import com.tt.miniapphost.ad.util.AdMonitorHelper;
import com.tt.miniapphost.ad.util.TTAdUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public abstract class AbsBdpAdDependService implements BdpAdDependService {
    public Map<AdType, Boolean> enableAdType;
    public boolean isInited;
    public Boolean isSupportAdInMainProcess = Boolean.FALSE;
    public boolean isSupportAdViewManager;
    public boolean isSupportDrawManager;
    public boolean isSupportMiniAppAdManager;
    public boolean isSupportVideoPatchAdManager;

    public abstract C19HY createAdEventListener();

    public abstract IImageLoadListener createImageLoadListener();

    public abstract C192K createOpenLiveListener();

    public abstract InterfaceC215108190d createOpenVideoDetailListener();

    public abstract InterfaceC21472918tw createOpenWebListener();

    public abstract C19HZ createResourcePreloadListener();

    public abstract ITrackerListener createTrackerListener();

    public abstract boolean isHostSupportAd(BdpAppContext bdpAppContext, AdType adType);

    public boolean isSupportAdInMainProcess() {
        return false;
    }

    public void processAdDownloadModel(AdDownloadModel adDownloadModel) {
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public AdSiteDxppManager createAdSiteDxppManager() {
        return new AdSiteDxAppCtrl();
    }

    public IDownloadListener createDownloadListener() {
        return new AdDownloadListener();
    }

    public INetworkListener createNetworkListener() {
        return new AdNetworkListener();
    }

    private void initEnableAdType() {
        JSONObject settings;
        int i;
        boolean z;
        if (this.enableAdType == null) {
            synchronized (this) {
                if (this.enableAdType == null && (settings = MiniAppSettingsHelper.getSettings((Enum<?>[]) new Enum[]{Settings.BDP_AD_ENABLE_CONFIG_NEW})) != null) {
                    this.enableAdType = new HashMap();
                    if (!ProcessUtils.isBdpProcess()) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    for (AdType adType : AdType.values()) {
                        if ((settings.optInt(adType.getStrType(), 0) & i) != i) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (i == 2 && z) {
                            this.isSupportAdInMainProcess = Boolean.TRUE;
                        }
                        this.enableAdType.put(adType, Boolean.valueOf(z));
                    }
                }
            }
        }
    }

    /* renamed from: com.tt.miniapphost.ad.AbsBdpAdDependService$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$com$tt$miniapp$ad$model$AdType;

        static {
            int[] iArr = new int[AdType.values().length];
            $SwitchMap$com$tt$miniapp$ad$model$AdType = iArr;
            try {
                iArr[AdType.APP_BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_FEED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_PANGLE_BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_VIDEO_PATCH_AD_PRE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_VIDEO_PATCH_AD_POST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_EXCITING_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_INTERSTITIAL.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_DRAW_AD.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_OPEN_SCREEN.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_FLOW_AD.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
                CatcherTrace.reportThrowable(e10, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$tt$miniapp$ad$model$AdType[AdType.APP_FLOW_AD_FORCE.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
                CatcherTrace.reportThrowable(e11, "c.tt.min1.ad.AbsBdpAdDependService$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public void initAdDepend() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.isInited) {
            return;
        }
        boolean z4 = true;
        this.isInited = true;
        initEnableAdType();
        INetworkListener iNetworkListenerCreateNetworkListener = createNetworkListener();
        createImageLoadListener();
        IDownloadListener iDownloadListenerCreateDownloadListener = createDownloadListener();
        InterfaceC21472918tw interfaceC21472918twCreateOpenWebListener = createOpenWebListener();
        C19HY c19hyCreateAdEventListener = createAdEventListener();
        InterfaceC215108190d interfaceC215108190dCreateOpenVideoDetailListener = createOpenVideoDetailListener();
        C19HZ c19hzCreateResourcePreloadListener = createResourcePreloadListener();
        ITrackerListener iTrackerListenerCreateTrackerListener = createTrackerListener();
        C192K c192kCreateOpenLiveListener = createOpenLiveListener();
        MockAdContext mockAdContext = new MockAdContext();
        MiniAppAdManager miniAppAdManagerCreateMiniAppAdManager = createMiniAppAdManager(mockAdContext);
        AdViewManager adViewManagerCreateAdViewManager = createAdViewManager(mockAdContext);
        DrawAdManager drawAdManagerCreateDrawAdManager = createDrawAdManager(mockAdContext, 0);
        VideoPatchAdManager videoPatchAdManagerCreateVideoPatchAdManager = createVideoPatchAdManager(mockAdContext);
        C0JH0.LIZ.LIZ = c192kCreateOpenLiveListener;
        if (ProcessUtils.isBdpProcess()) {
            initInBdpProcess(iNetworkListenerCreateNetworkListener, iDownloadListenerCreateDownloadListener, c19hzCreateResourcePreloadListener, iTrackerListenerCreateTrackerListener);
            ExcitingVideoAd.setOpenLiveListener(C19E0.LIZIZ);
        } else {
            if (this.isSupportAdInMainProcess.booleanValue() || isSupportAdInMainProcess()) {
                initInMainProcess(iNetworkListenerCreateNetworkListener, iDownloadListenerCreateDownloadListener, c19hzCreateResourcePreloadListener, iTrackerListenerCreateTrackerListener);
            }
            AdIpcEventListener.mainProxy().setTarget(c19hyCreateAdEventListener);
            AdIpcPreloadListener.mainProxy().setTarget(c19hzCreateResourcePreloadListener);
            AdIpcTrackerListener.mainProxy().setTarget(iTrackerListenerCreateTrackerListener);
            AdIpcOpenWebListener.mainProxy().setTarget(interfaceC21472918twCreateOpenWebListener);
            AdIpcVideoListener.mainProxy().setTarget(interfaceC215108190dCreateOpenVideoDetailListener);
            AdIpcTrackUrlsHandler.mainProxy().setTarget(createAdTrackUrlsHandler());
            AdIpcSiteOpenHandler.mainProxy().setTarget(createAdSiteOpenHandler());
            TTAdUtils.setAdDownloadModelProcessor(new AdDownloadModelProcessor() { // from class: com.tt.miniapphost.ad.AbsBdpAdDependService.1
                @Override // com.tt.miniapphost.ad.support.AdDownloadModelProcessor
                public void hostProcessAdDownloadModel(AdDownloadModel adDownloadModel) {
                    AbsBdpAdDependService.this.processAdDownloadModel(adDownloadModel);
                }
            });
        }
        if (miniAppAdManagerCreateMiniAppAdManager != null) {
            z = true;
        } else {
            z = false;
        }
        this.isSupportMiniAppAdManager = z;
        if (adViewManagerCreateAdViewManager != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isSupportAdViewManager = z2;
        if (drawAdManagerCreateDrawAdManager != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isSupportDrawManager = z3;
        if (videoPatchAdManagerCreateVideoPatchAdManager == null) {
            z4 = false;
        }
        this.isSupportVideoPatchAdManager = z4;
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public AdViewManager createAdViewManager(AdViewManager.Callback callback) {
        return new AdViewManagerImpl(callback);
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public MiniAppAdManager createMiniAppAdManager(MiniAppAdManager.Callback callback) {
        return new MiniAppAdManagerImpl(callback);
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public VideoPatchAdManager createVideoPatchAdManager(VideoPatchAdManager.Callback callback) {
        if (TTAdUtils.flavorIsDouyin()) {
            return null;
        }
        return new VideoPatchAdManagerImpl(callback);
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public DrawAdManager createDrawAdManager(DrawAdManager.Callback callback, int i) {
        return new DrawAdManagerImpl(callback, i);
    }

    private boolean isSupportAdInner(BdpAppContext bdpAppContext, AdType adType) {
        if (!isHostSupportAd(bdpAppContext, adType)) {
            return false;
        }
        switch (AnonymousClass4.$SwitchMap$com$tt$miniapp$ad$model$AdType[adType.ordinal()]) {
        }
        return false;
    }

    @Override // com.tt.miniapp.ad.service.BdpAdDependService
    public final boolean isSupportAd(BdpAppContext bdpAppContext, AdType adType) {
        Map<AdType, Boolean> map = this.enableAdType;
        if (map != null && map.containsKey(adType) && !this.enableAdType.get(adType).booleanValue()) {
            AdMonitorHelper.monitorUnsupportedAd(bdpAppContext, adType);
            return false;
        }
        if (!isSupportAdInner(bdpAppContext, adType)) {
            AdMonitorHelper.monitorUnsupportedAd(bdpAppContext, adType);
            return false;
        }
        return true;
    }

    public void initInMainProcess(INetworkListener iNetworkListener, IDownloadListener iDownloadListener, C19HZ c19hz, ITrackerListener iTrackerListener) {
        initInBdpProcess(iNetworkListener, iDownloadListener, c19hz, iTrackerListener);
    }

    public void initInBdpProcess(INetworkListener iNetworkListener, IDownloadListener iDownloadListener, C19HZ c19hz, ITrackerListener iTrackerListener) {
        ExcitingVideoAd.init(iNetworkListener, new IImageLoadFactory() { // from class: com.tt.miniapphost.ad.AbsBdpAdDependService.2
            @Override // com.ss.android.excitingvideo.IImageLoadFactory
            public IImageLoadListener createImageLoad() {
                return AbsBdpAdDependService.this.createImageLoadListener();
            }
        }, iDownloadListener, AdIpcOpenWebListener.newChildProxy(), AdIpcEventListener.newChildProxy());
        AdIpcVideoListener.newChildProxy();
        new Object() { // from class: com.tt.miniapphost.ad.AbsBdpAdDependService.3
            public void onMonitor(int i, JSONObject jSONObject) {
                BdpAppMonitor.statusRate(null, "ad_feed_status", i, jSONObject);
            }
        };
        Bundle adConfig = getAdConfig();
        if (adConfig != null) {
            if (adConfig.containsKey("key.banner.ad.pool.cache.count")) {
                adConfig.getInt("key.banner.ad.pool.cache.count");
            }
            if (adConfig.containsKey("key.banner.ad.pool.cache.timeout")) {
                adConfig.getLong("key.banner.ad.pool.cache.timeout");
            }
        }
        if (c19hz != null) {
            ExcitingVideoAd.setResourcePreloadListener(AdIpcPreloadListener.newChildProxy());
        }
        if (iTrackerListener != null) {
            ExcitingVideoAd.setTrackerListener(AdIpcTrackerListener.newChildProxy());
        }
    }
}
