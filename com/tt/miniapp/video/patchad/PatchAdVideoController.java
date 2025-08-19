package com.tt.miniapp.video.patchad;

import android.app.Application;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.VideoPatchAdManager;
import com.tt.miniapp.ad.model.AdModel;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.ad.model.AdType;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.ad.service.BdpAdDependService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.core.PluginVideoController;
import com.tt.miniapp.video.plugin.base.IVideoPluginCommand;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.plugin.feature.patchad.PatchAdCommand;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes43.dex */
public abstract class PatchAdVideoController extends PluginVideoController {
    public static final Set<WeakReference<PatchAdVideoController>> mControllers = Collections.synchronizedSet(new HashSet());
    public String TAG;
    public boolean called2Hidden;
    public Boolean calledVideoAdStarted;
    public boolean hasCalledPostRollAdError;
    public boolean hasCalledPreRollAdError;
    public boolean hasPreloadedPostRollAd;
    public boolean isLoadingPreRollAdTimeout;
    public boolean isPatchAdLoading;
    public boolean isPatchAdPlaying;
    public boolean isPostRollAdLoaded;
    public boolean isPostRollAdPlayed;
    public boolean isPreRollAdLoaded;
    public boolean isPreRollAdPlayed;
    public boolean isPreloadingPostRollAd;
    public final AudioManager.OnAudioFocusChangeListener mAudioFocusListener;
    public AudioManager mAudioManager;
    public final PatchAdVideoCallback mCallback;
    public final Handler mHandler;
    public final Runnable mLoadingPreRollAdTimeoutTask;
    public int mPreloadedPostRollAdCount;
    public final int mVideoPlayerId;

    public void stopLoadingPreRollAdTimeoutTask() {
        QmiHandler.removeCallbacks2(this.mHandler, this.mLoadingPreRollAdTimeoutTask);
    }

    private void abandonAudioFocus() {
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener;
        AudioManager audioManager = this.mAudioManager;
        if (audioManager != null && (onAudioFocusChangeListener = this.mAudioFocusListener) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(audioManager, onAudioFocusChangeListener);
            this.mAudioManager = null;
        }
    }

    private boolean isSupportPatchAd() {
        if (!isSupportPreRollAd() && !isSupportPostRollAd()) {
            return false;
        }
        return true;
    }

    public boolean hasPatchAd() {
        if (!hasPreRollAd() && !hasPostRollAd()) {
            return false;
        }
        return true;
    }

    public boolean hasPostRollAd() {
        return !TextUtils.isEmpty(this.mCallback.getPostRollAdUnitId());
    }

    public boolean hasPreRollAd() {
        return !TextUtils.isEmpty(this.mCallback.getPreRollAdUnitId());
    }

    public boolean isPatchAdLoadingOrPlaying() {
        if (!this.isPatchAdLoading && !this.isPatchAdPlaying) {
            return false;
        }
        return true;
    }

    private void startLoadingPreRollAdTimeoutTask() {
        QmiHandler.removeCallbacks2(this.mHandler, this.mLoadingPreRollAdTimeoutTask);
        this.isLoadingPreRollAdTimeout = false;
        this.mHandler.postDelayed(this.mLoadingPreRollAdTimeoutTask, 5000L);
    }

