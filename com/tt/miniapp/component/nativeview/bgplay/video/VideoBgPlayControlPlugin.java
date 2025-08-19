package com.tt.miniapp.component.nativeview.bgplay.video;

import X.C0XNL;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.component.nativeview.bgplay.view.BgPlayFloatLayout;
import com.tt.miniapp.video.plugin.base.BaseVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class VideoBgPlayControlPlugin extends BaseVideoPlugin {
    public static final Companion Companion = new Companion();
    public final VideoBgPlayWindow bgPlayWindow;
    public final Handler handler;
    public final Runnable hidePlayControlRunnable;
    public boolean isPlaying;
    public ImageView playControlBtn;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public int getPluginType() {
        return 210;
    }

    public final VideoBgPlayWindow getBgPlayWindow() {
        return this.bgPlayWindow;
    }

    private final void initView() {
        BgPlayFloatLayout floatViewRoot = this.bgPlayWindow.getFloatViewRoot();
        if (floatViewRoot == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatViewRoot, R.id.q1__res_0x7f0a70c8);
        this.playControlBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(floatViewRoot, R.id.q1_);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin.initView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1__onClick$___twin___(View view) {
                ImageView imageView = VideoBgPlayControlPlugin.this.playControlBtn;
                if (imageView != null && imageView.getVisibility() == 0) {
                    ImageView imageView2 = VideoBgPlayControlPlugin.this.playControlBtn;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                        return;
                    }
                    return;
                }
                ImageView imageView3 = VideoBgPlayControlPlugin.this.playControlBtn;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                VideoBgPlayControlPlugin videoBgPlayControlPlugin = VideoBgPlayControlPlugin.this;
                QmiHandler.removeCallbacks2(videoBgPlayControlPlugin.handler, videoBgPlayControlPlugin.hidePlayControlRunnable);
                VideoBgPlayControlPlugin videoBgPlayControlPlugin2 = VideoBgPlayControlPlugin.this;
                videoBgPlayControlPlugin2.handler.postDelayed(videoBgPlayControlPlugin2.hidePlayControlRunnable, PageSessionHandleDelay.DEFAULT);
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434581 viewOnClickListenerC2434581, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434581, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2434581.getClass().getName());
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434581, view);
                }
            }

            public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434581 viewOnClickListenerC2434581, View view) {
                String simpleName;
                viewOnClickListenerC2434581.com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434581.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.vi.VideoBgPlayControlPlugin$initView$1", "com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ImageView imageView = this.playControlBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin.initView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2__onClick$___twin___(View view) {
                    if (VideoBgPlayControlPlugin.this.isPlaying) {
                        BdpLogger.i("video_BgPlay_ControlPlugin", "on playBtn click, pause play");
                        VideoBgPlayControlPlugin.this.getBgPlayWindow().pauseVideo(2);
                        ImageView imageView2 = VideoBgPlayControlPlugin.this.playControlBtn;
                        if (imageView2 != null) {
                            imageView2.setImageDrawable(imageView2.getContext().getDrawable(R.drawable.__res_0x7f08463b));
                            return;
                        }
                        return;
                    }
                    BdpLogger.i("video_BgPlay_ControlPlugin", "on playBtn click, start play");
                    VideoBgPlayControlPlugin.this.getBgPlayWindow().startVideo(2);
                    ImageView imageView3 = VideoBgPlayControlPlugin.this.playControlBtn;
                    if (imageView3 == null) {
                        return;
                    }
                    imageView3.setImageDrawable(imageView3.getContext().getDrawable(R.drawable.__res_0x7f08463a));
                }

                public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434592 viewOnClickListenerC2434592, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434592, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2434592.getClass().getName());
                        com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434592, view);
                    }
                }

                public static void com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434592 viewOnClickListenerC2434592, View view) {
                    String simpleName;
                    viewOnClickListenerC2434592.com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2434592.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.bgp.vi.VideoBgPlayControlPlugin$initView$2", "com_tt_miniapp_component_nativeview_bgplay_video_VideoBgPlayControlPlugin$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public VideoBgPlayControlPlugin(VideoBgPlayWindow bgPlayWindow) {
        Intrinsics.checkNotNullParameter(bgPlayWindow, "bgPlayWindow");
        this.bgPlayWindow = bgPlayWindow;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoBgPlayControlPlugin_<init>_handler");
        this.handler = transmitHandler;
        this.hidePlayControlRunnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin$hidePlayControlRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView = this.this$0.playControlBtn;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
        };
        initView();
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPlugin, com.tt.miniapp.video.plugin.base.IVideoPlugin
    public boolean handleVideoEvent(IVideoPluginEvent iVideoPluginEvent) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (DebugUtil.DEBUGLOG) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleVideoEvent, ");
            if (iVideoPluginEvent != null) {
                numValueOf2 = Integer.valueOf(iVideoPluginEvent.getType());
            }
            sb.append(numValueOf2);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d("video_BgPlay_ControlPlugin", objArr);
        }
        if (iVideoPluginEvent != null && (numValueOf = Integer.valueOf(iVideoPluginEvent.getType())) != null) {
            if (numValueOf.intValue() == 103) {
                this.isPlaying = true;
                this.bgPlayWindow.onVideoBgPlayStart();
                this.handler.post(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin.handleVideoEvent.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = VideoBgPlayControlPlugin.this.playControlBtn;
                        if (imageView != null) {
                            imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.__res_0x7f08463a));
                        }
                    }
                });
                QmiHandler.removeCallbacks2(this.handler, this.hidePlayControlRunnable);
                this.handler.postDelayed(this.hidePlayControlRunnable, PageSessionHandleDelay.DEFAULT);
            } else if (numValueOf.intValue() != 104 && numValueOf.intValue() != 102) {
                if (numValueOf.intValue() == 111) {
                    this.isPlaying = true;
                    this.bgPlayWindow.onVideoBgPlaying();
                    return false;
                }
            } else {
                this.isPlaying = false;
                this.bgPlayWindow.onVideoBgPlayPause();
                QmiHandler.removeCallbacks2(this.handler, this.hidePlayControlRunnable);
                this.handler.post(new Runnable() { // from class: com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayControlPlugin.handleVideoEvent.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = VideoBgPlayControlPlugin.this.playControlBtn;
                        if (imageView != null) {
                            imageView.setImageDrawable(imageView.getContext().getDrawable(R.drawable.__res_0x7f08463b));
                        }
                    }
                });
                return false;
            }
        }
        return false;
    }
}
