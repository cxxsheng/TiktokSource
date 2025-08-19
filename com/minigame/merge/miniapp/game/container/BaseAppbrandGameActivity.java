package com.minigame.merge.miniapp.game.container;

import X.AbstractC484000Irj;
import X.C0J1Y;
import X.C0J2G;
import X.C0J32;
import X.C0J3W;
import X.C0J50;
import X.C0JSZ;
import X.C1465405hh;
import X.C2230931CDg;
import X.C2230941CDh;
import X.C473260IaP;
import X.C482310Ip0;
import X.C484670Iso;
import X.C489540J1p;
import X.C496360JRv;
import X.InterfaceC492980JEv;
import X.RunnableC485730IuW;
import Y.AObjectS493S0100000_11;
import Y.ARunnableS150S0200000_11;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpEnsureService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted;
import com.bytedance.minigame.merge.app.minigame.basic.titlebar.MiniGameTitleBarKt;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeCtrlManager;
import com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.LaunchThreadPool;
import com.bytedance.minigame.merge.appbase.base.utils.EventHelper;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.business.ui.BdpTitleBarService;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class BaseAppbrandGameActivity extends AbstractC484000Irj implements DialogInterface.OnDismissListener, C0J3W, C0JSZ, IInterrupted {
    public boolean isCoverByTransparentActivity;
    public boolean isFirstFramePaint;
    public boolean isResume;
    public int mAdInterrupt;
    public String mAnimation;
    public AntiAddictionMgr mAntiAddictionMgr;
    public AudioManager.OnAudioFocusChangeListener mAudioFocusChangeListener;
    public AudioManager mAudioManager;
    public FrameLayout mBannerAdContainer;
    public C1465405hh mBannerParent;
    public boolean mDebugMode;
    public int mGameInterrupt;
    public AbsBdpTitleBar mGameTitleBar;
    public BdpAppStatusListener mHostStatusListener;
    public boolean mIsMenuBtnEnable;
    public BdpAppStatusListener mProxyStatusListener;
    public VolumeCtrlManager mVolumeCtrlMgr;

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public int getRole() {
        return 0;
    }

    public ViewGroup getRootView() {
        return null;
    }

    @Override // X.C1CDR
    public ViewGroup getVideoAdContainer() {
        return null;
    }

    public boolean isFullScreen() {
        return false;
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public boolean isValid() {
        return true;
    }

    @Override // X.InterfaceC482120Ioh
    public void onDOMReady() {
    }

    @Override // X.InterfaceC482120Ioh
    public void onEnvironmentReady() {
    }

    @Override // X.InterfaceC482120Ioh
    public void onFirstContentfulPaint(long j) {
    }

    @Override // X.InterfaceC482120Ioh
    public void onFirstScreenPaint(long j) {
    }

    @Override // X.C0JSZ
    public void onKeyboardHeightChanged(int i, int i2) {
    }

    public void onPluginLoad() {
    }

    @Override // X.InterfaceC482120Ioh
    public void onProgressChanged(int i) {
    }

    @Override // X.InterfaceC482120Ioh
    public void onStartLaunch(boolean z) {
    }

    @Override // X.InterfaceC482120Ioh
    public void onUpdateMiniAppLaunchConfig() {
    }

    @Override // X.InterfaceC489530J1o
    public void onUserInteraction() {
    }

    @Override // X.InterfaceC482120Ioh
    public void postError(String str) {
    }

    public void showExitAnimation(boolean z, int i) {
    }

    @Override // X.C1CDR
    public ViewGroup getBannerAdContainer() {
        return this.mBannerAdContainer;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStop() {
        super.onStop();
    }

    private void abandonAudioFocus() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.mAudioManager, this.mAudioFocusChangeListener);
    }

    public int getVolumeStreamType() {
        return this.mVolumeCtrlMgr.getInnerVolStreamType();
    }

    public void attachTitleBar() {
        getRootView().addView(this.mGameTitleBar.getRootView());
    }

    public void initGameHealth() {
        LaunchThreadPool.getInst().execute(new Runnable() { // from class: X.0J2I
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AntiAddictionMgr antiAddictionMgr = (AntiAddictionMgr) this.a.getMiniAppContext().getService(GameHealthService.class);
                BaseAppbrandGameActivity baseAppbrandGameActivity = this.a;
                antiAddictionMgr.init(baseAppbrandGameActivity.mActivity, new C0J35(this.a.mAntiAddictionMgr, baseAppbrandGameActivity.getMiniAppContext()));
                this.a.initTeenMode();
                ((AntiAddictionMgr) this.a.getMiniAppContext().getService(GameHealthService.class)).setupPolling();
            }
        });
    }

    @Override // X.InterfaceC489530J1o
    public void onAttachedToWindow() {
        BdpLogger.i("BaseAppbrandGameActivity", "mgl--- onAttachedToWindow");
    }

    public void preloadMenuDialogRes() {
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0J2J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchAlgorithmException {
                ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).preload(HostAppInfoUtil.getHostApplication(), this.a.getMiniAppContext());
                ((FavoriteGuideWidget) this.a.getMiniAppContext().getService(FavoriteGuideWidget.class)).preload(HostAppInfoUtil.getHostApplication());
                ((RevisitService) this.a.getMiniAppContext().getService(RevisitService.class)).preload(HostAppInfoUtil.getHostApplication());
                ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).recordLoginTime(this.a.getAppContext());
                this.a.mVolumeCtrlMgr.onAppReady();
            }
        });
    }

    public void initLoadingLayout() {
        AppBrandLogger.d("BaseAppbrandGameActivity", "initLoadingLayout ");
        this.mMiniGameLaunchViewService.addLaunchLoadingView(getRootView());
        BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0J0c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C492890JEm c492890JEmLIZ = C457000HpH.LIZ(this.a.getAppContext());
                BaseAppbrandGameActivity baseAppbrandGameActivity = this.a;
                if (baseAppbrandGameActivity.isShowingLoadingView && c492890JEmLIZ != null) {
                    baseAppbrandGameActivity.mMiniGameLaunchViewService.showRightAgeImgTips(baseAppbrandGameActivity.mActivity, c492890JEmLIZ);
                }
            }
        });
    }

    public void initTeenMode() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, (AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class), 2));
    }

    @Override // X.AbstractC484000Irj
    public boolean isShowingVideoAd() {
        return ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).isShowingVideoAd();
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppInstallSuccess() {
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("BaseAppbrandGameActivity_miniAppInstallSuccess");
    }

    public void removeLoadingLayout() {
        BdpLogger.i("BaseAppbrandGameActivity", "removeLoadingLayout");
        this.isShowingLoadingView = false;
        this.mMiniGameLaunchViewService.removeLaunchLoadingView(new InterfaceC492980JEv() { // from class: X.0J2n
            @Override // X.InterfaceC492980JEv
            public final void finish() {
                ((MoreGameManager) this.LIZ.getMiniAppContext().getService(MoreGameManager.class)).refreshBoxGuide(true);
            }
        });
        this.mIsMenuBtnEnable = true;
    }

    @Override // X.C1CDR
    public void onCloseVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mAdInterrupt);
    }

    @Override // X.C1CDR
    public void onShowVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).stop();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(new IInterrupted.Stub() { // from class: X.0J3N
            @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted.Stub, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
            public final boolean isValid() {
                return this.a.isShowingVideoAd();
            }

            {
                super(1);
            }
        }, this.mAdInterrupt);
    }

    private void initTitleBar() {
        if (getRootView() == null) {
            return;
        }
        AppBrandLogger.d("BaseAppbrandGameActivity", "initTitleBar ");
        this.mGameTitleBar = MiniGameTitleBarKt.initTitleBarV2(getMiniAppContext(), getRootView(), new AObjectS493S0100000_11(this, 1));
        attachTitleBar();
        BdpTitleBarService bdpTitleBarService = (BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class);
        FragmentActivity fragmentActivity = this.mActivity;
        BdpTitleBarService.Companion companion = BdpTitleBarService.Companion;
        AbsBdpTitleBar absBdpTitleBar = this.mGameTitleBar;
        companion.getClass();
        bdpTitleBarService.observeState(fragmentActivity, BdpTitleBarService.Companion.LIZ(absBdpTitleBar));
    }

    public void initAdContainerView() {
        if (getRootView() != null) {
            return;
        }
        C1465405hh c1465405hh = new C1465405hh(this.mActivity);
        getRootView().addView(c1465405hh);
        ((GameButtonManager) getMiniAppContext().getService(GameButtonManager.class)).set(c1465405hh);
        this.mBannerParent = new C1465405hh(this.mActivity);
        getRootView().addView(this.mBannerParent);
        ((GameBannerManager) getMiniAppContext().getService(GameBannerManager.class)).set(this.mBannerParent);
        this.mBannerAdContainer = new FrameLayout(this.mActivity);
        getRootView().addView(this.mBannerAdContainer);
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).setRootViewRenderComplete();
    }

    @Override // X.InterfaceC489530J1o
    public void onBackPressed() {
        if (!dispatchBackPress(100)) {
            ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setStopReason("backpress");
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).beforeBackGround(100);
            BdpLogger.i("BaseAppbrandGameActivity", "onBackPressed");
            if (this.isShowingLoadingView) {
                this.mStarkTrace = ThreadMethodProxy.currentThread().getStackTrace().toString();
            }
            ((ExitReasonService) getAppContext().getService(ExitReasonService.class)).setExitReason(ExitReason.ANDROID_PHYSICAL_BACK_BTN, "");
            tryFinishApp(100);
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onDestroy() {
        super.onDestroy();
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).finish();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onDestroyActivity();
        C482310Ip0.LJJJJIZL(getAppContext(), "micro game onDestroy called");
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mGameInterrupt);
        ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).setAbsGameTitleBar(null);
    }

    public void requestAudioFocus() {
        boolean z;
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        if (getRootView() != null && !isFullScreen()) {
            z = true;
        } else {
            z = false;
        }
        if (zIsLaunchWithFloatStyle && z) {
            return;
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) HostAppInfoUtil.getHostApplication().getSystemService("audio");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.mAudioManager, this.mAudioFocusChangeListener, 3, 3);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onPause() throws JSONException {
        this.isResume = false;
        if (isShowingVideoAd()) {
            ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        }
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).unsubscribe();
        super.onPause();
        AppBrandLogger.d("BaseAppbrandGameActivity", "onPause ");
        ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).onPause();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onPauseActivity();
        if (this.mActivity.isFinishing()) {
            ((GameButtonManager) getMiniAppContext().getService(GameButtonManager.class)).set(null);
            ((GameBannerManager) getMiniAppContext().getService(GameBannerManager.class)).set(null);
        }
        notifyMinigameStatusChange(getAppContext().getAppInfo());
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onResume() throws JSONException {
        this.isResume = true;
        super.onResume();
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).subscribe();
        if (isShowingVideoAd()) {
            ((NovelFMService) getAppContext().getService(NovelFMService.class)).stop();
        }
        AppBrandLogger.d("BaseAppbrandGameActivity", "onResume");
        GameAppInfo gameAppInfo = getMiniAppContext().e;
        if (gameAppInfo != null && !isShowingVideoAd()) {
            updateScreenOrientation(gameAppInfo.isLandScape());
        }
        C0J50 miniAppContainerView = getMiniAppContainerView();
        if (miniAppContainerView != null) {
            miniAppContainerView.LJII();
        }
        ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).onResume();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onResumeActivity();
        notifyMinigameStatusChange(gameAppInfo);
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppDownloadInstallProgress(int i) {
        updateProgressTv(0, i);
    }

    public void setVolumeStreamType(int i) {
        this.mVolumeCtrlMgr.setInnerVolStreamType(i);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTeenMode$0(AwemeMainIpcProvider awemeMainIpcProvider) {
        awemeMainIpcProvider.getTeenMode(getAppContext().getAppInfo().getAppId(), new IpcBaseCallback<Boolean>() { // from class: com.minigame.merge.miniapp.game.container.BaseAppbrandGameActivity.4
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && bool != null) {
                    if (bool.booleanValue()) {
                        ((AntiAddictionMgr) BaseAppbrandGameActivity.this.getMiniAppContext().getService(GameHealthService.class)).applyTeenTip(C496360JRv.LJIJJLI(R.string.__res_0x7f1157ff));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getTeenMode ipc error, code=");
                    sb.append(i);
                    sb.append(", msg=");
                    sb.append(str);
                    BdpLogger.e("BaseAppbrandGameActivity", StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // X.InterfaceC489530J1o
    public void onConfigurationChanged(Configuration configuration) {
        MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.onConfigurationChanged(configuration);
        }
        ((ScreenOrientationService) getAppContext().getService(ScreenOrientationService.class)).onScreenOrientationChanged();
    }

    public void updateScreenOrientation(boolean z) {
        if (z) {
            C496360JRv.LJIJI(0, this.mActivity, getMiniAppContext());
        } else {
            C496360JRv.LJIJI(1, this.mActivity, getMiniAppContext());
        }
    }

    public void doPause(int i) {
        try {
            abandonAudioFocus();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.con.bas41", "dopau", "java/lang/Throwable", ProfileManager.VERSION);
            AppBrandLogger.e("BaseAppbrandGameActivity", "dora onPause exception", th);
        }
        this.mVolumeCtrlMgr.onAppPause(this.mActivity);
    }

    public void doResume(int i) {
        try {
            requestAudioFocus();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.con.bas41", "dores3", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("BaseAppbrandGameActivity", "dora resume exception", e);
        }
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).refreshBoxGuide(false);
        this.mVolumeCtrlMgr.onAppResume(this.mActivity);
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    public void notifyMinigameStatusChange(IAppInfo iAppInfo) throws JSONException {
        if (this.isFirstFramePaint) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("gameName", iAppInfo.getAppName());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.con.bas41", "nomin2stacha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String appId = iAppInfo.getAppId();
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485730IuW(!this.isResume ? 1 : 0, appId, jSONObject));
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onContinue(int i) {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterForeground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterForeground();
        doResume(i);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onInterrupt(int i) {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterBackground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterBackground();
        doPause(i);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (isShowingVideoAd()) {
                C489540J1p.LIZ(this.mActivity, getAppContext());
            } else {
                BdpPool.postMain(1000L, new Runnable() { // from class: X.0J2k
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseAppbrandGameActivity baseAppbrandGameActivity = this.a;
                        C489540J1p.LIZ(baseAppbrandGameActivity.mActivity, baseAppbrandGameActivity.getAppContext());
                    }
                });
            }
        }
        this.mVolumeCtrlMgr.onWindowFocusChanged(z);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoSuccess(IAppInfo iAppInfo) {
        super.requestAppInfoSuccess(iAppInfo);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("TTAppbrandGameActivity_requestAppInfoSuccess");
        updateScreenOrientation(iAppInfo.isLandScape());
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnMetaReady();
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    public void tryFinishApp(int i) {
        if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle() && getRootView() != null && !C0J1Y.LJ(i)) {
            BdpLogger.i("BaseAppbrandGameActivity", "tryFinishApp isLaunchWithFloatStyle");
            showExitAnimation(true, i);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryFinishApp exitType: ");
            sb.append(i);
            BdpLogger.i("BaseAppbrandGameActivity", StringBuilderCache.release(sb));
            realFinishApp(i, i);
        }
        BdpAppStatusListener bdpAppStatusListener = this.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppExit(i);
        }
    }

    private boolean dispatchBackPress(int i) {
        if (((GameAdManagerService) getMiniAppContext().getService(GameAdManagerService.class)).onBackPressed()) {
            BdpLogger.i("BaseAppbrandGameActivity", "GameAdManagerService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ModalWebViewControl) getMiniAppContext().getService(ModalWebViewControl.class)).onBackPressed(i)) {
            BdpLogger.i("BaseAppbrandGameActivity", "ModalWebViewControl interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ApiPermissionManager) getMiniAppContext().getService(ApiPermissionManager.class)).onBackPressed(i)) {
            BdpLogger.i("BaseAppbrandGameActivity", "ApiPermissionManager interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (((ExitPopupCtxService) getMiniAppContext().getService(ExitPopupCtxService.class)).onBackPressed(i)) {
            BdpLogger.i("BaseAppbrandGameActivity", "ExitPopupCtxService interceptBackPress exitType:", Integer.valueOf(i));
            return true;
        }
        if (!((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).onBackPressed(i)) {
            return false;
        }
        BdpLogger.i("BaseAppbrandGameActivity", "MoreGameManager interceptBackPress exitType:", Integer.valueOf(i));
        return true;
    }

    public void statShowFirstPageEvent(SchemaInfo schemaInfo) {
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).stopRenderTime();
        TimeMeter.stop(this.mLoadStartTime);
        this.isShowingLoadingView = false;
        if (this.mHasActivityStoped) {
            C482310Ip0.LJJIJL(getAppContext(), "success", 0L, "");
            C482310Ip0.LJJIII(getMiniAppContext(), 0L, 0L, 0L, this.mHasActivityStoped, this.mIsActivityRecreate, false, 0L, 0L);
        } else {
            ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).reportRenderTime("success", "");
            C482310Ip0.LJJIII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        }
        this.mLaunchDuration = this.mLoadingViewShowTimes.LIZ();
        C482310Ip0.LJJ(getMiniAppContext(), this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).isDomready = true;
        C482310Ip0.LJJIFFI(getAppContext(), schemaInfo, TimeMeter.nowAfterStart(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.nowAfterStart(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_preload_result", "success", this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        ((FavoriteService) getMiniAppContext().getService(FavoriteService.class)).refreshFavoriteList(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statShowFirstPageEvent: realLaunchTimeCost: ");
        sb.append(this.mLaunchDuration);
        sb.append(" prepareCost: ");
        sb.append(this.mPreparePluginCost);
        sb.append(" isPluginReady: ");
        sb.append(this.mPluginReadyBeforeOpen);
        sb.append(" launchCost: ");
        sb.append(this.mLaunchCost);
        BdpLogger.i("BaseAppbrandGameActivity", StringBuilderCache.release(sb));
    }

    @Override // X.C0J3W
    public void onWindowSizeChange(int i, int i2) {
        ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendOnWindowResize();
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        VolumeCtrlManager volumeCtrlManager;
        boolean z = false;
        if ((i != 24 && i != 25) || (volumeCtrlManager = this.mVolumeCtrlMgr) == null) {
            return false;
        }
        if (i == 24) {
            z = true;
        }
        return volumeCtrlManager.onVolumeKeyDown(z);
    }

    public BaseAppbrandGameActivity(C484670Iso c484670Iso, FragmentActivity fragmentActivity) {
        super(c484670Iso, fragmentActivity);
        this.mGameInterrupt = -1;
        this.mAdInterrupt = -1;
        this.mProxyStatusListener = new C0J2G(this);
        this.mDebugMode = TextUtils.equals(HostAppInfoUtil.getInstance().getChannel(), "feature_beta_tmg_cp");
        AppBrandLogger.d("BaseAppbrandGameActivity", "BaseAppbrandGameActivity ");
    }

    public void realFinishApp(int i, int i2) {
        if (this.isShowingLoadingView) {
            AppBrandLogger.i("BaseAppbrandGameActivity", "onBackPressed cancelDownload");
            C482310Ip0.LJJII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), "cancel", "cancel", this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
            HashMap map = new HashMap();
            map.put("exit_type", String.valueOf(i));
            map.put("origin _exit_type", String.valueOf(i2));
            if (!TextUtils.isEmpty(this.mStarkTrace)) {
                map.put("trace", this.mStarkTrace);
                this.mStarkTrace = null;
            }
            ((BdpEnsureService) BdpManager.getInst().getService(BdpEnsureService.class)).ensureNotReachHere("mp_cancel_event_monitor", map);
        }
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LJ();
        ((AwemeFeedWidgetService) getAppContext().getService(AwemeFeedWidgetService.class)).exitGame(getActivity(), null);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        super.onCreate(schemaInfo, launchData);
        onPluginLoad();
        this.mAnimation = schemaInfo.getAnimation();
        this.mHostStatusListener = MiniAppStatusListenerManager.INSTANCE.createIpcStatusListener(schemaInfo.getAppId());
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).startLaunch(schemaInfo, launchData, "activity");
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("TTAppbrandGameActivity_onCreate");
        this.mVolumeCtrlMgr = new VolumeCtrlManager();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).bindManager(this);
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onCreateActivity();
        if (C0J32.LIZ()) {
            ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).registerInterceptor(new C2230931CDg(getAppContext()));
        }
        if (C0J32.LIZIZ()) {
            ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).registerInterceptor(new C2230941CDh(getAppContext()));
        }
        getAppContext().getService(AdApiService.class);
        BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
        EventHelper.reportSessionLaunch(schemaInfo, 3841, hostInfo.getPluginVersion());
        EventHelper.reportSessionLaunch(schemaInfo, 306228, hostInfo.getPluginVersion());
        C473260IaP c473260IaP = new C473260IaP("mp_load_start", getMiniAppContext(), schemaInfo, null);
        c473260IaP.LIZ.kv("mgl_load_view_state", Integer.valueOf(((PreloadManager) getAppContext().getService(PreloadManager.class)).getLoadViewState()));
        c473260IaP.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(this.mPluginReadyBeforeOpen));
        c473260IaP.LIZ();
        initTitleBar();
        ((BdpTitleBarService) getAppContext().getService(BdpTitleBarService.class)).setAbsGameTitleBar(this.mGameTitleBar);
        initLoadingLayout();
        this.mAntiAddictionMgr = (AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class);
        initAdContainerView();
        ((PreloadManager) getMiniAppContext().getService(PreloadManager.class)).cleanPreloadPage();
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(this, this.mGameInterrupt);
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).bindView(this, this.mProxyStatusListener);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_mp_show", "success", this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
    }

    @Override // X.InterfaceC489530J1o
    public boolean onActivityResult(int i, int i2, Intent intent) {
        BdpLogger.d("BaseAppbrandGameActivity", "onActivityResult", Integer.valueOf(i), Integer.valueOf(i));
        if (i == 14) {
            this.isCoverByTransparentActivity = false;
        }
        BdpLogger.logOrToast("BaseAppbrandGameActivity", "please use BdpActivityResultRequest.startForResult()");
        return false;
    }

    public void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, boolean z, long j, long j2) {
        addMiniApkLaunchEvent(schemaInfo, str, str2, 0L, z, j, j2);
    }

    public void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, long j, boolean z, long j2, long j3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        long j4 = j;
        JSONObject extra = schemaInfo.getExtra();
        if (extra == null || (jSONObjectOptJSONObject = extra.optJSONObject("event_extra")) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("miniapk_extra")) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ("mp_miniapk_mp_show".equals(str)) {
            long jOptLong = jSONObjectOptJSONObject2.optLong("launch_time", 0L);
            if (jOptLong <= 0) {
                return;
            } else {
                j4 = jCurrentTimeMillis - jOptLong;
            }
        }
        C482310Ip0.LJJIIJZLJL(getAppContext(), str, j4, jCurrentTimeMillis, str2, z, j2, j3);
    }
}
