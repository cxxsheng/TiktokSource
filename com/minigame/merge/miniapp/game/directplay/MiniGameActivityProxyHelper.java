package com.minigame.merge.miniapp.game.directplay;

import X.AbstractC484000Irj;
import X.ActivityC489520J1n;
import X.C0J1Y;
import X.C0J2A;
import X.C0J2D;
import X.C0J2P;
import X.C0J32;
import X.C0J35;
import X.C0J3R;
import X.C0J3W;
import X.C0J50;
import X.C0J9U;
import X.C0JSZ;
import X.C1465405hh;
import X.C2230931CDg;
import X.C2230941CDh;
import X.C472780IZd;
import X.C473260IaP;
import X.C473820IbJ;
import X.C481550Inm;
import X.C482310Ip0;
import X.C482810Ipo;
import X.C484670Iso;
import X.C485550IuE;
import X.C485620IuL;
import X.C489540J1p;
import X.C489910J3a;
import X.C496360JRv;
import X.C496460JSf;
import X.C830730Wbc;
import X.InterfaceC472470IXy;
import X.InterfaceC473960IbX;
import X.InterfaceC480990Ims;
import X.InterfaceC492980JEv;
import X.RunnableC485730IuW;
import Y.AObjectS302S0100000_11;
import Y.AObjectS45S0201000_11;
import Y.AObjectS493S0100000_11;
import Y.AObjectS736S0100000_11;
import Y.ARunnableS150S0200000_11;
import Y.ARunnableS347S0100000_11;
import Y.ARunnableS39S1000000_11;
import Y.ARunnableS6S0100100_11;
import Y.ARunnableS78S0300000_11;
import Y.ATListenerS619S0100000_11;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.base.api.internal.BaseInvCallerUtil;
import com.byted.mgl.merge.local.pluginloader.PluginLoader;
import com.byted.mgl.merge.local.pluginloader.PluginLogger;
import com.byted.mgl.merge.service.api.aweme.BdpAwemeService;
import com.byted.mgl.merge.service.api.host.BdpGameAccountService;
import com.byted.mgl.merge.service.api.shortcut.BdpShortcutService;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.log.BlockALog;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICertainCall;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.exit.ExitReasonService;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.appbase.service.protocol.favorite.FavoriteService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.bdp.serviceapi.defaults.event.LoadFailedType;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.favoriteguide.contextservice.FavoriteGuideWidget;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppStatusListenerManager;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.GameInterruptService;
import com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted;
import com.bytedance.minigame.merge.app.minigame.basic.util.FixAndroidWebviewKeyBoard;
import com.bytedance.minigame.merge.app.minigame.basic.util.TTGameStuckDetector;
import com.bytedance.minigame.merge.app.minigame.basic.volume.GameVolController;
import com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeCtrlManager;
import com.bytedance.minigame.merge.app.minigame.business.novel.NovelFMService;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.GameRecordManager;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.MarkHelper;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.LaunchThreadPool;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.base.utils.EventHelper;
import com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.AdApiService;
import com.bytedance.minigame.merge.appbase.service.protocol.announcement.AnnouncementService;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.IMglGameEngineAbility;
import com.bytedance.minigame.merge.appbase.service.protocol.feedwidget.AwemeFeedWidgetService;
import com.bytedance.minigame.merge.appbase.service.protocol.gamegift.GameGiftService;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.minigame.merge.appbase.service.protocol.menutoast.MiniGameMenuToastService;
import com.bytedance.minigame.merge.appbase.service.protocol.revisit.RevisitService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.jsbinding.JsEngine;
import com.he.jsbinding.JsScopedContext;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.ad.GameAdManagerService;
import com.minigame.merge.miniapp.base.MiniGameNextProcessOptAB;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.debug.PerformanceService;
import com.minigame.merge.miniapp.exit.popup.ExitPopupCtxService;
import com.minigame.merge.miniapp.extraWeb.control.DebugWebViewControl;
import com.minigame.merge.miniapp.extraWeb.control.ModalWebViewControl;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.minigame.merge.miniapp.game.cloudgame.MiniGameCloudAbilityV2;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameView;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import com.minigame.merge.miniapp.game.health.GameHealthService;
import com.minigame.merge.miniapp.game.live.AbsGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveService;
import com.minigame.merge.miniapp.game.live.IGameLiveServiceV2;
import com.minigame.merge.miniapp.game.more.MoreGameManager;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.keyboarddetect.KeyBoardHeightService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastService;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapp.mix.loading.CustomLoadFailedDialog;
import com.minigame.merge.miniapp.monitor.GameInfoTask;
import com.minigame.merge.miniapp.monitor.timeline.GamePerfCollector;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.preload.PreloadManager;
import com.minigame.merge.miniapp.report.TimeLogger;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.usability.UsabilityReportService;
import com.minigame.merge.miniapp.service.autojump.MiniGameAutoJumpService;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugStatusView;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS124S0110000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MiniGameActivityProxyHelper extends AbstractC484000Irj implements DialogInterface.OnDismissListener, C0J3W, C0JSZ, IInterrupted, InterfaceC473960IbX, VolumeCtrlInterface, InterfaceC480990Ims {
    public String bubbleKey;
    public String coldLaunchRouteId;
    public BdpAwemeService.JsEventCallback couponJsEventCallback;
    public long exitGameTime;
    public GameVolController gameVolController;
    public boolean hasReceiveFirstFrame;
    public boolean isCoverByTransparentActivity;
    public boolean isFirstFramePaint;
    public boolean isFirstResume;
    public boolean isGeneratingSnapshot;
    public boolean isLaunched;
    public boolean isResume;
    public int mAdInterrupt;
    public String mAnimation;
    public AudioManager mAudioManager;
    public Bitmap mCachedSnapshotBitmap;
    public C0J2A mGameAbility;
    public int mGameInterrupt;
    public AbsGameLiveService mGameLiveService;
    public TTGameStuckDetector mGameStuckDetector;
    public BdpAppStatusListener mHostStatusListener;
    public Runnable mRemoveLoadingLayoutRunnable;
    public final Object mSnapshotLock;
    public TMGRuntime mTmgRuntime;
    public IUnityMixService mUnityMixService;
    public VolumeCtrlManager mVolumeCtrlMgr;
    public BdpAppStatusListener proxyStatusListener;

    public static /* synthetic */ void lambda$abandonAudioFocus$23(int i) {
    }

    public static /* synthetic */ void lambda$requestAudioFocus$22(int i) {
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public int getRole() {
        return 0;
    }

    @Override // X.C1CDR
    public ViewGroup getVideoAdContainer() {
        return null;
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$doOnCreateForUnity$2() {
        onBackPressed();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firstFramePaint$10() {
        getContextContentView().LJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firstFramePaint$9() {
        this.mVolumeCtrlMgr.onAppReady();
    }

    @Override // com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface
    public int getVolumeStreamType() {
        return this.mVolumeCtrlMgr.getInnerVolStreamType();
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onLowMemory() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onLowMemory();
        }
    }

    private void abandonAudioFocus() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(this.mAudioManager, new AudioManager.OnAudioFocusChangeListener() { // from class: X.0J3F
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                MiniGameActivityProxyHelper.lambda$abandonAudioFocus$23(i);
            }
        });
    }

    private void clearCacheSnapshot() {
        C0J9U.LJFF(new Runnable() { // from class: X.0J31
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this.a.mSnapshotLock) {
                    this.a.mCachedSnapshotBitmap = null;
                }
            }
        }, ThreadPools.defaults(), true);
    }

    private void doResume() {
        this.mVolumeCtrlMgr.onAppResume(this.mActivity);
        doEngineResume();
    }

    private boolean isUnityGame() {
        return getAppContext().getAppInfo().isSCGame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startMonitorFirstPaint$25() {
        removeLoadingLayout();
        getContextContentView().LJ();
        this.mRemoveLoadingLayoutRunnable = null;
    }

    private void stopMonitorFirstPaint() {
        Runnable runnable = this.mRemoveLoadingLayoutRunnable;
        if (runnable != null) {
            BdpPool.cancelRunnable(runnable);
            this.mRemoveLoadingLayoutRunnable = null;
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public ApplicationInfo getApplicationInfo() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getApplicationInfo();
        }
        return null;
    }

    @Override // X.C1CDR
    public ViewGroup getBannerAdContainer() {
        return getContextContentView().getBannerAdContainer();
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getCacheDir() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getCacheDir();
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public int getEngineCode() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getEngineCode();
        }
        return 0;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getExternalCacheDir() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getExternalCacheDir();
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getFilesDir() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getFilesDir();
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public C0J50 getMiniAppContainerView() {
        return getContextContentView().getRootLayout();
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public String getPackageCodePath() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getPackageCodePath();
        }
        return null;
    }

    @Override // X.AbstractC484000Irj
    public String getRenderType() {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getRenderType();
        }
        return super.getRenderType();
    }

    public void initGameHealth() {
        LaunchThreadPool.getInst().execute(new ARunnableS347S0100000_11(this, 9));
    }

    @Override // X.InterfaceC489530J1o
    public void onAttachedToWindow() {
        BdpLogger.i("MiniGameActivityProxyHelper", "mgl--- onAttachedToWindow");
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStart() {
        super.onStart();
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onStart();
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onStop() {
        super.onStop();
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onStop();
        }
    }

    private void addGameStuckDetector() {
        TMGRuntime tMGRuntime = this.mTmgRuntime;
        if (tMGRuntime != null) {
            TTGameStuckDetector tTGameStuckDetector = new TTGameStuckDetector(getMiniAppContext(), tMGRuntime.LJFF);
            this.mGameStuckDetector = tTGameStuckDetector;
            this.mTmgRuntime.LJIIJ(tTGameStuckDetector);
        }
    }

    private void detectBlank() {
        if (!BlankScreenUtil.LIZLLL()) {
            return;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS6S0100100_11(this, SystemClock.elapsedRealtime(), 0));
    }

    private synchronized AbsGameLiveService ensureLiveService() {
        if (this.mGameLiveService == null) {
            this.mGameLiveService = (AbsGameLiveService) getMiniAppContext().getService(IGameLiveService.class);
        }
        return this.mGameLiveService;
    }

    private void initTeenMode() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS150S0200000_11(this, (AwemeMainIpcProvider) BaseInvCallerUtil.getIpcDelegate().getMainBdpIPC().create(AwemeMainIpcProvider.class), 3));
    }

    private boolean isInHostStack() {
        FragmentActivity activity = getActivity();
        if (activity instanceof ActivityC489520J1n) {
            return ((ActivityC489520J1n) activity).isInHostStack();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$firstFramePaint$8() {
        getContextContentView().LJI();
        if (this.mActivity != null && this.gameVolController == null) {
            GameVolController gameVolControllerTryNewInst = GameVolController.tryNewInst(getMiniAppContext());
            this.gameVolController = gameVolControllerTryNewInst;
            this.mVolumeCtrlMgr.initController(gameVolControllerTryNewInst);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerCouponLynx$11() {
        ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).onCouponPageClose(getAppContext().getAppInfo().getAppId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$releaseFeedVideo$15() {
        BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS347S0100000_11(new IpcBaseCallback() { // from class: X.0J3B
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public final void onResponse(int i, String str, Object obj) {
                this.LIZ.lambda$releaseFeedVideo$14(i, str, (Long) obj);
            }
        }, 59));
    }

    private void onAppLaunch() {
        if (!this.isShowingLoadingView) {
            ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendHotAppLaunchTask().start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameInfoTask() {
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new JsEngine.ScopeCallback() { // from class: X.0J2T
            @Override // com.he.jsbinding.JsEngine.ScopeCallback
            public final void run(JsScopedContext jsScopedContext) {
                PerformanceService performanceService = (PerformanceService) this.LIZ.getAppContext().getService(PerformanceService.class);
                performanceService.setFpsMonitorTask(new C0JGA(this.LIZ.getMiniAppContext(), Choreographer.getInstance()));
                if (performanceService.isReportPerformance()) {
                    ((PerformanceService) this.LIZ.getMiniAppContext().getService(PerformanceService.class)).setGameInfoTask(new GameInfoTask(this.LIZ.getMiniAppContext()));
                }
            }
        });
    }

    private void unregisterCouponLynx() {
        if (this.couponJsEventCallback != null) {
            ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", false, this.couponJsEventCallback);
            this.couponJsEventCallback = null;
        }
    }

    @Override // X.InterfaceC480990Ims
    public void contextDestroy() {
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mGameInterrupt);
    }

    public MiniGameView getContextContentView() {
        return ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).getMiniGameView();
    }

    @Override // X.AbstractC484000Irj
    public boolean isShowingVideoAd() {
        return ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).isShowingVideoAd();
    }

    public boolean isVConsoleSwitchOn() {
        return ((DebugWebViewControl) getMiniAppContext().getService(DebugWebViewControl.class)).isVConsoleSwitchOn();
    }

    public void removeLoadingLayout() {
        this.isShowingLoadingView = false;
        final MiniGameView contextContentView = getContextContentView();
        contextContentView.n = false;
        contextContentView.o = true;
        ((MiniGameLaunchViewService) contextContentView.a.getService(MiniGameLaunchViewService.class)).removeLaunchLoadingView(new InterfaceC492980JEv() { // from class: X.0J2b
            @Override // X.InterfaceC492980JEv
            public final void finish() {
                if (((MiniAppStatusService) contextContentView.getAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle()) {
                    AbsBdpTitleBar absBdpTitleBar = contextContentView.i;
                    if (absBdpTitleBar != null) {
                        absBdpTitleBar.setGameCenterIconVisibility(false);
                    }
                    AbsBdpTitleBar absBdpTitleBar2 = contextContentView.i;
                    if (absBdpTitleBar2 != null) {
                        absBdpTitleBar2.setXScreenSlideIconVisibility(true);
                        return;
                    }
                    return;
                }
                ((MoreGameManager) contextContentView.getAppContext().getService(MoreGameManager.class)).refreshBoxGuide(true);
            }
        });
    }

    private void doPause() {
        this.mVolumeCtrlMgr.onAppPause(getActivity());
        getContextContentView().LIZLLL();
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            return;
        }
        doEnginePause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initGameHealth$20() {
        ((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).init(this.mActivity, new C0J35((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class), getMiniAppContext()));
        initTeenMode();
        ((AntiAddictionMgr) getMiniAppContext().getService(GameHealthService.class)).setupPolling();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onJsCoreLoadSuccess$18() {
        MiniGameView contextContentView = getContextContentView();
        if (((DebugWebViewControl) contextContentView.a.getService(DebugWebViewControl.class)).isVConsoleSwitchOn()) {
            DebugWebViewControl debugWebViewControl = (DebugWebViewControl) contextContentView.a.getService(DebugWebViewControl.class);
            debugWebViewControl.initVConsoleViews(contextContentView, new FrameLayout.LayoutParams(-1, -1));
            FragmentActivity currentActivity = ((MiniAppStatusService) contextContentView.a.getService(MiniAppStatusService.class)).getCurrentActivity();
            if (currentActivity != null) {
                FixAndroidWebviewKeyBoard.assistActivity(currentActivity, debugWebViewControl.getWebView());
            }
        }
    }

    private void onGameEnter() {
        ((BdpShortcutService) BdpManager.getInst().getService(BdpShortcutService.class)).onGameEnter(getAppContext().getAppInfo().getAppId(), getAppContext().getAppInfo().getLaunchFrom(), this.bubbleKey);
    }

    private void registerCouponLynx() {
        if (this.couponJsEventCallback != null) {
            return;
        }
        this.couponJsEventCallback = new BdpAwemeService.JsEventCallback() { // from class: X.0J3A
            @Override // com.byted.mgl.merge.service.api.aweme.BdpAwemeService.JsEventCallback
            public final void onReceiveJsEvent(String str, JSONObject jSONObject) {
                this.LIZ.lambda$registerCouponLynx$12(str, jSONObject);
            }
        };
        ((BdpAwemeService) BdpManager.getInst().getService(BdpAwemeService.class)).handlePageEventListenerInMainProcess("hg_lynx_close_coupon_icon", true, this.couponJsEventCallback);
    }

    private void releaseFeedVideo() {
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("bdp_open_game_release_video");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS347S0100000_11(new IpcBaseCallback() { // from class: X.0J39
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public final void onResponse(int i, String str, Object obj) {
                    this.LIZ.lambda$releaseFeedVideo$13(i, str, (Long) obj);
                }
            }, 60));
        } else {
            BdpPool.postMain(1000L, new ARunnableS347S0100000_11(this, 11));
        }
    }

    private void startMonitorFirstPaint() {
        if (getMiniAppContext().e.isLocalTest() && !getMiniAppContext().e.isPlayableGame()) {
            BdpPool.cancelRunnable(this.mRemoveLoadingLayoutRunnable);
            ARunnableS347S0100000_11 aRunnableS347S0100000_11 = new ARunnableS347S0100000_11(this, 10);
            this.mRemoveLoadingLayoutRunnable = aRunnableS347S0100000_11;
            BdpPool.postMain(ImSdkSlowDbOpCostLimitSettings.DEFAULT, aRunnableS347S0100000_11);
        }
    }

    public void executeGameApp() {
        BdpLogger.i("MiniGameActivityProxyHelper", "exeGameApp");
        startMonitorFirstPaint();
        final TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
        ((JscCoreService) getAppContext().getService(JscCoreService.class)).loadStartGameServiceTask().certain(new ICertainCall() { // from class: X.0J30
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(Object obj, Throwable th, Flow flow) {
                return this.LIZ.lambda$executeGameApp$16(timeMeterNewAndStart, (Throwable) obj, th, flow);
            }
        }).start();
    }

    public void firstFramePaintKeyEvent() {
        ((GameTimeline) getMiniAppContext().getService(GameTimeline.class)).fp(this.coldLaunchRouteId, System.currentTimeMillis());
        statShowFirstPageEvent(getAppContext().getAppInfo().getSchemeInfo());
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppInstallSuccess() {
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_miniAppInstallSuccess");
        updateScreenOrientation(getMiniAppContext().e.isLandScape());
    }

    @Override // X.C1CDR
    public void onCloseVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).remove(this.mAdInterrupt);
    }

    @Override // X.C1CDR
    public void onShowVideoAd() {
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).stop();
        this.mAdInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(new IInterrupted.Stub() { // from class: X.0J3O
            @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted.Stub, com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
            public final boolean isValid() {
                return this.a.isShowingVideoAd();
            }

            {
                super(1);
            }
        }, this.mAdInterrupt);
    }

    private void initDoraPlatform() {
        addGameStuckDetector();
        IMglGameEngineAbility iMglGameEngineAbility = this.mTmgRuntime.LJFF;
        ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).setCurGameEngine(iMglGameEngineAbility.getEngineType(), iMglGameEngineAbility.version());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current game engine is: ");
        sb.append(iMglGameEngineAbility.getEngineType().getType());
        BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).setGameEngine(iMglGameEngineAbility);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_doraInitFinish");
        BdpLogger.d("MiniGameActivityProxyHelper", "set firstPaintCallback");
        this.mTmgRuntime.LJIIIZ(new InterfaceC472470IXy() { // from class: X.0J3K
            @Override // X.InterfaceC472470IXy
            public final void firstPaintCallback() throws JSONException {
                this.LIZ.firstFramePaint();
            }
        });
    }

    private void initGameLiveStreamService() {
        Object gameEngineApp = this.mTmgRuntime.LJFF.getGameEngineApp();
        C1465405hh bannerParent = getContextContentView().getBannerParent();
        IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getAppContext().getService(IGameLiveServiceV2.class);
        if (this.mActivity != null && gameEngineApp != null && !((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).isLiveAnchor() && !iGameLiveServiceV2.shouldUseNewGameLiveService()) {
            ensureLiveService().onActivityCreate(this.mActivity, this.mTmgRuntime.LIZ, gameEngineApp, bannerParent);
        }
    }

    private void requestAudioFocus() {
        boolean zIsLaunchWithFloatStyle = ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle();
        boolean zIsCurrentXScreen = ((MiniGameViewService) getAppContext().getService(MiniGameViewService.class)).isCurrentXScreen();
        if (zIsLaunchWithFloatStyle && zIsCurrentXScreen) {
            return;
        }
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) HostAppInfoUtil.getHostApplication().getSystemService("audio");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_requestAudioFocus_com_ss_android_ugc_aweme_lancet_LowMemoryOptLancet_requestAudioFocus(this.mAudioManager, new AudioManager.OnAudioFocusChangeListener() { // from class: X.0J3E
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                MiniGameActivityProxyHelper.lambda$requestAudioFocus$22(i);
            }
        }, 3, 3);
    }

    public void doEnginePause() {
        if (!isUnityGame() && !getAppContext().getAppInfo().isCloudNormalGame()) {
            try {
                TMGRuntime tMGRuntime = this.mTmgRuntime;
                if (tMGRuntime != null) {
                    tMGRuntime.LJFF.pause();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.min12", "doEnginePause", "java/lang/Throwable", ProfileManager.VERSION);
                AppBrandLogger.e("MiniGameActivityProxyHelper", "dora onPause exception", th);
            }
        } else {
            C0J2A c0j2a = this.mGameAbility;
            if (c0j2a != null) {
                c0j2a.doPause();
            }
        }
        TTGameStuckDetector tTGameStuckDetector = this.mGameStuckDetector;
        if (tTGameStuckDetector != null) {
            tTGameStuckDetector.setPause(true);
        }
    }

    public void doEngineResume() {
        try {
            TMGRuntime tMGRuntime = this.mTmgRuntime;
            if (tMGRuntime != null) {
                tMGRuntime.LJFF.resume();
            }
            TTGameStuckDetector tTGameStuckDetector = this.mGameStuckDetector;
            if (tTGameStuckDetector != null) {
                tTGameStuckDetector.setPause(false);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min12", "doEngineResume", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniGameActivityProxyHelper", "dora resume exception", e);
        }
        MiniGameView contextContentView = getContextContentView();
        boolean z = this.isCoverByTransparentActivity;
        contextContentView.f8304m = false;
        BdpPool.runOnMain(new ALambdaS124S0110000_11(contextContentView, z, 3));
        clearCacheSnapshot();
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.doResume();
        }
    }

    @Override // X.InterfaceC489530J1o
    public void onBackPressed() {
        if (!dispatchBackPress()) {
            ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setStopReason("backpress");
            ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).beforeBackGround(100);
            BdpLogger.i("MiniGameActivityProxyHelper", "onBackPressed");
            if (this.isShowingLoadingView) {
                this.mStarkTrace = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
            }
            ExitReasonService exitReasonService = (ExitReasonService) getAppContext().getService(ExitReasonService.class);
            ExitReason exitReason = ExitReason.ANDROID_PHYSICAL_BACK_BTN;
            exitReasonService.setExitReason(exitReason, "");
            ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).recordExitReason(exitReason);
            tryFinishApp(100);
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onDestroy() {
        C0J2A c0j2a;
        super.onDestroy();
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onDestroyActivity();
        C482310Ip0.LJJJJIZL(getAppContext(), "micro game onDestroy called");
        ((KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class)).unBind();
        GameVolController gameVolController = this.gameVolController;
        if (gameVolController != null) {
            gameVolController.onActivityDestroy();
        }
        this.gameVolController = null;
        unregisterCouponLynx();
        FragmentActivity fragmentActivity = this.mActivity;
        if ((fragmentActivity == null || !(fragmentActivity instanceof ActivityC489520J1n) || !((MiniGameViewService) getMiniAppContext().getService(MiniGameViewService.class)).dispatchBdpContextDestroy(((ActivityC489520J1n) this.mActivity).isInHostStack())) && (c0j2a = this.mGameAbility) != null) {
            c0j2a.onDestroy();
        }
    }

    private boolean dispatchBackPress() {
        if (((GameAdManagerService) getMiniAppContext().getService(GameAdManagerService.class)).onBackPressed()) {
            BdpLogger.i("MiniGameActivityProxyHelper", "GameAdManagerService interceptBackPress exitType:", 100);
            return true;
        }
        if (((ModalWebViewControl) getMiniAppContext().getService(ModalWebViewControl.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxyHelper", "ModalWebViewControl interceptBackPress exitType:", 100);
            return true;
        }
        if (((ApiPermissionManager) getMiniAppContext().getService(ApiPermissionManager.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxyHelper", "ApiPermissionManager interceptBackPress exitType:", 100);
            return true;
        }
        if (((ExitPopupCtxService) getMiniAppContext().getService(ExitPopupCtxService.class)).onBackPressed(100)) {
            BdpLogger.i("MiniGameActivityProxyHelper", "ExitPopupCtxService interceptBackPress exitType:", 100);
            return true;
        }
        if (!((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).onBackPressed(100)) {
            return false;
        }
        BdpLogger.i("MiniGameActivityProxyHelper", "MoreGameManager interceptBackPress exitType:", 100);
        return true;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onPause() throws JSONException {
        this.isResume = false;
        if (isShowingVideoAd()) {
            ((NovelFMService) getAppContext().getService(NovelFMService.class)).play();
        }
        ((NovelFMService) getAppContext().getService(NovelFMService.class)).unsubscribe();
        super.onPause();
        BdpLogger.d("MiniGameActivityProxyHelper", "onPause ");
        ((KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class)).removeObserver(this);
        if (!((MiniGameAutoJumpService) getMiniAppContext().getService(MiniGameAutoJumpService.class)).needInterceptOnPause()) {
            ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).onPause();
        }
        ((GameAdManagerService) getAppContext().getService(GameAdManagerService.class)).onPauseActivity();
        FragmentActivity fragmentActivity = this.mActivity;
        if (fragmentActivity != null && fragmentActivity.isFinishing()) {
            ((GameButtonManager) getMiniAppContext().getService(GameButtonManager.class)).set(null);
            ((GameBannerManager) getMiniAppContext().getService(GameBannerManager.class)).set(null);
        }
        notifyMinigameStatusChange(getAppContext().getAppInfo());
        try {
            abandonAudioFocus();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.min12", "opau", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameActivityProxyHelper", "Abandon Audio Focus error");
        }
        ((GamePerfCollector) getMiniAppContext().getService(GamePerfCollector.class)).onPagePause(getRouteId());
        if (getAppContext().getAppInfo().isSCGame()) {
            return;
        }
        MiniGameView contextContentView = getContextContentView();
        contextContentView.f8304m = true;
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS842S0100000_11(contextContentView, 403));
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onPause();
            ((IUnityMixService) getMiniAppContext().getService(IUnityMixService.class)).enterBackground(getMiniAppContext().getCurrentActivity());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0147  */
    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper.onResume():void");
    }

    public void firstFramePaint() throws JSONException {
        this.isFirstFramePaint = true;
        miniAppDownloadInstallProgress(100);
        this.proxyStatusListener.onCustomEvent("key_app_on_fp", null);
        ((ExternalAccessService) getAppContext().getService(ExternalAccessService.class)).onLaunchSuccess();
        boolean zIsPlayableGame = getAppContext().getAppInfo().isPlayableGame();
        ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).firstStartGame();
        if (!zIsPlayableGame) {
            ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnGameRendered();
            ((MarkHelper) getMiniAppContext().getService(MarkHelper.class)).sendMarkSize();
            if (!((FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
                ((GameGiftService) getMiniAppContext().getService(GameGiftService.class)).initFloatBall(getContextContentView().getRootLayout());
            } else {
                ((GameGiftService) getMiniAppContext().getService(GameGiftService.class)).initRoot(getContextContentView().getRootLayout());
            }
            BdpLogger.i("MiniGameActivityProxyHelper", "check live");
            IGameLiveServiceV2 iGameLiveServiceV2 = (IGameLiveServiceV2) getMiniAppContext().getService(IGameLiveServiceV2.class);
            if (iGameLiveServiceV2.shouldUseNewGameLiveService()) {
                iGameLiveServiceV2.onFirstPaint();
            } else {
                ensureLiveService().onTimeToCheckLive(1);
            }
            BdpPool.runOnMain(new Runnable() { // from class: X.0J2K
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws NoSuchAlgorithmException {
                    ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).preload(HostAppInfoUtil.getHostApplication(), this.a.getMiniAppContext());
                    ((FavoriteGuideWidget) this.a.getMiniAppContext().getService(FavoriteGuideWidget.class)).preload(HostAppInfoUtil.getHostApplication());
                    ((RevisitService) this.a.getMiniAppContext().getService(RevisitService.class)).preload(HostAppInfoUtil.getHostApplication());
                    ((ExitPopupCtxService) this.a.getMiniAppContext().getService(ExitPopupCtxService.class)).recordLoginTime(this.a.getAppContext());
                }
            });
            ((AnnouncementService) getMiniAppContext().getService(AnnouncementService.class)).setFirstFrameReady(true);
        }
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).onLoadGameJsSuccess();
        stopMonitorFirstPaint();
        ((GameTimeline) getMiniAppContext().getService(GameTimeline.class)).fp(this.coldLaunchRouteId, System.currentTimeMillis());
        if (getActivity() != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS39S1000000_11(getActivity().getClass().getSimpleName(), 2));
        }
        if (C482810Ipo.LIZ()) {
            BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 12));
        }
        BdpPool.postMain(new ARunnableS347S0100000_11(this, 13));
        ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).addEvent("stopLaunchTime");
        ((AutoTestManager) getMiniAppContext().getService(AutoTestManager.class)).endAutoTest();
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_doraFirstFrame");
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).onFirstPaint();
        removeLoadingLayout();
        C485620IuL.LJIIIIZZ(getMiniAppContext().e, getScreenOrientationFromAppConfig(), "open", null, true);
        this.mMicroAppStartShowTimes = System.currentTimeMillis();
        statShowFirstPageEvent(getAppContext().getAppInfo().getSchemeInfo());
        notifyMinigameStatusChange(getAppContext().getAppInfo());
        ((LaunchTaskOptService) getAppContext().getService(LaunchTaskOptService.class)).onFp();
        if (!zIsPlayableGame) {
            if (this.mActivity != null) {
                BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 14));
            }
            ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnGameFirstPaint();
            if (!((FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay() || ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).isRestartWithActivity()) {
                initGameHealth();
            }
            ((AwemeFeedWidgetService) getAppContext().getService(AwemeFeedWidgetService.class)).firstPaintShow();
            ((MiniGameMenuToastService) getAppContext().getService(MiniGameMenuToastService.class)).startListen();
            ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).resumeFromRestart();
            C0J50 miniAppContainerView = getMiniAppContainerView();
            miniAppContainerView.getClass();
            BdpPool.runOnMain(new ARunnableS347S0100000_11(miniAppContainerView, 30));
            ((ShareService) getAppContext().getService(ShareService.class)).registerScreenshotObserver();
            ((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).tryStartCast();
            ((PreloadManager) getAppContext().getService(PreloadManager.class)).preloadMdl();
            ((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).cleanOldUnityWebGLCache();
            releaseFeedVideo();
            if (((Boolean) MiniGameNextProcessOptAB.LIZ.getValue()).booleanValue() && ((Boolean) MiniGameNextProcessOptAB.LIZIZ.getValue()).booleanValue()) {
                C485620IuL.LJIIIZ(PageSessionHandleDelay.DEFAULT);
            }
        }
        registerCouponLynx();
        onGameEnter();
    }

    public void bindCurActivity(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$doOnCreateForUnity$3(TimeMeter timeMeter) {
        onJsCoreLoadSuccess(timeMeter);
        return null;
    }

    public void onNewActivity(FragmentActivity fragmentActivity) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onNewActivity(fragmentActivity);
        }
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onTrimMemory(int i) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onTrimMemory(i);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.base.volume.VolumeCtrlInterface
    public void setVolumeStreamType(int i) {
        this.mVolumeCtrlMgr.setInnerVolStreamType(i);
    }

    private void checkBaseLibVersionFail(Throwable th) {
        BdpPool.runOnMain(new ARunnableS150S0200000_11(this, th, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$doOnCreateForUnity$6(final Integer num) {
        BdpPool.runOnMain((Function0<Unit>) new Function0() { // from class: X.0J3Q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.a.lambda$doOnCreateForUnity$5(num);
            }
        });
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.dispatchKeyEvent(keyEvent);
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public File getExternalFilesDir(String str) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getExternalFilesDir(str);
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public String getSharedPreferencesName(String str) {
        C0J2A c0j2a;
        if (str == null || (c0j2a = this.mGameAbility) == null) {
            return null;
        }
        return c0j2a.getSharedPreferencesName(str);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Resources.Theme getTheme(Resources.Theme theme) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.getTheme(theme);
        }
        return null;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C489540J1p.LIZ(this.mActivity, getAppContext());
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.onGenericMotionEvent(motionEvent);
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onTouchEvent(MotionEvent motionEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.onTouchEvent(motionEvent);
        }
        return null;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean setRequestedOrientation(int i) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return Boolean.valueOf(c0j2a.setRequestedOrientation(i));
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTeenMode$21(AwemeMainIpcProvider awemeMainIpcProvider) {
        awemeMainIpcProvider.getTeenMode(getAppContext().getAppInfo().getAppId(), new IpcBaseCallback<Boolean>() { // from class: com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper.6
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Boolean bool) {
                if (i == 100 && bool != null) {
                    if (bool.booleanValue()) {
                        ((AntiAddictionMgr) MiniGameActivityProxyHelper.this.getMiniAppContext().getService(GameHealthService.class)).applyTeenTip(C496360JRv.LJIJJLI(R.string.__res_0x7f1157ff));
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getTeenMode ipc error, code=");
                    sb.append(i);
                    sb.append(", msg=");
                    sb.append(str);
                    BdpLogger.e("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void receiveFirstFrameEvent(int i) throws JSONException {
        if (this.hasReceiveFirstFrame) {
            firstFramePaintKeyEvent();
            return;
        }
        this.hasReceiveFirstFrame = true;
        getContextContentView().LIZ(i + 1);
        firstFramePaint();
    }

    @Override // X.InterfaceC482120Ioh
    public void miniAppDownloadInstallProgress(int i) {
        ((ExternalAccessService) getAppContext().getService(ExternalAccessService.class)).onLaunchProgress(i);
        updateProgressTv(0, i);
    }

    @Override // X.InterfaceC489530J1o
    public void onConfigurationChanged(Configuration configuration) {
        MiniGameLaunchViewService miniGameLaunchViewService = this.mMiniGameLaunchViewService;
        if (miniGameLaunchViewService != null) {
            miniGameLaunchViewService.onConfigurationChanged(configuration);
        }
        ((ScreenOrientationService) getAppContext().getService(ScreenOrientationService.class)).onScreenOrientationChanged();
    }

    public MiniGameActivityProxyHelper(C484670Iso c484670Iso) {
        super(c484670Iso);
        this.isFirstResume = true;
        this.mSnapshotLock = new Object();
        this.isCoverByTransparentActivity = false;
        this.mGameInterrupt = -1;
        this.mAdInterrupt = -1;
        this.isFirstFramePaint = false;
        this.hasReceiveFirstFrame = false;
        this.coldLaunchRouteId = "";
        this.isLaunched = false;
        this.exitGameTime = 0L;
        this.bubbleKey = "";
        this.proxyStatusListener = new C0J2D(this);
        this.mActivity = c484670Iso.getCurrentActivity();
        BdpLogger.d("MiniGameActivityProxyHelper", "MiniGameActivityProxyHelper ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$detectBlank$24(long j) {
        boolean z;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (BlankScreenUtil.LIZJ().LJII == 1) {
            z = true;
        } else {
            z = false;
        }
        Bitmap snapshot = getSnapshot(!z);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (snapshot == null) {
            return;
        }
        final C473820IbJ c473820IbJ = new C473820IbJ();
        c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
        BlankScreenUtil.LIZIZ(getAppContext(), snapshot, j, c473820IbJ).certain((ICertainCall<C473820IbJ, N>) new ICertainCall<C473820IbJ, Object>() { // from class: X.0Iba
            @Override // com.bytedance.bdp.appbase.chain.ICertainCall
            public final Object call(C473820IbJ c473820IbJ2, Throwable th, Flow flow) {
                String str;
                GameTimeline gameTimeline = (GameTimeline) this.LIZJ.getMiniAppContext().getService(GameTimeline.class);
                C473820IbJ c473820IbJ3 = c473820IbJ;
                if (c473820IbJ3.LIZJ || c473820IbJ3.LIZLLL) {
                    if (c473820IbJ3.LIZLLL) {
                        str = "partial_blank";
                    } else {
                        str = "blank";
                    }
                    ((GameTimeline) this.LIZJ.getMiniAppContext().getService(GameTimeline.class)).reportLastedDrawCall();
                    ((UsabilityReportService) this.LIZJ.getMiniAppContext().getService(UsabilityReportService.class)).collectAndReportMessages(str);
                    gameTimeline.blankDetection(jCurrentTimeMillis, c473820IbJ);
                }
                gameTimeline.runtimePerfEvent(gameTimeline.getCurRouteId(), "close");
                return null;
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$doOnCreateForUnity$5(Integer num) throws JSONException {
        BdpLogger.i("MiniGameActivityProxyHelper", "firstFramePaint");
        if (((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) {
            setGameInfoTask();
        }
        receiveFirstFrameEvent(num.intValue());
        return null;
    }

    private void notifyMinigameStatusChange(IAppInfo iAppInfo) throws JSONException {
        if (this.isFirstFramePaint) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("gameName", iAppInfo.getAppName());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min12", "nomin2stacha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String appId = iAppInfo.getAppId();
            BdpPool.execute(BdpTask.TaskType.IO, new RunnableC485730IuW(!this.isResume ? 1 : 0, appId, jSONObject));
        }
    }

    private void updateScreenOrientation(boolean z) {
        boolean z2;
        if (getActivity() == null) {
            return;
        }
        if (getActivity().getResources().getConfiguration().orientation == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z == z2) {
            return;
        }
        if (z) {
            C496360JRv.LJIJI(0, getActivity(), getMiniAppContext());
        } else {
            C496360JRv.LJIJI(1, getActivity(), getMiniAppContext());
        }
    }

    public void onJsCoreLoadSuccess(TimeMeter timeMeter) {
        LaunchThreadPool.getInst().execute(new ARunnableS150S0200000_11(this, timeMeter, 4));
        BdpPool.runOnMainQuickly(new ARunnableS347S0100000_11(this, 6));
        if (getAppContext().getAppInfo().isSCGame()) {
            return;
        }
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).postOnJsc("begin fps monitor task", new C0J2P(this));
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (isShowingVideoAd()) {
                C489540J1p.LIZ(this.mActivity, getAppContext());
            } else {
                BdpPool.postMain(1000L, new Runnable() { // from class: X.0J2l
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MiniGameActivityProxyHelper miniGameActivityProxyHelper = this.a;
                        C489540J1p.LIZ(miniGameActivityProxyHelper.mActivity, miniGameActivityProxyHelper.getAppContext());
                    }
                });
            }
        }
        this.mVolumeCtrlMgr.onWindowFocusChanged(z);
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onWindowFocusChanged(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkBaseLibVersionFail$19(Throwable th) {
        if ((th instanceof ErrorCodeEvent) && ((ErrorCodeEvent) th).errorCode == ErrorCode.JSCORE.LIB_VERSION_TOO_LOW) {
            Activity activity = getActivity();
            if (activity == null) {
                activity = C830730Wbc.LIZ.LIZ();
            }
            if (activity instanceof FragmentActivity) {
                try {
                    new CustomLoadFailedDialog(getAppContext(), getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f11581f), 1).show(((FragmentActivity) activity).getSupportFragmentManager(), "CustomLoadFailedDialog");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.mi.me.m.gam.dir.min12", "lambda$checkBaseLibVersionFail$19", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show CustomLoadFailedDialog error: ");
                    sb.append(th2.getMessage());
                    BdpLogger.e("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onJsCoreLoadSuccess$17(TimeMeter timeMeter) {
        BdpLogger.i("MiniGameActivityProxyHelper", "onLoadSuccess");
        ((MpTimeLineReporterService) getAppContext().getService(MpTimeLineReporterService.class)).addPoint("load_game_js_end");
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("JsTMGRuntime_StopLoadGameJs");
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).onMainJsLoaded();
        C482310Ip0.LJIILLIIL(getMiniAppContext(), "success", TimeMeter.stop(timeMeter), "");
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).setLoadState("rendering");
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).startRenderTime();
    }

    private void manualFlushMemory(Long l) {
        if (l != null) {
            try {
                ((PerformanceService) getAppContext().getService(PerformanceService.class)).manualFlushPerf(l.longValue());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.min12", "manualFlushMemory", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("report memory error:");
                sb.append(th.getMessage());
                BdpLogger.e("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onContinue(int i) {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterForeground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterForeground();
        ((PlayableMiniGameService) getMiniAppContext().getService(PlayableMiniGameService.class)).onGameContinue();
        doResume();
        MiniGameEventBridge.INSTANCE.onGameDoResume(getAppContext().getAppInfo().getAppId());
        ensureLiveService().onGameResumed(i);
    }

    @Override // com.bytedance.minigame.merge.app.minigame.basic.interrupt.IInterrupted
    public void onInterrupt(int i) {
        ((AudioService) getMiniAppContext().getService(AudioService.class)).onEnterBackground();
        ((GameRecordManager) getMiniAppContext().getService(GameRecordManager.class)).onEnterBackground();
        ((PlayableMiniGameService) getMiniAppContext().getService(PlayableMiniGameService.class)).onGameInterrupt();
        doPause();
        MiniGameEventBridge.INSTANCE.onGameDoPause(getAppContext().getAppInfo().getAppId());
        ensureLiveService().onGamePaused(i);
    }

    public void tryFinishApp(int i) {
        MiniGameEventBridge.INSTANCE.onGameExit(getAppContext().getAppInfo().getAppId());
        if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isLaunchWithFloatStyle() && getMiniAppContainerView() != null && !C0J1Y.LJ(i)) {
            BdpLogger.i("MiniGameActivityProxyHelper", "tryFinishApp isLaunchWithFloatStyle");
            getMiniAppContainerView().LJIIJ(i);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryFinishApp exitType: ");
            sb.append(i);
            BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
            realFinishApp(i, i);
        }
        BdpAppStatusListener bdpAppStatusListener = this.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppExit(i);
        }
    }

    public void updateEngineStatus(boolean z) {
        C0J2A c0j2a;
        if (getAppContext().getAppInfo().isSCGame()) {
            if (!((IUnityGameManagerService) getAppContext().getService(IUnityGameManagerService.class)).isNativeGame()) {
                ((IUnityMixService) getAppContext().getService(IUnityMixService.class)).updateEngineStatus(this.mGameAbility, z);
                return;
            }
            return;
        }
        if (getAppContext().getAppInfo().isCloudNormalGame() && (c0j2a = this.mGameAbility) != null) {
            if (z) {
                c0j2a.onResume();
                return;
            } else {
                c0j2a.onPause();
                return;
            }
        }
        try {
            TMGRuntime tMGRuntime = this.mTmgRuntime;
            if (tMGRuntime != null) {
                if (z) {
                    tMGRuntime.LJFF.resume();
                } else {
                    tMGRuntime.LJFF.pause();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.min12", "uengsta", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameActivityProxyHelper", "dora resume/pause exception", th);
        }
    }

    public Bitmap getSnapshot(boolean z) {
        long j;
        if (isUnityGame()) {
            if (((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).isFloatState()) {
                return null;
            }
            C0J2A c0j2a = this.mGameAbility;
            if (c0j2a != null) {
                return c0j2a.getSnapshot(z);
            }
        }
        if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).interceptLifecycle()) {
            j = 800;
        } else {
            j = 0;
        }
        if (((MiniAppStatusService) getAppContext().getService(MiniAppStatusService.class)).isFloatState()) {
            return null;
        }
        return getSnapshot(z, j);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onNewIntent(Intent intent) {
        boolean booleanExtra;
        super.onNewIntent(intent);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_onNewIntent");
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZ();
        if (getActivity() instanceof ActivityC489520J1n) {
            ActivityC489520J1n activityC489520J1n = (ActivityC489520J1n) getActivity();
            if (intent == null) {
                booleanExtra = false;
            } else {
                booleanExtra = intent.getBooleanExtra("MoveActivityToFrontSilent", false);
            }
            activityC489520J1n.overrideActivityInAnimation(booleanExtra, true);
        }
        Uri uri = (Uri) intent.getParcelableExtra("schema_entity");
        SafeBundle safeBundle = new SafeBundle((Bundle) intent.getParcelableExtra("mp_launch_extra"));
        if (safeBundle.getString("bdp_open_route_id", null) != null && uri != null) {
            SchemaInfo fromUriWithoutCheck = SchemaInfo.parseFromUriWithoutCheck(uri);
            if (fromUriWithoutCheck == null) {
                BdpLogger.e("MiniGameActivityProxyHelper", "onNewIntent fail schemaEntity is null");
                return;
            }
            if (AppContextManager.getAppContextByAppId(fromUriWithoutCheck.getAppId()) != getAppContext()) {
                BdpLogger.e("MiniGameActivityProxyHelper", "#onNewIntent(start up error null) get cache context error!");
                return;
            }
            if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                return;
            }
            if (((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).restartOnNewIntent(fromUriWithoutCheck, LaunchData.createLaunchData(false, safeBundle))) {
                onAppLaunch();
                getContextContentView().LJ();
                BdpLogger.i("MiniGameActivityProxyHelper", "check live on new intent");
                if (!((IGameLiveServiceV2) getMiniAppContext().getService(IGameLiveServiceV2.class)).shouldUseNewGameLiveService()) {
                    ensureLiveService().onTimeToCheckLive(3);
                }
            }
            C0J2A c0j2a = this.mGameAbility;
            if (c0j2a != null) {
                c0j2a.onNewIntent(intent);
                return;
            }
            return;
        }
        BdpLogger.e("MiniGameActivityProxyHelper", "onNewIntent fail, intent == ", intent);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoSuccess(IAppInfo iAppInfo) {
        super.requestAppInfoSuccess(iAppInfo);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_requestAppInfoSuccess");
        if (isVConsoleSwitchOn()) {
            PerformanceService performanceService = (PerformanceService) getMiniAppContext().getService(PerformanceService.class);
            performanceService.cancelReportPerformance();
            performanceService.setReportPerformance(true);
            performanceService.setMinimumInterval(1000L);
            performanceService.startReportPerformance();
        }
        updateScreenOrientation(iAppInfo.isLandScape());
        ((MoreGameManager) getMiniAppContext().getService(MoreGameManager.class)).initOnMetaReady();
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
        ((MiniGameAutoJumpService) getMiniAppContext().getService(MiniGameAutoJumpService.class)).tryAutoJump();
        if (iAppInfo.getMetaInfo() != null) {
            this.proxyStatusListener.onMetaReady(iAppInfo.getMetaInfo().getOriginData());
        }
    }

    private void statShowFirstPageEvent(SchemaInfo schemaInfo) {
        ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).stopRenderTime();
        TimeMeter.stop(this.mLoadStartTime);
        if (this.mHasActivityStoped) {
            C482310Ip0.LJJIJL(getAppContext(), "success", 0L, "");
            C482310Ip0.LJJIII(getMiniAppContext(), 0L, 0L, 0L, this.mHasActivityStoped, this.mIsActivityRecreate, false, 0L, 0L);
        } else {
            ((LoadStateManager) getMiniAppContext().getService(LoadStateManager.class)).reportRenderTime("success", "");
            C482310Ip0.LJJIII(getMiniAppContext(), TimeMeter.stop(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.stop(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        }
        this.mLaunchDuration = this.mLoadingViewShowTimes.LIZ();
        FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class);
        if (!feedDirectPlayCardService.launchFromFeedDirectPlay() || feedDirectPlayCardService.isRestartWithActivity()) {
            C482310Ip0.LJJ(getMiniAppContext(), this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        }
        ((LoadStateManager) getAppContext().getService(LoadStateManager.class)).isDomready = true;
        C482310Ip0.LJJIFFI(getAppContext(), schemaInfo, TimeMeter.nowAfterStart(this.mLoadStartTime), this.mLaunchProfileTime.LIZ(), TimeMeter.nowAfterStart(this.mEntranceClickTimeMeter), this.mHasActivityStoped, this.mIsActivityRecreate);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_preload_result", "success", this.mLaunchDuration, this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        ((FavoriteService) getMiniAppContext().getService(FavoriteService.class)).refreshFavoriteList(true);
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).flushCodeCache();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statShowFirstPageEvent: realLaunchTimeCost: ");
        sb.append(this.mLaunchDuration);
        sb.append(" prepareCost: ");
        sb.append(this.mPreparePluginCost);
        sb.append(" isPluginReady: ");
        sb.append(this.mPluginReadyBeforeOpen);
        sb.append(" launchCost: ");
        sb.append(this.mLaunchCost);
        BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
    }

    public static /* synthetic */ long access$814(MiniGameActivityProxyHelper miniGameActivityProxyHelper, long j) {
        long j2 = miniGameActivityProxyHelper.mForegroundTime + j;
        miniGameActivityProxyHelper.mForegroundTime = j2;
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$doOnCreateForUnity$4(Throwable th, TimeMeter timeMeter) throws NumberFormatException {
        onJsCoreLoadFail(th, timeMeter);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerCouponLynx$12(String str, JSONObject jSONObject) {
        BdpPool.postLogic(500L, new ARunnableS347S0100000_11(this, 7));
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public Boolean onKeyUp(int i, KeyEvent keyEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            return c0j2a.onKeyUp(i, keyEvent);
        }
        return null;
    }

    @Override // X.C0J3W
    public void onWindowSizeChange(int i, int i2) {
        ((JscCoreService) getMiniAppContext().getService(JscCoreService.class)).sendOnWindowResize();
    }

    private void checkMetaAndLaunch(final SchemaInfo schemaInfo, final LaunchData launchData) {
        Chain<MiniAppFileDao> chainWaitMetaResult = ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).waitMetaResult();
        if (chainWaitMetaResult != null) {
            chainWaitMetaResult.map(new ICnCall() { // from class: X.0J2w
                @Override // com.bytedance.bdp.appbase.chain.ICnCall
                public final Object call(Object obj, Flow flow) {
                    return this.LIZ.lambda$checkMetaAndLaunch$1(schemaInfo, launchData, (MiniAppFileDao) obj, flow);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$onKeyDown$27(int i, KeyEvent keyEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null && !c0j2a.onKeyDownInner(i, keyEvent)) {
            return Boolean.valueOf(onKeyDownInternal(i, keyEvent));
        }
        return Boolean.TRUE;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext) {
        if (this.mGameAbility != null) {
            return ((IUnityMixService) getMiniAppContext().getService(IUnityMixService.class)).startActivity(intent);
        }
        return false;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC482120Ioh
    public void requestAppInfoFail(ErrorCode errorCode, String str) {
        super.requestAppInfoFail(errorCode, str);
        ((AnnouncementService) getAppContext().getService(AnnouncementService.class)).loadAncInfo();
    }

    private void doOnCreateForUnity(final SchemaInfo schemaInfo, final LaunchData launchData) {
        addGameStuckDetector();
        final IUnityMixService iUnityMixService = (IUnityMixService) getMiniAppContext().getService(IUnityMixService.class);
        this.mUnityMixService = iUnityMixService;
        iUnityMixService.registerUnityService(this.mGameAbility, new AObjectS493S0100000_11(this, 2));
        ((PkgSources) getMiniAppContext().getService(PkgSources.class)).loadMiniGameFileDao().map(new ICnCall() { // from class: X.0J2t
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                return this.LIZ.lambda$doOnCreateForUnity$7(iUnityMixService, launchData, schemaInfo, (MiniAppFileDao) obj, flow);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Boolean lambda$onKeyDown$26(int i, KeyEvent keyEvent) {
        if (System.currentTimeMillis() - this.exitGameTime > 2000) {
            ToastManager.getGlobalInstance().showToast(getMiniAppContext().a, "再按一次退出程序");
            this.exitGameTime = System.currentTimeMillis();
            this.mGameAbility.onKeyDownInner(i, keyEvent);
        } else {
            onBackPressed();
        }
        return Boolean.TRUE;
    }

    private boolean onKeyDownInternal(int i, KeyEvent keyEvent) {
        boolean z = false;
        if (isShowingVideoAd()) {
            return false;
        }
        if (i == 24 || i == 25) {
            FeedDirectPlayCardService feedDirectPlayCardService = (FeedDirectPlayCardService) getMiniAppContext().getService(FeedDirectPlayCardService.class);
            if (feedDirectPlayCardService.launchFromFeedDirectPlay()) {
                feedDirectPlayCardService.setGameMuteMode(false);
                feedDirectPlayCardService.setGameAudioPause(false);
            }
            VolumeCtrlManager volumeCtrlManager = this.mVolumeCtrlMgr;
            if (volumeCtrlManager != null) {
                if (i == 24) {
                    z = true;
                }
                return volumeCtrlManager.onVolumeKeyDown(z);
            }
        }
        return false;
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public boolean onKeyDown(final int i, final KeyEvent keyEvent) {
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            if (i == 4) {
                IUnityMixService iUnityMixService = this.mUnityMixService;
                if (iUnityMixService != null && iUnityMixService.consumerBackPress()) {
                    return true;
                }
                return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.0J33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.a.lambda$onKeyDown$28(i, keyEvent, (CallScope) obj);
                    }
                })).booleanValue();
            }
            if (c0j2a.onKeyDownInner(i, keyEvent) || onKeyDownInternal(i, keyEvent)) {
                return true;
            }
            return false;
        }
        return onKeyDownInternal(i, keyEvent);
    }

    private Bitmap getSnapshot(boolean z, long j) {
        TMGRuntime tMGRuntime = this.mTmgRuntime;
        if (tMGRuntime == null) {
            return null;
        }
        final IMglGameEngineAbility iMglGameEngineAbility = tMGRuntime.LJFF;
        synchronized (this.mSnapshotLock) {
            Bitmap bitmap = this.mCachedSnapshotBitmap;
            if (bitmap != null && z) {
                return bitmap.copy(bitmap.getConfig(), true);
            }
            if (!this.isGeneratingSnapshot) {
                this.isGeneratingSnapshot = true;
                iMglGameEngineAbility.post(new Runnable() { // from class: X.0J2H
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Bitmap bitmapScreenshot;
                        try {
                            if (Build.VERSION.SDK_INT >= 26) {
                                bitmapScreenshot = iMglGameEngineAbility.screenshot(0);
                            } else {
                                bitmapScreenshot = iMglGameEngineAbility.screenshot(1);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.MiniGameActivityProxyHelper$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("MiniGameActivityProxyHelper", "getSnapshot", th);
                            bitmapScreenshot = null;
                        }
                        synchronized (this.b.mSnapshotLock) {
                            MiniGameActivityProxyHelper miniGameActivityProxyHelper = this.b;
                            miniGameActivityProxyHelper.mCachedSnapshotBitmap = bitmapScreenshot;
                            miniGameActivityProxyHelper.isGeneratingSnapshot = false;
                            miniGameActivityProxyHelper.mSnapshotLock.notifyAll();
                        }
                    }
                });
            }
            try {
                this.mSnapshotLock.wait(j);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min12", "gsn", "java/lang/InterruptedException", ProfileManager.VERSION);
                BdpLogger.e("MiniGameActivityProxyHelper", "getSnapshot", e);
            }
            Bitmap bitmap2 = this.mCachedSnapshotBitmap;
            if (bitmap2 == null) {
                return null;
            }
            return bitmap2.copy(bitmap2.getConfig(), true);
        }
    }

    public void startLaunch(SchemaInfo schemaInfo, LaunchData launchData) {
        if (this.isLaunched) {
            if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay()) {
                FragmentActivity activity = getActivity();
                if (activity instanceof ActivityC489520J1n) {
                    ActivityC489520J1n activityC489520J1n = (ActivityC489520J1n) activity;
                    activityC489520J1n.X3(true);
                    ((KeyBoardHeightService) getAppContext().getService(KeyBoardHeightService.class)).bind(activityC489520J1n);
                    return;
                }
                return;
            }
            return;
        }
        this.isLaunched = true;
        BdpLogger.i("MiniGameActivityProxyHelper", "#startLaunch (onCreate)");
        onCreate(schemaInfo, launchData);
    }

    public void onJsCoreLoadFail(Throwable th, TimeMeter timeMeter) throws NumberFormatException {
        ErrorCodeEvent errorCodeEvent;
        int i;
        C482310Ip0.LJJIIJ(getAppContext());
        C482310Ip0.LJIILLIIL(getMiniAppContext(), "fail", TimeMeter.stop(timeMeter), Log.getStackTraceString(th));
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logError("JsTMGRuntime_loadGameJsError", Log.getStackTraceString(th));
        if (th instanceof ErrorCodeEvent) {
            errorCodeEvent = (ErrorCodeEvent) th;
        } else {
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "game startup error", th, null);
        }
        try {
            i = Integer.parseInt(errorCodeEvent.errorCode.getCode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.min12", "onJsCoreLoadFail", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onJsCoreLoadFail parseInt error_code ex: ");
            sb.append(e.getMessage());
            BdpLogger.e("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
            i = -1;
        }
        ((GameTimeline) getAppContext().getService(GameTimeline.class)).loadFailed(this.coldLaunchRouteId, errorCodeEvent.toFailedType(LoadFailedType.JscFailed.INSTANCE), Log.getStackTraceString(errorCodeEvent), i);
        ((ExternalAccessService) getAppContext().getService(ExternalAccessService.class)).onLaunchError(i, errorCodeEvent.detailMsg);
        C481550Inm.LIZIZ(getAppContext(), errorCodeEvent.errorCode.getCode());
        JSONObject jSONObjectLIZ = C472780IZd.LIZ("mgl_opt_block_alog_ab");
        if (jSONObjectLIZ != null && jSONObjectLIZ.optBoolean("enable", false)) {
            BlockALog.unblock();
        }
        checkBaseLibVersionFail(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: launchInternal, reason: merged with bridge method [inline-methods] */
    public void lambda$checkMetaAndLaunch$0(SchemaInfo schemaInfo, LaunchData launchData) {
        SurfaceView surfaceViewLJIIIIZZ;
        FrameLayout.LayoutParams layoutParams;
        View view;
        FrameLayout.LayoutParams layoutParams2;
        try {
            if (((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).launchFromFeedDirectPlay() || ((MiniGameLiveCastService) getAppContext().getService(MiniGameLiveCastService.class)).isLiveAnchor()) {
                ((FeedDirectPlayCardService) getAppContext().getService(FeedDirectPlayCardService.class)).getFeedGameEngineService().setMetaReady();
            }
            this.mTmgRuntime = (TMGRuntime) ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.gam.dir.min12", "launchInternal", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameActivityProxyHelper", "loadJsRuntime error", th);
            FragmentActivity fragmentActivity = this.mActivity;
            if (fragmentActivity != null) {
                if (fragmentActivity instanceof ActivityC489520J1n) {
                    ((ActivityC489520J1n) fragmentActivity).d = true;
                }
                fragmentActivity.finish();
            }
        }
        if (this.mTmgRuntime == null) {
            FragmentActivity fragmentActivity2 = this.mActivity;
            if (fragmentActivity2 != null) {
                if (fragmentActivity2 instanceof ActivityC489520J1n) {
                    ((ActivityC489520J1n) fragmentActivity2).d = true;
                }
                fragmentActivity2.finish();
                return;
            }
            return;
        }
        boolean zIsUnityGame = isUnityGame();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUnityGame: ");
        sb.append(zIsUnityGame);
        BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
        if (zIsUnityGame) {
            doOnCreateForUnity(schemaInfo, launchData);
            return;
        }
        if (getAppContext().getAppInfo().isCloudNormalGame()) {
            MiniGameCloudAbilityV2 miniGameCloudAbilityV2 = new MiniGameCloudAbilityV2(getAppContext(), new C0J3R(this));
            this.mGameAbility = miniGameCloudAbilityV2;
            miniGameCloudAbilityV2.onCreate(schemaInfo, launchData);
            return;
        }
        initDoraPlatform();
        final MiniGameView contextContentView = getContextContentView();
        contextContentView.getClass();
        try {
            JsRuntime orThrow = ((JsRuntimeService) contextContentView.a.getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow();
            Intrinsics.checkNotNull(orThrow, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
            contextContentView.u = (TMGRuntime) orThrow;
            BdpLogger.d("MiniGameView", "mgl--- initGameView start");
            TMGRuntime tMGRuntime = contextContentView.u;
            if (tMGRuntime != null) {
                surfaceViewLJIIIIZZ = tMGRuntime.LJIIIIZZ();
            } else {
                surfaceViewLJIIIIZZ = null;
            }
            TMGRuntime tMGRuntime2 = contextContentView.u;
            if (tMGRuntime2 != null) {
                tMGRuntime2.LJII(contextContentView.a);
            }
            TMGRuntime tMGRuntime3 = contextContentView.u;
            if (tMGRuntime3 != null && (layoutParams2 = tMGRuntime3.LJII) != null && surfaceViewLJIIIIZZ != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceViewLJIIIIZZ, layoutParams2);
            }
            C496360JRv.LJIIZILJ(surfaceViewLJIIIIZZ);
            contextContentView.getRootLayout().addView(surfaceViewLJIIIIZZ, 0);
            View view2 = new View(contextContentView.a.getApplicationContext());
            view2.setBackgroundColor(android.R.attr.cacheColorHint);
            contextContentView.getRootLayout().addView(view2, 1, new FrameLayout.LayoutParams(-1, -1));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ATListenerS619S0100000_11(contextContentView, 1));
            View view3 = new View(contextContentView.a.getApplicationContext());
            contextContentView.d = view3;
            view3.setVisibility(4);
            TMGRuntime tMGRuntime4 = contextContentView.u;
            if (tMGRuntime4 != null && (layoutParams = tMGRuntime4.LJII) != null && (view = contextContentView.d) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            contextContentView.getRootLayout().addView(contextContentView.d, 2);
            contextContentView.f = contextContentView.LIZ(3);
            BdpLogger.i("MiniGameView", "mgl--- initGameView end");
            TMGRuntime tMGRuntime5 = contextContentView.u;
            if (tMGRuntime5 != null) {
                Chain<Object> chainCreate = Chain.Companion.create();
                chainCreate.postOnMain();
                chainCreate.waitIfAbsent(tMGRuntime5.LJIJ).map((ICnCall<N, N>) new ICnCall() { // from class: X.0J1l
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(Object obj, Flow flow) {
                        if (((Boolean) obj).booleanValue()) {
                            MiniGameView miniGameView = contextContentView;
                            if (miniGameView.h == null) {
                                miniGameView.h = new RemoteDebugStatusView(contextContentView.getAppContext());
                            }
                            RemoteDebugStatusView remoteDebugStatusView = contextContentView.h;
                            if (remoteDebugStatusView == null || remoteDebugStatusView.getParent() == null) {
                                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                                layoutParams3.gravity = 8388611;
                                layoutParams3.topMargin = LivePhotoEditExperiments.DEFAULT;
                                contextContentView.getRootLayout().addView(contextContentView.h, layoutParams3);
                                return null;
                            }
                        }
                        return null;
                    }
                }).start();
            }
            BdpLogger.d("MiniGameView", "mgl--- executeGameApp start");
            ((MiniGameViewService) contextContentView.a.getService(MiniGameViewService.class)).getMiniGameActivityProxy().executeGameApp();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.gam.dir.min76", "initMiniGameView", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniGameView", "loadJsRuntime error", th2);
        }
        initGameLiveStreamService();
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        super.onCreate(schemaInfo, launchData);
        ((BdpGameAccountService) BdpManager.getInst().getService(BdpGameAccountService.class)).updateCurUser(getMiniAppContext().e.getAppId());
        String absolutePath = MglStorageUtils.getCtxFilesDir(getAppContext().getApplicationContext(), null).getAbsolutePath();
        String str = File.separator;
        if (!absolutePath.endsWith(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append(str);
            absolutePath = StringBuilderCache.release(sb);
        }
        PluginLoader.setFilePath(absolutePath);
        PluginLogger.setHostTag("AppbrandConstant");
        PluginLogger.setBdpAppContext(getAppContext());
        this.mAnimation = schemaInfo.getAnimation();
        this.bubbleKey = schemaInfo.getBubbleKey();
        this.mHostStatusListener = MiniAppStatusListenerManager.INSTANCE.createIpcStatusListener(schemaInfo.getAppId());
        this.coldLaunchRouteId = launchData.routeId;
        this.proxyStatusListener.onCustomEvent("key_app_on_launch_start", null);
        ((TimeLogger) getMiniAppContext().getService(TimeLogger.class)).logTimeDuration("MiniGameActivityProxyHelper_onCreate");
        if (getActivity() instanceof ActivityC489520J1n) {
            ((ActivityC489520J1n) getActivity()).overrideActivityInAnimation(false, false);
        }
        this.mVolumeCtrlMgr = new VolumeCtrlManager();
        ((MiniAppStatusService) getMiniAppContext().getService(MiniAppStatusService.class)).setVolumeCtrlInterface(this);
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
        EventHelper.reportSessionLaunch(schemaInfo, 2033, hostInfo.getPluginVersion());
        EventHelper.reportSessionLaunch(schemaInfo, 306228, hostInfo.getPluginVersion());
        C473260IaP c473260IaP = new C473260IaP("mp_load_start", getMiniAppContext(), schemaInfo, null);
        c473260IaP.LIZ.kv("mgl_load_view_state", Integer.valueOf(((PreloadManager) getAppContext().getService(PreloadManager.class)).getLoadViewState()));
        c473260IaP.LIZ.kv("plugin_ready_before_prepare", Boolean.valueOf(this.mPluginReadyBeforeOpen));
        c473260IaP.LIZ();
        getContextContentView().LJFF();
        ((PreloadManager) getMiniAppContext().getService(PreloadManager.class)).cleanPreloadPage();
        this.mGameInterrupt = ((GameInterruptService) getMiniAppContext().getService(GameInterruptService.class)).push(this, this.mGameInterrupt);
        ((LaunchScheduler) getMiniAppContext().getService(LaunchScheduler.class)).bindView(this, this.proxyStatusListener);
        addMiniApkLaunchEvent(schemaInfo, "mp_miniapk_mp_show", "success", this.mPluginReadyBeforeOpen, this.mPreparePluginCost, this.mLaunchCost);
        if (this.mActivity != null) {
            requestAudioFocus();
        }
        checkMetaAndLaunch(schemaInfo, launchData);
    }

    @Override // X.C0JSZ
    public void onKeyboardHeightChanged(int i, int i2) {
        boolean z;
        C489910J3a c489910J3a;
        FrameLayout.LayoutParams layoutParams;
        final MiniGameView contextContentView = getContextContentView();
        contextContentView.getClass();
        boolean zLJIILIIL = C496360JRv.LJIILIIL(i);
        if (contextContentView.a.getCurrentActivity() != null) {
            i += C496360JRv.LIZLLL(contextContentView.a.getCurrentActivity());
        }
        BdpLogger.i("MiniGameView", "onKeyboardStateChanged , ", "active:", Boolean.valueOf(zLJIILIIL), Integer.valueOf(i));
        ContextService service = contextContentView.a.getService(GameHealthService.class);
        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.minigame.merge.miniapp.game.health.AntiAddictionMgr");
        if (!((AntiAddictionMgr) service).onKeyboardChanged(zLJIILIIL, i) && !((DebugWebViewControl) contextContentView.a.getService(DebugWebViewControl.class)).changeVConsoleBtnVisibility(zLJIILIIL)) {
            if (contextContentView.q == zLJIILIIL && contextContentView.r == i) {
                BdpLogger.d("MiniGameView", "keyboard state not change!!");
                return;
            }
            contextContentView.q = zLJIILIIL;
            contextContentView.r = i;
            C489910J3a c489910J3a2 = contextContentView.c;
            if (c489910J3a2 != null && c489910J3a2.d) {
                z = true;
            } else {
                z = false;
            }
            EditText editText = null;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (z) {
                BdpLogger.d("MiniGameView", "showKeyboardInputView ", Integer.valueOf(i));
                C489910J3a c489910J3a3 = contextContentView.c;
                if (c489910J3a3 != null) {
                    layoutParams2 = c489910J3a3.getLayoutParams();
                }
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.width = C496360JRv.LJIIIIZZ(contextContentView.a.getApplicationContext());
                    layoutParams.bottomMargin = i;
                    C489910J3a c489910J3a4 = contextContentView.c;
                    if (c489910J3a4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c489910J3a4, layoutParams);
                    }
                }
                C489910J3a c489910J3a5 = contextContentView.c;
                if (c489910J3a5 != null && !c489910J3a5.a.hasFocus()) {
                    c489910J3a5.a.requestFocus();
                }
                C489910J3a c489910J3a6 = contextContentView.c;
                if (c489910J3a6 != null) {
                    c489910J3a6.setVisibility(0);
                }
                if (!contextContentView.q || contextContentView.r == 0 || (c489910J3a = contextContentView.c) == null) {
                    return;
                }
                c489910J3a.d = false;
                return;
            }
            if (zLJIILIIL) {
                return;
            }
            if (!contextContentView.v && (c489910J3a2 == null || c489910J3a2.getVisibility() != 8)) {
                contextContentView.v = true;
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setFillBefore(true);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.minigame.merge.miniapp.game.directplay.MiniGameView$hideKeyboardInputViewWithAnimation$1
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        BdpPool.runOnMain(new ALambdaS842S0100000_11(contextContentView, 400));
                    }
                });
                C489910J3a c489910J3a7 = contextContentView.c;
                if (c489910J3a7 != null) {
                    c489910J3a7.startAnimation(alphaAnimation);
                }
            }
            C489910J3a c489910J3a8 = contextContentView.c;
            if (c489910J3a8 != null) {
                editText = c489910J3a8.a;
            }
            C496460JSf.LIZIZ(editText, contextContentView.a.getApplicationContext());
            C489540J1p.LIZ(contextContentView.a.getCurrentActivity(), contextContentView.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void realFinishApp(int r21, int r22) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper.realFinishApp(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseFeedVideo$13(int i, String str, Long l) {
        manualFlushMemory(l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseFeedVideo$14(int i, String str, Long l) {
        manualFlushMemory(l);
    }

    @Override // X.AbstractC484000Irj, X.InterfaceC489530J1o
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ CallResult lambda$onKeyDown$28(int i, KeyEvent keyEvent, CallScope callScope) {
        callScope.on(2, new AObjectS45S0201000_11(this, i, keyEvent, 0));
        return callScope.onDefault(new AObjectS45S0201000_11(this, i, keyEvent, 1));
    }

    @Override // X.InterfaceC489530J1o
    public boolean onActivityResult(int i, int i2, Intent intent) {
        BdpLogger.d("MiniGameActivityProxyHelper", "onActivityResult", Integer.valueOf(i), Integer.valueOf(i));
        if (i == 14) {
            this.isCoverByTransparentActivity = false;
        }
        BdpLogger.logOrToast("MiniGameActivityProxyHelper", "please use BdpActivityResultRequest.startForResult()");
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a == null) {
            return false;
        }
        return c0j2a.onActivityResult(i, i2, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$checkMetaAndLaunch$1(SchemaInfo schemaInfo, LaunchData launchData, MiniAppFileDao miniAppFileDao, Flow flow) {
        BdpPool.runOnMain(new ARunnableS78S0300000_11(this, schemaInfo, launchData, 1));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$executeGameApp$16(TimeMeter timeMeter, Throwable th, Throwable th2, Flow flow) throws NumberFormatException {
        if (th2 != null) {
            th = th2;
        } else if (th == null) {
            miniAppDownloadInstallProgress(95);
            onJsCoreLoadSuccess(timeMeter);
            return null;
        }
        miniAppDownloadInstallProgress(90);
        onJsCoreLoadFail(th, timeMeter);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$doOnCreateForUnity$7(IUnityMixService iUnityMixService, LaunchData launchData, SchemaInfo schemaInfo, MiniAppFileDao miniAppFileDao, Flow flow) {
        this.mGameAbility = iUnityMixService.createUnityGameAbility(miniAppFileDao, launchData, schemaInfo, new C485550IuE(this), new AObjectS302S0100000_11(this, 4), new AObjectS736S0100000_11(this, 2), new AObjectS302S0100000_11(this, 5));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mGameAbility onCreate:");
        sb.append(this.mGameAbility);
        BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
        C0J2A c0j2a = this.mGameAbility;
        if (c0j2a != null) {
            c0j2a.onCreate(schemaInfo, launchData);
            return null;
        }
        return null;
    }

    private void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, boolean z, long j, long j2) {
        addMiniApkLaunchEvent(schemaInfo, str, str2, 0L, z, j, j2);
    }

    private void addMiniApkLaunchEvent(SchemaInfo schemaInfo, String str, String str2, long j, boolean z, long j2, long j3) {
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
