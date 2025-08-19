package com.tt.miniapp.video.plugin.feature.toolbar;

import X.C0XNL;
import android.os.Bundle;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttvideoengine.Resolution;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.util.WeakHandler;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.tt.miniapp.video.plugin.base.IVideoPluginHost;
import com.tt.miniapp.video.plugin.event.BasePluginCommand;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.CenterToolbarLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.TopToolbarLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.IVideoSpeedControlPanel;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.ResolutionPanel;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.RightToolbarLayout;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSelectorDialog;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel;
import defpackage.v2;
import java.io.Serializable;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ToolbarPlugin extends BaseVideoPlugin implements WeakHandler.IHandler, VideoGestureSupportViewGroup.GestureCallback {
    public boolean mBarEnableShow;
    public BottomProgressbarLayout mBottomProgressBar;
    public BottomToolbarLayout mBottomToolBar;
    public CenterToolbarLayout mCenterToolBar;
    public Boolean mCenterToolBarIsVisibleBeforeHorizontalScroll;
    public Resolution mCurrentResolution;
    public boolean mForceShowStartButton;
    public final WeakHandler mHandler;
    public boolean mIsFullScreen;
    public boolean mIsLoading;
    public boolean mIsLockScreen;
    public boolean mIsPlaying;
    public boolean mIsToolBarShow;
    public int mOrientation;
    public ResolutionPanel mResolutionPanel;
    public RightToolbarLayout mRightToolBar;
    public boolean mShowReplayButton;
    public VideoModelWrap mShowStateEntity;
    public IVideoSpeedControlPanel mSpeedControlPanel;
    public VideoResolutionHelper.ResolutionInfo[] mSupportResolutions;
    public TopToolbarLayout mTopToolBar;
    public VideoSelectorDialog mVideoSelectorDialog;

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 201;
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onDoubleTap() {
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionDown() {
        this.mCenterToolBarIsVisibleBeforeHorizontalScroll = null;
        cancelDismissToolbar();
    }

    public void cancelDismissToolbar() {
        WeakHandler weakHandler = this.mHandler;
        if (weakHandler != null) {
            QmiHandler.removeMessages2(weakHandler, 1001);
        }
    }

    public boolean isShowResolutionBtn() {
        VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr = this.mSupportResolutions;
        if (resolutionInfoArr != null && resolutionInfoArr.length > 1) {
            return true;
        }
        return false;
    }

    public boolean isShowScreenCastBtn() {
        VideoModelWrap videoModelWrap = this.mShowStateEntity;
        if (videoModelWrap != null && videoModelWrap.shouldShowCastBtn()) {
            return true;
        }
        return false;
    }

    public boolean isShowSpeedBtn() {
        VideoModelWrap videoModelWrap = this.mShowStateEntity;
        if (videoModelWrap != null && videoModelWrap.shouldShowSpeedControlBtn()) {
            return true;
        }
        return false;
    }

    public ToolbarPlugin() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ToolbarPlugin_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mIsToolBarShow = false;
        this.mIsPlaying = false;
        this.mIsLockScreen = false;
        this.mShowReplayButton = false;
        this.mForceShowStartButton = true;
        this.mIsLoading = false;
    }

    private TTBaseVideoController getTTBaseVideoController() {
        if (getHost() instanceof TTBaseVideoController) {
            return (TTBaseVideoController) getHost();
        }
        return null;
    }

    private boolean isViewReady() {
        if (this.mTopToolBar != null && this.mCenterToolBar != null && this.mBottomToolBar != null && this.mBottomProgressBar != null) {
            return true;
        }
        return false;
    }

    private void updateBarShowState() {
        if (getPluginMainContainer() != null) {
            TimonTransmit.android_view_View_post(getPluginMainContainer(), new Runnable() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:104:0x02b1  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 786
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.AnonymousClass1.run():void");
                }
            });
        }
    }

    public void autoDismissToolbar() {
        if (this.mIsPlaying) {
            WeakHandler weakHandler = this.mHandler;
            if (weakHandler != null) {
                QmiHandler.removeMessages2(weakHandler, 1001);
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(1001), PageSessionHandleDelay.DEFAULT);
                return;
            }
            return;
        }
        cancelDismissToolbar();
    }

    public void updatePlayState() {
        CenterToolbarLayout centerToolbarLayout = this.mCenterToolBar;
        if (centerToolbarLayout != null) {
            centerToolbarLayout.updatePlayBtnShowState(this.mIsPlaying, this.mShowReplayButton);
        }
        BottomToolbarLayout bottomToolbarLayout = this.mBottomToolBar;
        if (bottomToolbarLayout != null) {
            bottomToolbarLayout.updatePlayBtnShowState(this.mIsPlaying, this.mShowReplayButton);
        }
    }

    public void initView() throws Throwable {
        int videoComponentPlayedProgressColorV2;
        int videoComponentPlayedProgressColorV22;
        getPluginMainContainer().getGestureCallbacks().add(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getPluginMainContainer(), new View.OnClickListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2__onClick$___twin___(View view) {
                ResolutionPanel resolutionPanel;
                IVideoSpeedControlPanel iVideoSpeedControlPanel = ToolbarPlugin.this.mSpeedControlPanel;
                if ((iVideoSpeedControlPanel != null && iVideoSpeedControlPanel.isShowing()) || ((resolutionPanel = ToolbarPlugin.this.mResolutionPanel) != null && resolutionPanel.isShowing())) {
                    IVideoSpeedControlPanel iVideoSpeedControlPanel2 = ToolbarPlugin.this.mSpeedControlPanel;
                    if (iVideoSpeedControlPanel2 != null) {
                        iVideoSpeedControlPanel2.dismiss();
                    }
                    ResolutionPanel resolutionPanel2 = ToolbarPlugin.this.mResolutionPanel;
                    if (resolutionPanel2 != null) {
                        resolutionPanel2.dismiss();
                        return;
                    }
                    return;
                }
                ToolbarPlugin.this.showToolBar(!r1.mIsToolBarShow);
            }

            public static void com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.vi.plu.fea.to.ToolbarPlugin$2", "com_tt_miniapp_video_plugin_feature_toolbar_ToolbarPlugin$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (this.mCenterToolBar == null) {
            CenterToolbarLayout centerToolbarLayout = new CenterToolbarLayout();
            this.mCenterToolBar = centerToolbarLayout;
            centerToolbarLayout.initView(getContext(), getPluginMainContainer());
            this.mCenterToolBar.setUIListener(new CenterToolbarLayout.CenterBarUIListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.3
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.CenterToolbarLayout.CenterBarUIListener
                public void onPlayOrPauseClick(boolean z, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCenterPlayOrPauseBtnClick, ");
                    sb.append(z);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                    if (z) {
                        ToolbarPlugin.this.getHost().execCommand(2007);
                    } else {
                        ToolbarPlugin.this.getHost().execCommand(2008);
                    }
                    ToolbarPlugin.this.reportPlayOrPauseBtnClick(z, z2);
                }
            });
        }
        if (this.mTopToolBar == null) {
            TopToolbarLayout topToolbarLayout = new TopToolbarLayout();
            this.mTopToolBar = topToolbarLayout;
            topToolbarLayout.initView(getContext(), getPluginMainContainer());
            this.mTopToolBar.setVisible(true);
            final TTBaseVideoController tTBaseVideoController = getTTBaseVideoController();
            this.mTopToolBar.setUIListener(new TopToolbarLayout.TopBarUIListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.4
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.TopToolbarLayout.TopBarUIListener
                public void onDeviceCastBtnClick() {
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin.this.getHost().execCommand(2018);
                    }
                    TTBaseVideoController tTBaseVideoController2 = tTBaseVideoController;
                    if (tTBaseVideoController2 != null) {
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.CASTING.getControlName(), null);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.TopToolbarLayout.TopBarUIListener
                public void onFullScreenBackClick() {
                    BdpLogger.i("video_ToolbarPlugin", "onTopFullScreenBackClick");
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin.this.getHost().execCommand(1004);
                    }
                    TTBaseVideoController tTBaseVideoController2 = tTBaseVideoController;
                    if (tTBaseVideoController2 != null) {
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.BACK.getControlName(), null);
                    }
                }
            });
        }
        final TTBaseVideoController tTBaseVideoController2 = getTTBaseVideoController();
        if (this.mBottomToolBar == null) {
            BottomToolbarLayout bottomToolbarLayout = new BottomToolbarLayout();
            this.mBottomToolBar = bottomToolbarLayout;
            bottomToolbarLayout.initView(getContext(), getPluginMainContainer());
            BdpCustomUiConfig customUiConfig = BdpCustomUiConfig.getCustomUiConfig();
            if (customUiConfig != null) {
                videoComponentPlayedProgressColorV22 = customUiConfig.getBdpCustomColorConfig().getVideoComponentPlayedProgressColorV2();
            } else {
                videoComponentPlayedProgressColorV22 = -1;
            }
            this.mBottomToolBar.setProgressBarColor(videoComponentPlayedProgressColorV22);
            this.mBottomToolBar.setUIListener(new BottomToolbarLayout.BottomBarUIListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.5
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onStartTrackingTouch() {
                    ToolbarPlugin.this.cancelDismissToolbar();
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin.this.getHost().execCommand(2010);
                    }
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    if (toolbarPlugin.mShowReplayButton) {
                        toolbarPlugin.mShowReplayButton = false;
                        toolbarPlugin.updatePlayState();
                    }
                    ToolbarPlugin toolbarPlugin2 = ToolbarPlugin.this;
                    toolbarPlugin2.mCenterToolBarIsVisibleBeforeHorizontalScroll = Boolean.valueOf(toolbarPlugin2.mCenterToolBar.isVisible());
                    ToolbarPlugin.this.mCenterToolBar.setVisible(false);
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onFullScreenClick() {
                    VideoModelWrap showStateEntity;
                    int i = 0;
                    if (ToolbarPlugin.this.getHost() != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFullScreenClick, oldIsFullScreen: ");
                        sb.append(ToolbarPlugin.this.mIsFullScreen);
                        BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                        ToolbarPlugin.this.getHost().execCommand(1002);
                    }
                    if (ToolbarPlugin.this.getHost() instanceof TTBaseVideoController) {
                        TTBaseVideoController tTBaseVideoController3 = (TTBaseVideoController) ToolbarPlugin.this.getHost();
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        if (ToolbarPlugin.this.mIsFullScreen && (showStateEntity = tTBaseVideoController3.getShowStateEntity()) != null) {
                            i = showStateEntity.direction;
                        }
                        sandboxJsonObject.put("direction", Integer.valueOf(i));
                        tTBaseVideoController3.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.FULLSCREEN.getControlName(), sandboxJsonObject.toJson());
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onResolutionClick() {
                    VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr;
                    BdpLogger.i("video_ToolbarPlugin", "resolutionBtnClick");
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    ResolutionPanel resolutionPanel = toolbarPlugin.mResolutionPanel;
                    if (resolutionPanel != null && (resolutionInfoArr = toolbarPlugin.mSupportResolutions) != null && resolutionInfoArr.length > 0) {
                        if (resolutionPanel.show(toolbarPlugin.mCurrentResolution, resolutionInfoArr)) {
                            ToolbarPlugin.this.showToolBar(false);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resolutionBtnClick, mResolutionPanel or mSupportResolutions is null, mResolutionPanel: ");
                    sb.append(ToolbarPlugin.this.mResolutionPanel);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" mSupportResolutions: ");
                    sb2.append(ToolbarPlugin.this.mSupportResolutions);
                    BdpLogger.e("video_ToolbarPlugin", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onSpeedControlClick() {
                    VideoSpeedControlPanel.Layout layout;
                    BdpLogger.i("video_ToolbarPlugin", "speedControlBtnClick");
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    if (toolbarPlugin.mIsFullScreen && toolbarPlugin.mOrientation == 0) {
                        toolbarPlugin.mSpeedControlPanel.show(VideoSpeedControlPanel.Layout.FULLSCREEN);
                    } else {
                        IVideoSpeedControlPanel iVideoSpeedControlPanel = toolbarPlugin.mSpeedControlPanel;
                        if (toolbarPlugin.getPluginMainContainer().getWidth() < UIUtils.dip2Px(ToolbarPlugin.this.getContext(), 328.0f)) {
                            layout = VideoSpeedControlPanel.Layout.SMALL;
                        } else {
                            layout = VideoSpeedControlPanel.Layout.NORMAL;
                        }
                        iVideoSpeedControlPanel.show(layout);
                    }
                    ToolbarPlugin.this.showToolBar(false);
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onVisibilityChanged(boolean z) {
                    if (z) {
                        ToolbarPlugin.this.getHost().execCommand(4001);
                    } else {
                        ToolbarPlugin.this.getHost().execCommand(4002);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onProgressChanged(int i) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("position", i);
                    bundle.putString("seekFrom", "seekBar");
                    ToolbarPlugin.this.getHost().notifyVideoPluginEvent(new VideoCommonEvent(116, bundle));
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onMuteStateBtnClick(boolean z) {
                    int i;
                    String controlName;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("muteBtnClick, isMute: ");
                    sb.append(z);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    VideoModelWrap videoModelWrap = toolbarPlugin.mShowStateEntity;
                    if (videoModelWrap != null) {
                        boolean z2 = videoModelWrap.muted;
                        IVideoPluginHost host = toolbarPlugin.getHost();
                        if (z2) {
                            i = 2015;
                        } else {
                            i = 2014;
                        }
                        host.execCommand(i);
                        ToolbarPlugin toolbarPlugin2 = ToolbarPlugin.this;
                        toolbarPlugin2.mShowStateEntity.muted = !z2;
                        toolbarPlugin2.mBottomToolBar.setMuteState(true, !z2);
                        if (z) {
                            controlName = VideoEvents.ControlType.MUTE.getControlName();
                        } else {
                            controlName = VideoEvents.ControlType.UNMUTE.getControlName();
                        }
                        TTBaseVideoController tTBaseVideoController3 = tTBaseVideoController2;
                        if (tTBaseVideoController3 != null) {
                            tTBaseVideoController3.getVideoReporter().reportVideoButtonTapControl(controlName, null);
                        }
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onPlayOrPauseClick(boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBottomPlayOrPauseClick, curIsPlaying");
                    sb.append(ToolbarPlugin.this.mIsPlaying);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(", isPlay: ");
                    sb2.append(z);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                    if (z) {
                        ToolbarPlugin.this.getHost().execCommand(2007);
                    } else {
                        ToolbarPlugin.this.getHost().execCommand(2008);
                    }
                    ToolbarPlugin.this.reportPlayOrPauseBtnClick(z, false);
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public boolean onSeekBarTouchEvent(View view, MotionEvent motionEvent) {
                    if (motionEvent != null) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 1 || action == 3) {
                                ToolbarPlugin.this.getPluginMainContainer().requestDisallowInterceptTouchEvent(false);
                                return false;
                            }
                        } else {
                            ToolbarPlugin.this.getPluginMainContainer().requestDisallowInterceptTouchEvent(true);
                            return false;
                        }
                    }
                    return false;
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onStopTrackingTouch(int i, int i2) {
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    Boolean bool = toolbarPlugin.mCenterToolBarIsVisibleBeforeHorizontalScroll;
                    if (bool != null) {
                        toolbarPlugin.mCenterToolBar.setVisible(bool.booleanValue());
                    }
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin.this.getHost().notifyVideoPluginEvent(new VideoCommonEvent(117));
                    }
                    ToolbarPlugin.this.autoDismissToolbar();
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.BottomToolbarLayout.BottomBarUIListener
                public void onSeekTo(int i, boolean z) {
                    if (ToolbarPlugin.this.getHost() != null) {
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("seekTo, seekPos: ");
                            sb.append(i);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" isOutofBuffer: ");
                            sb2.append(z);
                            BdpLogger.d("video_ToolbarPlugin", StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
                        }
                        ToolbarPlugin.this.getHost().execCommand(new BasePluginCommand(2009, Integer.valueOf(i)));
                    }
                    TTBaseVideoController tTBaseVideoController3 = tTBaseVideoController2;
                    if (tTBaseVideoController3 != null) {
                        tTBaseVideoController3.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.PROGRESS.getControlName(), null);
                    }
                }
            });
        }
        if (this.mBottomProgressBar == null) {
            BottomProgressbarLayout bottomProgressbarLayout = new BottomProgressbarLayout();
            this.mBottomProgressBar = bottomProgressbarLayout;
            bottomProgressbarLayout.initView(getContext(), getPluginMainContainer());
            BdpCustomUiConfig customUiConfig2 = BdpCustomUiConfig.getCustomUiConfig();
            if (customUiConfig2 != null) {
                videoComponentPlayedProgressColorV2 = customUiConfig2.getBdpCustomColorConfig().getVideoComponentPlayedProgressColorV2();
            } else {
                videoComponentPlayedProgressColorV2 = -1;
            }
            this.mBottomProgressBar.setProgressBarColor(videoComponentPlayedProgressColorV2);
        }
        if (this.mSpeedControlPanel == null) {
            VideoSpeedControlPanel videoSpeedControlPanel = new VideoSpeedControlPanel(getContext());
            this.mSpeedControlPanel = videoSpeedControlPanel;
            videoSpeedControlPanel.setOnDismissListener(new VideoSpeedControlPanel.OnDismissListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.6
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel.OnDismissListener
                public void onDismiss() {
                    ToolbarPlugin.this.showToolBar(true);
                }
            });
            this.mSpeedControlPanel.setOnSpeedSelectListener(new VideoSpeedControlPanel.OnSpeedSelectListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.7
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel.OnSpeedSelectListener
                public void onSpeedSelect(float f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSpeedSelect, speed: ");
                    sb.append(f);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin.this.getHost().execCommand(new BasePluginCommand(2016, Float.valueOf(f)));
                    }
                    if (tTBaseVideoController2 != null) {
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("playbackRate", Float.valueOf(f));
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.PLAYBACK_RATE.getControlName(), sandboxJsonObject.toJson());
                    }
                }
            });
            this.mSpeedControlPanel.setSpeed(1.0f);
            getPluginMainContainer().addView(this.mSpeedControlPanel.getFrameLayout(), new ViewGroup.LayoutParams(-1, -1));
        }
        showToolBar(false);
        if (this.mResolutionPanel == null) {
            ResolutionPanel resolutionPanel = new ResolutionPanel(getContext());
            this.mResolutionPanel = resolutionPanel;
            resolutionPanel.setOnDismissListener(new VideoSpeedControlPanel.OnDismissListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.8
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSpeedControlPanel.OnDismissListener
                public void onDismiss() {
                    ToolbarPlugin.this.showToolBar(true);
                }
            });
            this.mResolutionPanel.setOnResolutionSelectListener(new ResolutionPanel.OnResolutionSelectListener() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.9
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.ResolutionPanel.OnResolutionSelectListener
                public void onResolutionSelect(Resolution resolution) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResolutionSelect, newResolution: ");
                    sb.append(resolution);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                    Resolution resolution2 = ToolbarPlugin.this.mCurrentResolution;
                    if (resolution2 != null && resolution2.equals(resolution)) {
                        BdpLogger.i("video_ToolbarPlugin", "onResolutionSelect, newResolution is same as currentResolution, do nothing");
                        return;
                    }
                    if (ToolbarPlugin.this.getHost() != null) {
                        ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                        toolbarPlugin.getHost().execCommand(new BasePluginCommand(3006, new Object[]{toolbarPlugin.mCurrentResolution, resolution, toolbarPlugin.mSupportResolutions}));
                    }
                    if (tTBaseVideoController2 != null) {
                        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
                        sandboxJsonObject.put("definition", resolution);
                        tTBaseVideoController2.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.DEFINITION.getControlName(), sandboxJsonObject.toJson());
                    }
                }
            });
            getPluginMainContainer().addView(this.mResolutionPanel.getFrameLayout(), new ViewGroup.LayoutParams(-1, -1));
        }
        if (this.mRightToolBar == null) {
            RightToolbarLayout rightToolbarLayout = new RightToolbarLayout();
            this.mRightToolBar = rightToolbarLayout;
            rightToolbarLayout.initView(getContext(), getPluginMainContainer());
            this.mRightToolBar.setRightToolbarCallback(new RightToolbarLayout.RightToolbarCallback() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.10
                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.RightToolbarLayout.RightToolbarCallback
                public void onShowMore() {
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    VideoSelectorDialog videoSelectorDialog = toolbarPlugin.mVideoSelectorDialog;
                    if (videoSelectorDialog != null) {
                        videoSelectorDialog.showMoreDialog(toolbarPlugin.getHostMiniAppContext(), ToolbarPlugin.this.isShowSpeedBtn(), ToolbarPlugin.this.isShowResolutionBtn(), ToolbarPlugin.this.isShowScreenCastBtn(), ToolbarPlugin.this.mCurrentResolution, new VideoSelectorDialog.VideoSelectorDialogCallback<Integer>() { // from class: com.tt.miniapp.video.plugin.feature.toolbar.ToolbarPlugin.10.1
                            @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoSelectorDialog.VideoSelectorDialogCallback
                            public void onSelected(Integer num) {
                                if (num == null) {
                                    return;
                                }
                                int iIntValue = num.intValue();
                                if (iIntValue != 1) {
                                    if (iIntValue != 2) {
                                        if (iIntValue == 3) {
                                            BdpLogger.i("video_ToolbarPlugin", "onRightToolBarMoreBtnClick, resolution");
                                            ToolbarPlugin toolbarPlugin2 = ToolbarPlugin.this;
                                            ResolutionPanel resolutionPanel2 = toolbarPlugin2.mResolutionPanel;
                                            if (resolutionPanel2 != null) {
                                                MiniAppContext hostMiniAppContext = toolbarPlugin2.getHostMiniAppContext();
                                                ToolbarPlugin toolbarPlugin3 = ToolbarPlugin.this;
                                                resolutionPanel2.showDialog(hostMiniAppContext, toolbarPlugin3.mCurrentResolution, toolbarPlugin3.mSupportResolutions);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    BdpLogger.i("video_ToolbarPlugin", "onRightToolBarMoreBtnClick, speed");
                                    ToolbarPlugin toolbarPlugin4 = ToolbarPlugin.this;
                                    IVideoSpeedControlPanel iVideoSpeedControlPanel = toolbarPlugin4.mSpeedControlPanel;
                                    if (iVideoSpeedControlPanel == null) {
                                        return;
                                    }
                                    iVideoSpeedControlPanel.showDialog(toolbarPlugin4.getHostMiniAppContext());
                                    return;
                                }
                                BdpLogger.i("video_ToolbarPlugin", "onRightToolBarMoreBtnClick, screen cast");
                                if (ToolbarPlugin.this.getHost() == null) {
                                    return;
                                }
                                ToolbarPlugin.this.getHost().execCommand(2018);
                            }
                        });
                    }
                    TTBaseVideoController tTBaseVideoController3 = tTBaseVideoController2;
                    if (tTBaseVideoController3 != null) {
                        tTBaseVideoController3.getVideoReporter().reportVideoButtonTapControl(VideoEvents.ControlType.MORE.getControlName(), null);
                    }
                }

                @Override // com.tt.miniapp.video.plugin.feature.toolbar.v2.RightToolbarLayout.RightToolbarCallback
                public void onLock(boolean z, boolean z2) {
                    String controlName;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRightToolBarLockBtnClick, ");
                    sb.append(z);
                    BdpLogger.i("video_ToolbarPlugin", StringBuilderCache.release(sb));
                    ToolbarPlugin toolbarPlugin = ToolbarPlugin.this;
                    toolbarPlugin.mIsLockScreen = z;
                    toolbarPlugin.showToolBar(!z);
                    ToolbarPlugin.this.getPluginMainContainer().setEnabledGlobalGesture(!z);
                    if (ToolbarPlugin.this.getHost() != null && z2) {
                        if (z) {
                            ToolbarPlugin.this.getHost().execCommand(1008);
                            controlName = VideoEvents.ControlType.LOCK.getControlName();
                        } else {
                            ToolbarPlugin.this.getHost().execCommand(1009);
                            controlName = VideoEvents.ControlType.UNLOCK.getControlName();
                        }
                        TTBaseVideoController tTBaseVideoController3 = tTBaseVideoController2;
                        if (tTBaseVideoController3 != null) {
                            tTBaseVideoController3.getVideoReporter().reportVideoButtonTapControl(controlName, null);
                        }
                    }
                }
            });
        }
        if (this.mVideoSelectorDialog == null) {
            this.mVideoSelectorDialog = new VideoSelectorDialog();
        }
    }

    @Override // com.tt.miniapp.util.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 1001) {
            showToolBar(false);
        }
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionUpOrCancel(MotionEvent motionEvent) {
        Boolean bool = this.mCenterToolBarIsVisibleBeforeHorizontalScroll;
        if (bool != null) {
            this.mCenterToolBar.setVisible(bool.booleanValue());
        }
        autoDismissToolbar();
    }

    public void showToolBar(boolean z) {
        if (!isViewReady()) {
            return;
        }
        if (this.mIsLoading && z) {
            return;
        }
        this.mIsToolBarShow = z;
        cancelDismissToolbar();
        updateBarShowState();
        if (this.mIsToolBarShow) {
            autoDismissToolbar();
        }
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) throws Throwable {
        if (iVideoPluginEvent != null) {
            Bundle args = iVideoPluginEvent.getArgs();
            int type = iVideoPluginEvent.getType();
            if (type != 111) {
                int i = 0;
                if (type != 113) {
                    if (type != 116) {
                        if (type != 120) {
                            if (type != 200) {
                                if (type != 601) {
                                    if (type != 801) {
                                        if (type != 401) {
                                            if (type != 402) {
                                                if (type != 701) {
                                                    if (type != 702) {
                                                        switch (type) {
                                                            case 100:
                                                                this.mIsLoading = true;
                                                                showToolBar(false);
                                                                break;
                                                            case 101:
                                                                showToolBar(false);
                                                                CenterToolbarLayout centerToolbarLayout = this.mCenterToolBar;
                                                                if (centerToolbarLayout != null) {
                                                                    centerToolbarLayout.reset();
                                                                }
                                                                BottomToolbarLayout bottomToolbarLayout = this.mBottomToolBar;
                                                                if (bottomToolbarLayout != null) {
                                                                    bottomToolbarLayout.reset();
                                                                }
                                                                BottomProgressbarLayout bottomProgressbarLayout = this.mBottomProgressBar;
                                                                if (bottomProgressbarLayout != null) {
                                                                    bottomProgressbarLayout.reset();
                                                                }
                                                                this.mIsPlaying = false;
                                                                break;
                                                            case 102:
                                                                this.mIsPlaying = false;
                                                                this.mShowReplayButton = true;
                                                                this.mIsLockScreen = false;
                                                                cancelDismissToolbar();
                                                                showToolBar(true);
                                                                updatePlayState();
                                                                if (iVideoPluginEvent.getArgs() != null) {
                                                                    i = iVideoPluginEvent.getArgs().getInt("duration");
                                                                }
                                                                BottomToolbarLayout bottomToolbarLayout2 = this.mBottomToolBar;
                                                                if (bottomToolbarLayout2 != null) {
                                                                    bottomToolbarLayout2.updateTime(i, i);
                                                                }
                                                                BottomProgressbarLayout bottomProgressbarLayout2 = this.mBottomProgressBar;
                                                                if (bottomProgressbarLayout2 != null) {
                                                                    bottomProgressbarLayout2.updateTime(i, i);
                                                                    break;
                                                                }
                                                                break;
                                                            case 103:
                                                                this.mBarEnableShow = true;
                                                                this.mIsPlaying = true;
                                                                this.mShowReplayButton = false;
                                                                this.mForceShowStartButton = false;
                                                                updatePlayState();
                                                                updateBarShowState();
                                                                autoDismissToolbar();
                                                                break;
                                                            case 104:
                                                                this.mIsPlaying = false;
                                                                this.mShowReplayButton = false;
                                                                updatePlayState();
                                                                cancelDismissToolbar();
                                                                break;
                                                            case 105:
                                                                CenterToolbarLayout centerToolbarLayout2 = this.mCenterToolBar;
                                                                if (centerToolbarLayout2 != null) {
                                                                    centerToolbarLayout2.setVisible(false);
                                                                    break;
                                                                }
                                                                break;
                                                            case 106:
                                                                BottomToolbarLayout bottomToolbarLayout3 = this.mBottomToolBar;
                                                                if (bottomToolbarLayout3 != null) {
                                                                    bottomToolbarLayout3.updateBuffer(args.getInt("percent"));
                                                                }
                                                                BottomProgressbarLayout bottomProgressbarLayout3 = this.mBottomProgressBar;
                                                                if (bottomProgressbarLayout3 != null) {
                                                                    bottomProgressbarLayout3.updateBuffer(args.getInt("percent"));
                                                                    break;
                                                                }
                                                                break;
                                                            case 107:
                                                                CenterToolbarLayout centerToolbarLayout3 = this.mCenterToolBar;
                                                                if (centerToolbarLayout3 != null) {
                                                                    centerToolbarLayout3.setVisible(!this.mSpeedControlPanel.isShowing());
                                                                    break;
                                                                }
                                                                break;
                                                            case 108:
                                                                this.mIsLoading = false;
                                                                if (iVideoPluginEvent.getArgs() != null) {
                                                                    i = iVideoPluginEvent.getArgs().getInt("duration");
                                                                }
                                                                BottomToolbarLayout bottomToolbarLayout4 = this.mBottomToolBar;
                                                                if (bottomToolbarLayout4 != null) {
                                                                    bottomToolbarLayout4.setVideoDuration(i);
                                                                }
                                                                showToolBar(true);
                                                                break;
                                                            default:
                                                                switch (type) {
                                                                    case 202:
                                                                        this.mIsFullScreen = args.getBoolean("fullscreen");
                                                                        this.mOrientation = args.getInt("orientation");
                                                                        TopToolbarLayout topToolbarLayout = this.mTopToolBar;
                                                                        if (topToolbarLayout != null) {
                                                                            topToolbarLayout.invalidate(getContext(), getPluginMainContainer(), args);
                                                                            this.mTopToolBar.setFullScreen(this.mIsFullScreen);
                                                                        }
                                                                        CenterToolbarLayout centerToolbarLayout4 = this.mCenterToolBar;
                                                                        if (centerToolbarLayout4 != null) {
                                                                            centerToolbarLayout4.setFullScreen(this.mIsFullScreen);
                                                                        }
                                                                        BottomToolbarLayout bottomToolbarLayout5 = this.mBottomToolBar;
                                                                        if (bottomToolbarLayout5 != null) {
                                                                            bottomToolbarLayout5.invalidate(getContext(), getPluginMainContainer(), args);
                                                                            this.mBottomToolBar.setFullScreen(this.mIsFullScreen);
                                                                        }
                                                                        RightToolbarLayout rightToolbarLayout = this.mRightToolBar;
                                                                        if (rightToolbarLayout != null) {
                                                                            rightToolbarLayout.invalidate(getContext(), getPluginMainContainer(), args);
                                                                            this.mRightToolBar.setFullScreen(this.mIsFullScreen);
                                                                        }
                                                                        IVideoSpeedControlPanel iVideoSpeedControlPanel = this.mSpeedControlPanel;
                                                                        if (iVideoSpeedControlPanel != null) {
                                                                            iVideoSpeedControlPanel.dismiss();
                                                                        }
                                                                        ResolutionPanel resolutionPanel = this.mResolutionPanel;
                                                                        if (resolutionPanel != null) {
                                                                            resolutionPanel.dismiss();
                                                                            break;
                                                                        }
                                                                        break;
                                                                    case 203:
                                                                        this.mShowStateEntity = (VideoModelWrap) args.getSerializable("showState");
                                                                        updateBarShowState();
                                                                        break;
                                                                    case 204:
                                                                        this.mBarEnableShow = false;
                                                                        this.mShowReplayButton = false;
                                                                        this.mForceShowStartButton = true;
                                                                        CenterToolbarLayout centerToolbarLayout5 = this.mCenterToolBar;
                                                                        if (centerToolbarLayout5 != null) {
                                                                            centerToolbarLayout5.reset();
                                                                        }
                                                                        BottomToolbarLayout bottomToolbarLayout6 = this.mBottomToolBar;
                                                                        if (bottomToolbarLayout6 != null) {
                                                                            bottomToolbarLayout6.reset();
                                                                        }
                                                                        BottomProgressbarLayout bottomProgressbarLayout4 = this.mBottomProgressBar;
                                                                        if (bottomProgressbarLayout4 != null) {
                                                                            bottomProgressbarLayout4.reset();
                                                                        }
                                                                        showToolBar(false);
                                                                        break;
                                                                }
                                                        }
                                                    } else {
                                                        this.mCurrentResolution = null;
                                                        this.mSupportResolutions = null;
                                                        updateBarShowState();
                                                    }
                                                } else {
                                                    Serializable serializable = args.getSerializable("resolution");
                                                    if (serializable != null) {
                                                        this.mCurrentResolution = (Resolution) serializable;
                                                    }
                                                    Object serializable2 = args.getSerializable("supported_resolutions");
                                                    if (serializable2 != null) {
                                                        this.mSupportResolutions = (VideoResolutionHelper.ResolutionInfo[]) serializable2;
                                                    }
                                                    updateBarShowState();
                                                }
                                            } else {
                                                this.mIsPlaying = false;
                                                this.mBarEnableShow = true;
                                                this.mIsToolBarShow = true;
                                                this.mShowReplayButton = true;
                                                updatePlayState();
                                                updateBarShowState();
                                                cancelDismissToolbar();
                                            }
                                        } else {
                                            this.mIsPlaying = false;
                                            this.mBarEnableShow = true;
                                            this.mIsToolBarShow = true;
                                            updatePlayState();
                                            updateBarShowState();
                                            cancelDismissToolbar();
                                        }
                                    } else {
                                        updateBarShowState();
                                    }
                                } else if (this.mIsLockScreen) {
                                    return true;
                                }
                            } else if (!isViewReady()) {
                                initView();
                                return true;
                            }
                        } else {
                            float f = args.getFloat("speed", 1.0f);
                            if (this.mSpeedControlPanel.getSpeed() != f) {
                                this.mSpeedControlPanel.setSpeed(f);
                            }
                            this.mBottomToolBar.setSpeedLabel(this.mSpeedControlPanel.getLabel());
                        }
                    } else if (args.containsKey("position") && "seekGesture".equals(args.getString("seekFrom", null))) {
                        int i2 = args.getInt("position");
                        this.mBottomToolBar.setProgress(i2);
                        this.mBottomProgressBar.setProgress(i2);
                    }
                } else {
                    CenterToolbarLayout centerToolbarLayout6 = this.mCenterToolBar;
                    if (centerToolbarLayout6 != null) {
                        centerToolbarLayout6.reset();
                    }
                    BottomToolbarLayout bottomToolbarLayout7 = this.mBottomToolBar;
                    if (bottomToolbarLayout7 != null) {
                        bottomToolbarLayout7.reset();
                    }
                    BottomProgressbarLayout bottomProgressbarLayout5 = this.mBottomProgressBar;
                    if (bottomProgressbarLayout5 != null) {
                        bottomProgressbarLayout5.reset();
                    }
                    this.mIsLoading = false;
                    this.mIsPlaying = false;
                    showToolBar(true);
                }
            } else {
                int i3 = args.getInt("position");
                int i4 = args.getInt("duration");
                BottomToolbarLayout bottomToolbarLayout8 = this.mBottomToolBar;
                if (bottomToolbarLayout8 != null) {
                    bottomToolbarLayout8.updateTime(i3, i4);
                }
                BottomProgressbarLayout bottomProgressbarLayout6 = this.mBottomProgressBar;
                if (bottomProgressbarLayout6 != null) {
                    bottomProgressbarLayout6.updateTime(i3, i4);
                }
            }
        }
        return super.handleVideoEvent(iVideoPluginEvent);
    }

    public void reportPlayOrPauseBtnClick(boolean z, boolean z2) {
        String controlName;
        if (z) {
            if (z2) {
                controlName = VideoEvents.ControlType.REPLAY.getControlName();
            } else {
                controlName = VideoEvents.ControlType.PLAY.getControlName();
            }
        } else {
            controlName = VideoEvents.ControlType.PAUSE.getControlName();
        }
        TTBaseVideoController tTBaseVideoController = getTTBaseVideoController();
        if (tTBaseVideoController != null) {
            tTBaseVideoController.getVideoReporter().reportVideoButtonTapControl(controlName, null);
        }
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2) {
        ResolutionPanel resolutionPanel;
        VideoModelWrap videoModelWrap;
        IVideoSpeedControlPanel iVideoSpeedControlPanel = this.mSpeedControlPanel;
        if ((iVideoSpeedControlPanel != null && iVideoSpeedControlPanel.isShowing()) || ((resolutionPanel = this.mResolutionPanel) != null && resolutionPanel.isShowing())) {
            IVideoSpeedControlPanel iVideoSpeedControlPanel2 = this.mSpeedControlPanel;
            if (iVideoSpeedControlPanel2 != null) {
                iVideoSpeedControlPanel2.dismiss();
            }
            ResolutionPanel resolutionPanel2 = this.mResolutionPanel;
            if (resolutionPanel2 != null) {
                resolutionPanel2.dismiss();
                return;
            }
            return;
        }
        if (num == null || 1 != num.intValue() || (videoModelWrap = this.mShowStateEntity) == null || !videoModelWrap.enableProgressGesture) {
            return;
        }
        this.mCenterToolBarIsVisibleBeforeHorizontalScroll = Boolean.valueOf(this.mCenterToolBar.isVisible());
        this.mCenterToolBar.setVisible(false);
    }
}
