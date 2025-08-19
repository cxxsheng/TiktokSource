package com.tt.miniapp.component.nativeview.bgplay.video;

import X.C0XNL;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.component.nativeview.bgplay.BackgroundPlayService;
import com.tt.miniapp.component.nativeview.bgplay.SystemEventCapture;
import com.tt.miniapp.component.nativeview.bgplay.view.BgPlayFloatLayout;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.controller.NormalController;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.util.VideoUtils;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class VideoBgPlayWindow {
    public static final Companion Companion = new Companion();
    public BgPlayFloatLayout floatRoot;
    public final Handler handler;
    public volatile boolean mIsBgFloatWindowShowing;
    public volatile boolean mIsBgPlayStarted;
    public volatile boolean mIsBgVideoPlaying;
    public final BdpAppContext miniAppContext;
    public VideoViewStateRecord preVideoViewStateRecord;
    public final Runnable startBgPlayRunnable;
    public final Lazy videoBgPlayControlPlugin$delegate;
    public final Lazy videoBgPlaySystemEventListener$delegate;
    public ViewGroup videoContainer;
    public final NativeVideoView videoView;
    public FrameLayout waterMarkFrame;
    public ViewGroup waterMarkParent;
    public View waterMarkView;

    public static final class Companion {
    }

    /* renamed from: com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow_-971048526_android_view_WindowManager_removeView, reason: not valid java name */
    public static void m1054x2e9987bb(WindowManager windowManager, View view) {
        WindowViewHook.onWindowViewRemoved(new Object[]{view});
        windowManager.removeView(view);
    }

    public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow_1966096774_android_view_WindowManager_addView(WindowManager windowManager, View view, ViewGroup.LayoutParams layoutParams) {
        WindowViewHook.onWindowViewAdded(new Object[]{view, layoutParams});
        windowManager.addView(view, layoutParams);
    }

    public void beforeAddToFloatWindow() {
    }

    public final void onVideoBgPlayPause() {
        this.mIsBgVideoPlaying = false;
    }

    public final BgPlayFloatLayout getFloatRoot() {
        return this.floatRoot;
    }

    public final BgPlayFloatLayout getFloatViewRoot() {
        return this.floatRoot;
    }

    public final Handler getHandler() {
        return this.handler;
    }

    public final boolean getMIsBgFloatWindowShowing() {
        return this.mIsBgFloatWindowShowing;
    }

    public final boolean getMIsBgPlayStarted() {
        return this.mIsBgPlayStarted;
    }

    public final BdpAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    public final ViewGroup getVideoContainer() {
        return this.videoContainer;
    }

    public final boolean isVideoBgPlayShowing() {
        return this.mIsBgFloatWindowShowing;
    }

    public final boolean isVideoBgPlaying() {
        return this.mIsBgVideoPlaying;
    }

    public final void onVideoBgPlayStart() {
        monitorVideoBgPlay(0);
    }

    private final VideoBgPlayControlPlugin getVideoBgPlayControlPlugin() {
        return (VideoBgPlayControlPlugin) this.videoBgPlayControlPlugin$delegate.getValue();
    }

    private final VideoPlaySystemEventListener getVideoBgPlaySystemEventListener() {
        return (VideoPlaySystemEventListener) this.videoBgPlaySystemEventListener$delegate.getValue();
    }

    private final void unListenScreenEvent() {
        SystemEventCapture.INSTANCE.removeSystemEventListener(getVideoBgPlaySystemEventListener());
    }

    public final void listenScreenEvent() {
        SystemEventCapture.INSTANCE.addSystemEventListener(getVideoBgPlaySystemEventListener());
    }

    public final void onVideoBgPlaying() {
        this.mIsBgVideoPlaying = true;
        this.videoView.resetVideoPlayingBeforePause();
    }

    public final synchronized void release() {
        this.mIsBgFloatWindowShowing = false;
        this.mIsBgVideoPlaying = false;
        this.mIsBgPlayStarted = false;
    }

    private final WindowManager getWindowManager() {
        Object systemService = this.miniAppContext.getApplicationContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        return (WindowManager) systemService;
    }

    public final boolean isPlayWindowAttached() {
        BgPlayFloatLayout bgPlayFloatLayout = this.floatRoot;
        if (bgPlayFloatLayout != null) {
            Intrinsics.checkNotNull(bgPlayFloatLayout);
            if (bgPlayFloatLayout.isAttachedToWindow()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void removeWaterMark() {
        if (this.waterMarkView != null) {
            FrameLayout frameLayout = this.waterMarkFrame;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            ViewGroup viewGroup = this.waterMarkParent;
            if (viewGroup != null) {
                viewGroup.addView(this.waterMarkView);
            }
            this.waterMarkView = null;
            this.waterMarkParent = null;
        }
    }

    public void recordVideoViewState() {
        this.preVideoViewStateRecord = new VideoViewStateRecord(this.videoView.getParentView().indexOfChild(this.videoView), this.videoView.getLayoutParams(), this.videoView.getParentView(), this.videoView.isPlayFullScreen(), this.videoView.getVideoModel().controls);
    }

    private final synchronized void stopVideoView() {
        boolean viewControlsShow = true;
        if (!this.mIsBgPlayStarted) {
            BdpLogger.i("video_BgPlay", "bg play runnable not execute,not need stop");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "stop video bg play ... ");
        }
        this.videoView.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_BG_PLAY_CLOSE);
        this.videoView.removeVideoPlugin(getVideoBgPlayControlPlugin());
        NativeVideoView nativeVideoView = this.videoView;
        VideoViewStateRecord videoViewStateRecord = this.preVideoViewStateRecord;
        if (videoViewStateRecord != null) {
            viewControlsShow = videoViewStateRecord.getViewControlsShow();
        }
        nativeVideoView.updateControlShowState(viewControlsShow);
        this.videoView.unSetRoundRect();
    }

    public synchronized void hide() {
        long j;
        if (!this.mIsBgFloatWindowShowing) {
            BdpLogger.e("video_BgPlay", "float window not showing,bad case");
            this.videoView.releaseBgPlay();
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "hide");
        }
        QmiHandler.removeCallbacksAndMessages2(this.handler, null);
        if (!isPlayWindowAttached()) {
            BdpLogger.i("video_BgPlay", "current play window not attached,wait 50ms");
            j = 50;
        } else {
            j = 0;
        }
        this.handler.postDelayed(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow.hide.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z = false;
                if (!VideoBgPlayWindow.this.isPlayWindowAttached()) {
                    BdpLogger.e("video_BgPlay", "current play window still not attached,bad case");
                    VideoBgPlayWindow.this.videoView.releaseBgPlay();
                    return;
                }
                VideoBgPlayWindow videoBgPlayWindow = VideoBgPlayWindow.this;
                if (videoBgPlayWindow.videoView.isPlaying() || !VideoBgPlayWindow.this.getMIsBgPlayStarted()) {
                    z = true;
                }
                videoBgPlayWindow.removeFromFloatWindow(z);
                VideoBgPlayWindow.this.videoView.onEvent(new VideoEvents.OnVideoLeaveBackground());
            }
        }, j);
    }

    public final void moveMiniAppForegroundByActivity() throws PendingIntent.CanceledException {
        Activity viewAttachedActivity;
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity;
        Application applicationContext = this.miniAppContext.getApplicationContext();
        if (this.miniAppContext.getCurrentActivity() != null) {
            viewAttachedActivity = this.miniAppContext.getCurrentActivity();
        } else {
            viewAttachedActivity = VideoUtils.getViewAttachedActivity(this.videoView);
        }
        if (viewAttachedActivity == null) {
            BdpLogger.i("video_BgPlay", "call moveMiniAppForegroundByActivity failed, currentActivity = null.");
            hide();
            return;
        }
        Intent intent = new Intent(this.miniAppContext.getApplicationContext(), viewAttachedActivity.getClass());
        intent.addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 34) {
            pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(applicationContext, 0, intent, 201326592, ActivityOptions.makeBasic().setPendingIntentCreatorBackgroundActivityStartMode(1).toBundle());
        } else {
            pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(applicationContext, 0, intent, 201326592);
        }
        try {
            pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity.send();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.vi.vid96", "movmiappfor3bac", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("video_BgPlay", e);
        }
    }

    public final synchronized void playVideoView() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "start video bg play ... ");
        }
        this.mIsBgPlayStarted = true;
        this.videoView.onEvent(new VideoEvents.OnVideoEnterBackground());
        this.videoView.updateControlShowState(false);
        this.videoView.addVideoPlugin(getVideoBgPlayControlPlugin());
        this.videoView.setRoundRect(UIUtils.dip2Px(this.miniAppContext.getApplicationContext(), 12.0f));
        this.videoView.startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_FLOAT_WINDOW);
    }

    public final void setFloatRoot(BgPlayFloatLayout bgPlayFloatLayout) {
        this.floatRoot = bgPlayFloatLayout;
    }

    public final void setMIsBgFloatWindowShowing(boolean z) {
        this.mIsBgFloatWindowShowing = z;
    }

    public final void setMIsBgPlayStarted(boolean z) {
        this.mIsBgPlayStarted = z;
    }

    public final void setVideoContainer(ViewGroup viewGroup) {
        this.videoContainer = viewGroup;
    }

    private final void monitorVideoBgPlay(final int i) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow.monitorVideoBgPlay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AppBrandMonitor.statusRate(VideoBgPlayWindow.this.getMiniAppContext(), null, null, "mp_video_bg_play", i, new JSONObject());
            }
        });
    }

    public final void addWaterMark(View view) {
        if (view != null) {
            this.waterMarkView = view;
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            this.waterMarkParent = viewGroup;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            FrameLayout frameLayout = this.waterMarkFrame;
            if (frameLayout != null) {
                frameLayout.addView(this.waterMarkView);
            }
        }
    }

    private final boolean isInvalidShow(Context context) {
        if (this.mIsBgFloatWindowShowing) {
            BdpLogger.e("video_BgPlay", "float window is showing, bad case ");
            return true;
        }
        if (Settings.canDrawOverlays(context)) {
            return false;
        }
        BdpLogger.e("video_BgPlay", "no system float window permission");
        monitorVideoBgPlay(-1001);
        return true;
    }

    public final synchronized void removeFromFloatWindow(boolean z) {
        this.mIsBgFloatWindowShowing = false;
        ((BackgroundPlayService) this.miniAppContext.getService(BackgroundPlayService.class)).setBackgroundPlayShowing(false);
        stopVideoView();
        unListenScreenEvent();
        removeWaterMark();
        ViewGroup viewGroup = this.videoContainer;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        BgPlayFloatLayout bgPlayFloatLayout = this.floatRoot;
        if (bgPlayFloatLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(bgPlayFloatLayout);
        }
        m1054x2e9987bb(getWindowManager(), this.floatRoot);
        restoreVideoView(z);
    }

    public final synchronized void startVideo(int i) {
        VideoEvents.OnVideoLogicEvent.Action action;
        if (this.mIsBgVideoPlaying) {
            BdpLogger.i("video_BgPlay", "already bg playing");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "start Video");
        }
        if (i != 1) {
            if (i == 2) {
                action = VideoEvents.OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE;
            } else {
                action = VideoEvents.OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE;
            }
        } else {
            action = VideoEvents.OnVideoLogicEvent.Action.RESUME_BY_PAGE;
        }
        this.videoView.startVideo(action);
    }

    public final synchronized void pauseVideo(int i) {
        VideoEvents.OnVideoLogicEvent.Action action;
        if (!this.mIsBgVideoPlaying) {
            BdpLogger.i("video_BgPlay", "not bg playing ,not need pause");
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "pause video");
        }
        QmiHandler.removeCallbacks2(this.handler, this.startBgPlayRunnable);
        if (i != 1) {
            if (i == 2) {
                action = VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE;
            } else {
                action = VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE;
            }
        } else {
            action = VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_PAGE;
        }
        this.videoView.pauseVideo(action);
    }

    public final synchronized boolean show(boolean z) {
        Application applicationContext = this.miniAppContext.getApplicationContext();
        if (isInvalidShow(applicationContext)) {
            return false;
        }
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("video_BgPlay", "show");
        }
        listenScreenEvent();
        recordVideoViewState();
        initFloatWindowView(applicationContext, z);
        beforeAddToFloatWindow();
        addToFloatWindow(applicationContext, z);
        QmiHandler.removeCallbacks2(this.handler, this.startBgPlayRunnable);
        this.handler.postDelayed(this.startBgPlayRunnable, 50L);
        return true;
    }

    public void restoreVideoView(boolean z) {
        VideoViewStateRecord videoViewStateRecord = this.preVideoViewStateRecord;
        if (videoViewStateRecord == null) {
            return;
        }
        Intrinsics.checkNotNull(videoViewStateRecord);
        boolean zIsFullScreen = videoViewStateRecord.isFullScreen();
        VideoViewStateRecord videoViewStateRecord2 = this.preVideoViewStateRecord;
        Intrinsics.checkNotNull(videoViewStateRecord2);
        int viewPosition = videoViewStateRecord2.getViewPosition();
        VideoViewStateRecord videoViewStateRecord3 = this.preVideoViewStateRecord;
        Intrinsics.checkNotNull(videoViewStateRecord3);
        ViewGroup viewParent = videoViewStateRecord3.getViewParent();
        VideoViewStateRecord videoViewStateRecord4 = this.preVideoViewStateRecord;
        Intrinsics.checkNotNull(videoViewStateRecord4);
        ViewGroup.LayoutParams viewLayoutPrams = videoViewStateRecord4.getViewLayoutPrams();
        if (zIsFullScreen) {
            if (this.videoView.getVideoController() instanceof NormalController) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("video_BgPlay", "playInBackground: attach to decorView");
                }
                UIUtils.attachToDecorView(this.miniAppContext.getCurrentActivity(), this.videoView);
            } else {
                if (viewParent != null) {
                    viewParent.addView(this.videoView, viewPosition, viewLayoutPrams);
                }
                this.videoView.getViewParent().addNativeView(this.videoView);
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("video_BgPlay", "restore video view fullscreen render in browser");
                }
            }
        } else {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("video_BgPlay", "restoreFromBgPlay");
            }
            this.videoView.getViewParent().addNativeView(this.videoView);
            if (viewParent != null) {
                viewParent.addView(this.videoView, viewPosition, viewLayoutPrams);
            }
        }
        if (z) {
            this.handler.postDelayed(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow.restoreVideoView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resume video play after bg play, hasBgPlay = ");
                        sb.append(VideoBgPlayWindow.this.getMIsBgPlayStarted());
                        BdpLogger.d("video_BgPlay", StringBuilderCache.release(sb));
                    }
                    VideoBgPlayWindow.this.videoView.startVideo(VideoEvents.OnVideoLogicEvent.Action.RESUME_BY_BG_PLAY);
                }
            }, 50L);
        } else {
            PatchAdVideoController videoController = this.videoView.getVideoController();
            if (videoController != null) {
                if (videoController.isVideoPlaybackCompleted()) {
                    videoController.notifyVideoPluginEvent(new VideoCommonEvent(402));
                } else {
                    videoController.notifyVideoPluginEvent(new VideoCommonEvent(401));
                }
            }
        }
        this.videoView.releaseBgPlay();
    }

    public final int initialWindowHeight(Context context, boolean z) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            fDip2Px = UIUtils.dip2Px(context, 146.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(context, 262.0f);
        }
        return (int) fDip2Px;
    }

    public final int initialWindowWidth(Context context, boolean z) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            fDip2Px = UIUtils.dip2Px(context, 262.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(context, 146.0f);
        }
        return (int) fDip2Px;
    }

    public VideoBgPlayWindow(BdpAppContext miniAppContext, NativeVideoView videoView) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.miniAppContext = miniAppContext;
        this.videoView = videoView;
        this.videoBgPlayControlPlugin$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 508));
        this.videoBgPlaySystemEventListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 293));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoBgPlayWindow_<init>_handler");
        this.handler = transmitHandler;
        this.startBgPlayRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow$startBgPlayRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.playVideoView();
            }
        };
    }

    private final void initFloatWindowView(Context context, boolean z) {
        int i;
        if (z) {
            i = R.layout.__res_0x7f0d24c2;
        } else {
            i = R.layout.__res_0x7f0d24c3;
        }
        View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.tt.miniapp.component.nativeview.bgplay.view.BgPlayFloatLayout");
        BgPlayFloatLayout bgPlayFloatLayout = (BgPlayFloatLayout) viewInflate;
        this.floatRoot = bgPlayFloatLayout;
        if (bgPlayFloatLayout == null) {
            return;
        }
        Intrinsics.checkNotNull(bgPlayFloatLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bgPlayFloatLayout, R.id.q1__res_0x7f0a70c6);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.videoContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BgPlayFloatLayout bgPlayFloatLayout2 = this.floatRoot;
        Intrinsics.checkNotNull(bgPlayFloatLayout2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bgPlayFloatLayout2, R.id.q19);
        BgPlayFloatLayout bgPlayFloatLayout3 = this.floatRoot;
        Intrinsics.checkNotNull(bgPlayFloatLayout3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bgPlayFloatLayout3, R.id.q1__res_0x7f0a70c9);
        BgPlayFloatLayout bgPlayFloatLayout4 = this.floatRoot;
        Intrinsics.checkNotNull(bgPlayFloatLayout4);
        this.waterMarkFrame = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bgPlayFloatLayout4, R.id.q8u);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow.initFloatWindowView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1__onClick$___twin___(View view) {
                BdpLogger.i("video_BgPlay", "playInBackground: close");
                VideoBgPlayWindow videoBgPlayWindow = VideoBgPlayWindow.this;
                videoBgPlayWindow.removeFromFloatWindow(videoBgPlayWindow.videoView.isPlaying());
                VideoBgPlayWindow.this.videoView.onEvent(new VideoEvents.OnVideoCloseBackground());
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434601 viewOnClickListenerC2434601, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434601, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2434601.getClass().getName());
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434601, view);
                }
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434601 viewOnClickListenerC2434601, View view) {
                String simpleName;
                viewOnClickListenerC2434601.com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434601.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.vi.VideoBgPlayWindow$initFloatWindowView$1", "com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow.initFloatWindowView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PendingIntent.CanceledException {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2__onClick$___twin___(View view) throws PendingIntent.CanceledException {
                BdpLogger.i("video_BgPlay", "playInBackground: return ");
                VideoBgPlayWindow videoBgPlayWindow = VideoBgPlayWindow.this;
                videoBgPlayWindow.removeFromFloatWindow(videoBgPlayWindow.videoView.isPlaying());
                VideoBgPlayWindow.this.videoView.onEvent(new VideoEvents.OnVideoLeaveBackground());
                VideoBgPlayWindow.this.moveMiniAppForegroundByActivity();
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) throws PendingIntent.CanceledException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) throws PendingIntent.CanceledException {
                String simpleName;
                anonymousClass2.com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.vi.VideoBgPlayWindow$initFloatWindowView$2", "com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow$initFloatWindowView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void addToFloatWindow(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iInitialWindowWidth = initialWindowWidth(context, z);
        int iInitialWindowHeight = initialWindowHeight(context, z);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(iInitialWindowWidth, iInitialWindowHeight);
        ViewGroup viewGroup = (ViewGroup) this.videoView.getParent();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.videoView);
        }
        ViewGroup viewGroup2 = this.videoContainer;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.videoView, layoutParams);
            if (Unit.INSTANCE != null) {
                try {
                    WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 26) {
                        layoutParams2.type = 2038;
                    } else if (i >= 24) {
                        layoutParams2.type = 2002;
                    } else {
                        layoutParams2.type = 2005;
                    }
                    layoutParams2.flags = layoutParams2.flags | 8 | 32 | ViewCompat.MEASURED_STATE_TOO_SMALL;
                    layoutParams2.format = -2;
                    layoutParams2.gravity = 8388661;
                    layoutParams2.x = (int) UIUtils.dip2Px(context, 12.0f);
                    layoutParams2.y = (int) UIUtils.dip2Px(context, 53.0f);
                    layoutParams2.width = iInitialWindowWidth;
                    layoutParams2.height = iInitialWindowHeight;
                    WindowManager windowManager = getWindowManager();
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayWindow_1966096774_android_view_WindowManager_addView(windowManager, this.floatRoot, layoutParams2);
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("video_BgPlay", "float window added");
                    }
                    BgPlayFloatLayout bgPlayFloatLayout = this.floatRoot;
                    if (bgPlayFloatLayout != null) {
                        bgPlayFloatLayout.onAttach(windowManager, layoutParams2);
                    }
                    this.mIsBgFloatWindowShowing = true;
                    String string = com.tt.miniapp.settings.keys.Settings.BDP_VIDEO_PLAYER_SETTINGS.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "BDP_VIDEO_PLAYER_SETTINGS.toString()");
                    JSONObject settings = MiniAppSettingsHelper.getSettings(string);
                    if (settings != null && !settings.optBoolean("disable_video_bg_play_pause_limit_strategy")) {
                        ((ForeBackgroundService) this.miniAppContext.getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
                    }
                    ((BackgroundPlayService) this.miniAppContext.getService(BackgroundPlayService.class)).setBackgroundPlayShowing(true);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.com3.na.bgp.vi.vid96", "atflwi", "java/lang/Throwable", ProfileManager.VERSION);
                    BdpLogger.e("video_BgPlay", th);
                }
            }
        }
    }
}