    public void destroyPatchAd() {
        abandonAudioFocus();
        stopLoadingPreRollAdTimeoutTask();
        this.isPatchAdPlaying = false;
        if (isSupportPatchAd() && hasPatchAd()) {
            notifyPatchAdEvent(306);
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void onEnterScreen() {
        if (this.mInScreen) {
            return;
        }
        super.onEnterScreen();
        if (isSupportPatchAd() && hasPatchAd()) {
            notifyPatchAdEvent(307);
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void onLeaveScreen() {
        if (!this.mInScreen) {
            return;
        }
        super.onLeaveScreen();
        if (isSupportPatchAd() && hasPatchAd()) {
            notifyPatchAdEvent(308);
        }
    }

    public void pausePatchAd() {
        if (isSupportPatchAd() && hasPatchAd()) {
            notifyPatchAdEvent(305);
        }
    }

    public void resetPatchAdStatus() {
        destroyPatchAd();
        this.isPreRollAdPlayed = false;
        this.isPreRollAdLoaded = false;
        this.hasCalledPreRollAdError = false;
        this.isPostRollAdPlayed = false;
        this.isPostRollAdLoaded = false;
        this.hasCalledPostRollAdError = false;
        this.isPreloadingPostRollAd = false;
        this.hasPreloadedPostRollAd = false;
        this.mPreloadedPostRollAdCount = 0;
        this.isPatchAdLoading = false;
        this.isPatchAdPlaying = false;
        this.isLoadingPreRollAdTimeout = false;
    }

    public void resumePatchAd() {
        if (isSupportPatchAd() && hasPatchAd()) {
            notifyPatchAdEvent(304);
        }
    }

    private boolean isAllowedPreRollAdInLive() {
        List<AdModel> adList;
        String preRollAdUnitId = this.mCallback.getPreRollAdUnitId();
        if (!TextUtils.isEmpty(preRollAdUnitId) && (adList = getAdContextService().getAdList()) != null) {
            for (AdModel adModel : adList) {
                if (adModel != null && preRollAdUnitId.equals(adModel.adid)) {
                    return adModel.isAllowedInLive;
                }
            }
        }
        return false;
    }

    private boolean isSupportPostRollAd() {
        if (this.mCallback.getPatchAdManager() != null && ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), AdType.APP_VIDEO_PATCH_AD_POST)) {
            return true;
        }
        return false;
    }

    private boolean isSupportPreRollAd() {
        if (this.mCallback.getPatchAdManager() != null && ((BdpAdDependService) BdpManager.getInst().getService(BdpAdDependService.class)).isSupportAd(getAppContext(), AdType.APP_VIDEO_PATCH_AD_PRE)) {
            return true;
        }
        return false;
    }

    public void playPostRollAd() {
        if (!isSupportPostRollAd() || !hasPostRollAd() || this.isPostRollAdPlayed) {
            return;
        }
        this.isPostRollAdPlayed = true;
        this.isPatchAdPlaying = true;
        requestAudioFocus();
        onStuffOverVideoVisibilityChange(false, false);
        notifyPatchAdEvent(302);
    }

    public void playPreRollAd() {
        if (!isSupportPreRollAd() || !hasPreRollAd() || this.isPreRollAdPlayed) {
            return;
        }
        this.isPreRollAdPlayed = true;
        this.isPatchAdPlaying = true;
        requestAudioFocus();
        onStuffOverVideoVisibilityChange(true, false);
        notifyPatchAdEvent(300);
    }

    private void requestAudioFocus() {
        Application hostApplication = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        if (hostApplication == null) {
            return;
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) hostApplication.getSystemService("audio");
        }
        ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).pauseFeedPlayerAndCancelPlayTiming();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.mAudioManager, this.mAudioFocusListener, 3, 2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.vi.pat7.pat8", "reaufoc", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void notifyPatchAdEvent(int i) {
        notifyPatchAdEvent(i, null);
    }

    private void onVideoStarted(int i) {
        if (i == this.mVideoPlayerId) {
            return;
        }
        destroyPatchAd();
    }

    private void startVideoIfNecessary(boolean z) {
        if (z) {
            startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_AD_PRE);
        } else {
            if (!isVideoLooping()) {
                return;
            }
            startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_AD_POST);
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public void applyTagPrefix(String str) {
        super.applyTagPrefix(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("PatchAdVideoController");
        this.TAG = StringBuilderCache.release(sb);
    }

    public void dispatchVideoAdLoaded(boolean z) {
        hideLoading();
        if (z) {
            if (!this.isPreRollAdLoaded) {
                this.isPreRollAdLoaded = true;
                onVideoAdLoaded(true);
                return;
            }
            return;
        }
        if (this.isPostRollAdLoaded) {
            return;
        }
        this.isPostRollAdLoaded = true;
        onVideoAdLoaded(false);
    }

    public void onVideoAdLoaded(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onVideoAdLoad", "isPreRollAd", Boolean.valueOf(z));
        }
    }

    public void onVideoAdStart(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onVideoAdStart", "isPreRollAd", Boolean.valueOf(z));
        }
    }

    public static void addController(PatchAdVideoController patchAdVideoController) {
        Iterator<WeakReference<PatchAdVideoController>> it = mControllers.iterator();
        while (it.hasNext()) {
            WeakReference<PatchAdVideoController> next = it.next();
            if (next == null || next.get() == null) {
                it.remove();
            }
        }
        mControllers.add(new WeakReference<>(patchAdVideoController));
    }

    public static void onVideoViewStarted(int i) {
        PatchAdVideoController patchAdVideoController;
        Iterator<WeakReference<PatchAdVideoController>> it = mControllers.iterator();
        while (it.hasNext()) {
            WeakReference<PatchAdVideoController> next = it.next();
            if (next != null && (patchAdVideoController = next.get()) != null) {
                patchAdVideoController.onVideoStarted(i);
            } else {
                it.remove();
            }
        }
    }

    public void onVideoAdClose(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onVideoAdClose", "isPreRollAd", Boolean.valueOf(z));
        }
        onStuffOverVideoVisibilityChange(z, true);
    }

    public void onVideoAdEnded(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onVideoAdEnded", "isPreRollAd", Boolean.valueOf(z));
        }
        onStuffOverVideoVisibilityChange(z, true);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.base.ITTVideoController
    public void startVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        if (hasPreRollAd() && isSupportPreRollAd()) {
            if (getAdContextService().checkAdUnitId(this.mCallback.getPreRollAdUnitId(), AdType.APP_VIDEO_PATCH_AD_PRE).isValid && !this.isPreRollAdPlayed) {
                playPreRollAd();
                onVideoViewStarted(this.mVideoPlayerId);
                return;
            } else {
                super.startVideo(action);
                onVideoViewStarted(this.mVideoPlayerId);
                return;
            }
        }
        super.startVideo(action);
        onVideoViewStarted(this.mVideoPlayerId);
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.plugin.base.BaseVideoPluginHost, com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void execCommand(IVideoPluginCommand iVideoPluginCommand) {
        if (iVideoPluginCommand instanceof PatchAdCommand) {
            PatchAdCommand patchAdCommand = (PatchAdCommand) iVideoPluginCommand;
            switch (patchAdCommand.command) {
                case 3000:
                    dispatchVideoAdLoaded(patchAdCommand.isPreRollAd);
                    break;
                case 3001:
                    onVideoAdStart(patchAdCommand.isPreRollAd);
                    break;
                case 3002:
                    this.isPatchAdPlaying = false;
                    startVideoIfNecessary(patchAdCommand.isPreRollAd);
                    onVideoAdEnded(patchAdCommand.isPreRollAd);
                    destroyPatchAd();
                    break;
                case 3003:
                    this.isPatchAdPlaying = false;
                    startVideoIfNecessary(patchAdCommand.isPreRollAd);
                    onVideoAdClose(patchAdCommand.isPreRollAd);
                    destroyPatchAd();
                    break;
                case 3004:
                    this.isPatchAdPlaying = false;
                    startVideoIfNecessary(patchAdCommand.isPreRollAd);
                    onVideoAdError(patchAdCommand.isPreRollAd, patchAdCommand.code, patchAdCommand.message);
                    destroyPatchAd();
                    break;
                case 3005:
                    onVideoAdFullscreenChange(patchAdCommand.isPreRollAd, patchAdCommand.isFullScreen);
                    return;
            }
        }
        super.execCommand(iVideoPluginCommand);
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        super.onCompletion(tTVideoEngine);
        if (hasPostRollAd() && !this.isPostRollAdPlayed) {
            if (!isSupportPostRollAd()) {
                if (!this.hasCalledPostRollAdError) {
                    this.hasCalledPostRollAdError = true;
                    onVideoAdError(false, 1003, "feature is not supported in app");
                    return;
                }
                return;
            }
            AdResultModel adResultModelCheckAdUnitId = getAdContextService().checkAdUnitId(this.mCallback.getPostRollAdUnitId(), AdType.APP_VIDEO_PATCH_AD_POST);
            if (!adResultModelCheckAdUnitId.isValid) {
                if (!this.hasCalledPostRollAdError) {
                    this.hasCalledPostRollAdError = true;
                    onVideoAdError(false, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
                    return;
                }
                return;
            }
            if (isVideoLooping() && !isVideoPlaybackCompleted()) {
                pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_AD_POST);
            }
            playPostRollAd();
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        if (!hasPreRollAd()) {
            super.onPrepared(tTVideoEngine);
            return;
        }
        int duration = tTVideoEngine.getDuration();
        if (duration != 0 ? duration >= 600000 : isAllowedPreRollAdInLive()) {
            if (this.isPreRollAdPlayed) {
                super.onPrepared(tTVideoEngine);
                return;
            }
            if (!isSupportPreRollAd()) {
                if (!this.hasCalledPreRollAdError) {
                    this.hasCalledPreRollAdError = true;
                    onVideoAdError(true, 1003, "feature is not supported in app");
                }
                super.onPrepared(tTVideoEngine);
                return;
            }
            AdContextService adContextService = getAdContextService();
            String preRollAdUnitId = this.mCallback.getPreRollAdUnitId();
            AdType adType = AdType.APP_VIDEO_PATCH_AD_PRE;
            AdResultModel adResultModelCheckAdUnitId = adContextService.checkAdUnitId(preRollAdUnitId, adType);
            if (!adResultModelCheckAdUnitId.isValid) {
                if (!this.hasCalledPreRollAdError) {
                    this.hasCalledPreRollAdError = true;
                    onVideoAdError(true, adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
                }
                if (adResultModelCheckAdUnitId.code != 1006) {
                    ((AdEventService) BdpManager.getInst().getService(AdEventService.class)).invalidAdUnitid(getAppContext(), adType.getStrType(), this.mCallback.getPreRollAdUnitId(), adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
                }
                super.onPrepared(tTVideoEngine);
                return;
            }
            super.onPrepared(tTVideoEngine);
            if (isAutoPlay()) {
                pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_AD_PRE);
                showLoading();
            }
            this.isPatchAdLoading = true;
            this.mCallback.getPatchAdManager().preloadPreRollAd(this.mCallback.getPreRollAdUnitId(), new VideoPatchAdManager.RequestCallback() { // from class: com.tt.miniapp.video.patchad.PatchAdVideoController.3
                @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager.RequestCallback
                public void onSuccess() {
                    PatchAdVideoController patchAdVideoController = PatchAdVideoController.this;
                    patchAdVideoController.isPatchAdLoading = false;
                    patchAdVideoController.dispatchVideoAdLoaded(true);
                    PatchAdVideoController.this.stopLoadingPreRollAdTimeoutTask();
                    PatchAdVideoController patchAdVideoController2 = PatchAdVideoController.this;
                    if (patchAdVideoController2.isLoadingPreRollAdTimeout) {
                        return;
                    }
                    patchAdVideoController2.isLoadingPreRollAdTimeout = true;
                    if (patchAdVideoController2.isAutoPlay()) {
                        PatchAdVideoController.this.playPreRollAd();
                    }
                }

                @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager.RequestCallback
                public void onFailure(int i, String str) {
                    PatchAdVideoController patchAdVideoController = PatchAdVideoController.this;
                    patchAdVideoController.isPatchAdLoading = false;
                    patchAdVideoController.isPreRollAdPlayed = true;
                    patchAdVideoController.onVideoAdError(true, i, str);
                    PatchAdVideoController.this.stopLoadingPreRollAdTimeoutTask();
                    PatchAdVideoController patchAdVideoController2 = PatchAdVideoController.this;
                    if (patchAdVideoController2.isLoadingPreRollAdTimeout) {
                        return;
                    }
                    patchAdVideoController2.isLoadingPreRollAdTimeout = true;
                    if (patchAdVideoController2.isAutoPlay()) {
                        PatchAdVideoController.this.startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_AD_PRE);
                    }
                }
            });
            startLoadingPreRollAdTimeoutTask();
            return;
        }
        this.isPreRollAdPlayed = true;
        super.onPrepared(tTVideoEngine);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void onVideoUrlChanged(String str, String str2) {
        super.onVideoUrlChanged(str, str2);
        resetPatchAdStatus();
    }

    public void onStuffOverVideoVisibilityChange(boolean z, boolean z2) {
        if (DebugUtil.DEBUGLOG) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStuffOverVideoVisibilityChange: ");
            sb.append(z2);
            BdpLogger.d(str, StringBuilderCache.release(sb));
        }
    }

    public void onVideoAdFullscreenChange(boolean z, boolean z2) {
        if (DebugUtil.DEBUGLOG) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVideoAdFullscreenChange: ");
            sb.append(z2);
            BdpLogger.d(str, StringBuilderCache.release(sb));
        }
    }

    public void notifyPatchAdEvent(int i, Bundle bundle) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPatchAdEvent type = ");
        sb.append(i);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        notifyVideoPluginEvent(new VideoCommonEvent(i, bundle));
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public void onProgressAndTimeUpdate(int i, int i2) {
        super.onProgressAndTimeUpdate(i, i2);
        if (i > i2 * 0.8d && !this.hasPreloadedPostRollAd && !this.isPreloadingPostRollAd && this.mPreloadedPostRollAdCount < 3 && isSupportPostRollAd() && hasPostRollAd() && !this.isPostRollAdPlayed) {
            AdContextService adContextService = getAdContextService();
            String postRollAdUnitId = this.mCallback.getPostRollAdUnitId();
            AdType adType = AdType.APP_VIDEO_PATCH_AD_POST;
            AdResultModel adResultModelCheckAdUnitId = adContextService.checkAdUnitId(postRollAdUnitId, adType);
            if (!adResultModelCheckAdUnitId.isValid) {
                if (adResultModelCheckAdUnitId.code != 1006) {
                    ((AdEventService) BdpManager.getInst().getService(AdEventService.class)).invalidAdUnitid(getAppContext(), adType.getStrType(), this.mCallback.getPreRollAdUnitId(), adResultModelCheckAdUnitId.code, adResultModelCheckAdUnitId.message);
                }
            } else {
                this.isPreloadingPostRollAd = true;
                this.mPreloadedPostRollAdCount++;
                this.mCallback.getPatchAdManager().preloadPostRollAd(this.mCallback.getPostRollAdUnitId(), new VideoPatchAdManager.RequestCallback() { // from class: com.tt.miniapp.video.patchad.PatchAdVideoController.4
                    @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager.RequestCallback
                    public void onSuccess() {
                        PatchAdVideoController patchAdVideoController = PatchAdVideoController.this;
                        patchAdVideoController.hasPreloadedPostRollAd = true;
                        patchAdVideoController.isPreloadingPostRollAd = false;
                        patchAdVideoController.dispatchVideoAdLoaded(false);
                    }

                    @Override // com.tt.miniapp.ad.manager.VideoPatchAdManager.RequestCallback
                    public void onFailure(int i3, String str) {
                        PatchAdVideoController patchAdVideoController = PatchAdVideoController.this;
                        patchAdVideoController.hasPreloadedPostRollAd = false;
                        patchAdVideoController.isPreloadingPostRollAd = false;
                    }
                });
            }
        }
    }

    public PatchAdVideoController(MiniAppContext miniAppContext, int i, PatchAdVideoCallback patchAdVideoCallback) {
        super(miniAppContext);
        this.TAG = "video_PatchAdVideoController";
        BdpHandler bdpHandler = new BdpHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(bdpHandler, "PatchAdVideoController_<init>_mHandler");
        this.mHandler = bdpHandler;
        this.isLoadingPreRollAdTimeout = false;
        this.mAudioFocusListener = new AudioManager.OnAudioFocusChangeListener() { // from class: com.tt.miniapp.video.patchad.PatchAdVideoController.1
            public AsyncContext _async_context;

            public void com_tt_miniapp_video_patchad_PatchAdVideoController$1_fork_by_transmit_onAudioFocusChange(int i2) {
            }

            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public void onAudioFocusChange(int i2) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_tt_miniapp_video_patchad_PatchAdVideoController$1_fork_by_transmit_onAudioFocusChange(i2);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }
        };
        this.mLoadingPreRollAdTimeoutTask = new Runnable() { // from class: com.tt.miniapp.video.patchad.PatchAdVideoController.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                PatchAdVideoController patchAdVideoController = PatchAdVideoController.this;
                if (patchAdVideoController.isLoadingPreRollAdTimeout) {
                    return;
                }
                patchAdVideoController.isLoadingPreRollAdTimeout = true;
                if (patchAdVideoController.isAutoPlay()) {
                    PatchAdVideoController.this.startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_AD_PRE);
                }
            }
        };
        this.mVideoPlayerId = i;
        this.mCallback = patchAdVideoCallback;
        addController(this);
    }

    public void onVideoAdError(boolean z, int i, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onVideoAdError", "isPreRollAd", Boolean.valueOf(z), "code", Integer.valueOf(i), "msg", str);
        }
        onStuffOverVideoVisibilityChange(z, true);
    }
}
