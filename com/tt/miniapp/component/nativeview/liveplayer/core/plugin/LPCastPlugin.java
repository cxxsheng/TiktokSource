package com.tt.miniapp.component.nativeview.liveplayer.core.plugin;

import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener;
import com.tt.miniapp.cast.widget.CastTvImageView;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPluginHost;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.ILivePlayerPluginEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpLogger;
import com.tt.miniapp.util.WeakHandler;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.plugin.feature.cast.CastMaskLayout;
import com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener;
import defpackage.v2;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LPCastPlugin extends BaseLivePlayerPlugin implements VideoGestureSupportViewGroup.GestureCallback, WeakHandler.IHandler {
    public static final Companion Companion = new Companion();
    public boolean controlBtn;
    public boolean isShowingBtn;
    public LPCastPlugin$mCastDialogListener$1 mCastDialogListener;
    public CastMaskLayout mCastMaskLayout;
    public CastTvImageView mCastTvBtn;
    public final WeakHandler mHandler;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public boolean defaultVisibility() {
        return true;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public int getPluginType() {
        return 17;
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionUpOrCancel(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onDoubleTap() {
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onScroll(Integer num, MotionEvent motionEvent, MotionEvent motionEvent2) {
    }

    private final void cancelAutoDismiss() {
        QmiHandler.removeMessages2(this.mHandler, 101);
    }

    @Override // com.tt.miniapp.video.core.VideoGestureSupportViewGroup.GestureCallback
    public void onActionDown() {
        if (this.isShowingBtn) {
            showCastBtn(false);
        } else {
            showCastBtn(true);
        }
    }

    private final void autoDismiss() {
        QmiHandler.removeMessages2(this.mHandler, 101);
        Message messageObtainMessage = this.mHandler.obtainMessage(101);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mHandler.obtainMessage(MSG_PLUGIN_DISMISS)");
        this.mHandler.sendMessageDelayed(messageObtainMessage, PageSessionHandleDelay.DEFAULT);
    }

    private final void initCastMaskLayout() {
        boolean zIsFullScreen;
        ViewGroup viewGroup;
        BaseLivePlayerController baseLivePlayerController;
        ILivePlayerPluginHost host = getHost();
        CastMaskLayout castMaskLayout = null;
        if ((host instanceof BaseLivePlayerController) && (baseLivePlayerController = (BaseLivePlayerController) host) != null) {
            zIsFullScreen = baseLivePlayerController.isFullScreen();
        } else {
            zIsFullScreen = false;
        }
        CastMaskLayout castMaskLayout2 = new CastMaskLayout(getContext(), Boolean.valueOf(zIsFullScreen), "CAST_MASK_TYPE_LIVE");
        this.mCastMaskLayout = castMaskLayout2;
        castMaskLayout2.setOnCastMaskUIListener(new SimpleOnCastMaskUIListener() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPCastPlugin.initCastMaskLayout.1
            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
            public void onFullScreenBackBtnClick() {
                ILivePlayerPluginHost host2 = LPCastPlugin.this.getHost();
                if (host2 != null) {
                    host2.execCommand(2010, (LivePlayerFEAction) null);
                }
            }

            @Override // com.tt.miniapp.video.plugin.feature.cast.SimpleOnCastMaskUIListener, com.tt.miniapp.video.plugin.feature.cast.IOnCastMaskUIListener
            public void onExitCastBtnClick(long j) {
                LPCastPlugin.this.showCastMaskLayout(false);
                ILivePlayerPluginHost host2 = LPCastPlugin.this.getHost();
                if (host2 != null) {
                    host2.execCommand(2007, (LivePlayerFEAction) null);
                }
            }
        });
        CastMaskLayout castMaskLayout3 = this.mCastMaskLayout;
        if (castMaskLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
            castMaskLayout3 = null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(castMaskLayout3, layoutParams);
        CastMaskLayout castMaskLayout4 = this.mCastMaskLayout;
        if (castMaskLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
            castMaskLayout4 = null;
        }
        castMaskLayout4.setVisibility(8);
        View pluginRootView = getPluginRootView();
        if ((pluginRootView instanceof ViewGroup) && (viewGroup = (ViewGroup) pluginRootView) != null) {
            CastMaskLayout castMaskLayout5 = this.mCastMaskLayout;
            if (castMaskLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
            } else {
                castMaskLayout = castMaskLayout5;
            }
            viewGroup.addView(castMaskLayout);
        }
    }

    @Override // com.tt.miniapp.util.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null && message.what == 101) {
            showCastBtn(false);
            cancelAutoDismiss();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public View inflatePluginRootView(VideoGestureSupportViewGroup videoGestureSupportViewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24f6, videoGestureSupportViewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(\n …ontainer, false\n        )");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPCastPlugin$mCastDialogListener$1] */
    public LPCastPlugin(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LPCastPlugin_<init>_mHandler");
        this.mHandler = weakHandler;
        this.controlBtn = true;
        this.mCastDialogListener = new SimpleCastManagerDialogStateChangedListener() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPCastPlugin$mCastDialogListener$1
            public final BaseLivePlayerController controller;
            public final LivePlayerMpLogger mpLogger;

            public final BaseLivePlayerController getController() {
                return this.controller;
            }

            public final LivePlayerMpLogger getMpLogger() {
                return this.mpLogger;
            }

            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onDialogShow() {
                String playUrl;
                super.onDialogShow();
                LivePlayerMpLogger livePlayerMpLogger = this.mpLogger;
                if (livePlayerMpLogger != null) {
                    BaseLivePlayerController baseLivePlayerController = this.controller;
                    if (baseLivePlayerController != null) {
                        playUrl = baseLivePlayerController.getPlayUrl();
                    } else {
                        playUrl = null;
                    }
                    livePlayerMpLogger.onCastPlay(playUrl);
                }
            }

            {
                BaseLivePlayerController baseLivePlayerController;
                BaseLivePlayerController baseLivePlayerController2;
                ILivePlayerPluginHost host = this.this$0.getHost();
                LivePlayerMpLogger mpLogger = null;
                if (host instanceof BaseLivePlayerController) {
                    baseLivePlayerController = (BaseLivePlayerController) host;
                } else {
                    baseLivePlayerController = null;
                }
                this.controller = baseLivePlayerController;
                ILivePlayerPluginHost host2 = this.this$0.getHost();
                if ((host2 instanceof BaseLivePlayerController) && (baseLivePlayerController2 = (BaseLivePlayerController) host2) != null) {
                    mpLogger = baseLivePlayerController2.getMpLogger();
                }
                this.mpLogger = mpLogger;
            }

            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onCastDevicesSelected(CastInfo castInfo) {
                Intrinsics.checkNotNullParameter(castInfo, "castInfo");
                CastMaskLayout castMaskLayout = this.this$0.mCastMaskLayout;
                if (castMaskLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
                    castMaskLayout = null;
                }
                castMaskLayout.registerListener();
                CastMaskLayout castMaskLayout2 = this.this$0.mCastMaskLayout;
                if (castMaskLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
                    castMaskLayout2 = null;
                }
                castMaskLayout2.uiSetCastInfoAndUpdateView(castInfo);
                this.this$0.showCastMaskLayout(true);
                ILivePlayerPluginHost host = this.this$0.getHost();
                if (host != null) {
                    host.execCommand(2007, (LivePlayerFEAction) null);
                }
            }

            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onDialogDismiss(boolean z) {
                BaseLivePlayerController baseLivePlayerController;
                if (!z && (baseLivePlayerController = this.controller) != null) {
                    LPCastPlugin lPCastPlugin = this.this$0;
                    if (baseLivePlayerController.isPlaying()) {
                        ILivePlayerPluginHost host = lPCastPlugin.getHost();
                        if (host != null) {
                            host.execCommand(2007, (LivePlayerFEAction) null);
                            return;
                        }
                        return;
                    }
                    ILivePlayerPluginHost host2 = lPCastPlugin.getHost();
                    if (host2 == null) {
                        return;
                    }
                    host2.execCommand(2008, (LivePlayerFEAction) null);
                }
            }
        };
    }

    private final void showCastBtn(boolean z) {
        boolean z2;
        if (this.isShowingBtn == z) {
            return;
        }
        int i = 0;
        if (z && this.controlBtn) {
            z2 = true;
        } else {
            z2 = false;
        }
        CastTvImageView castTvImageView = this.mCastTvBtn;
        if (castTvImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastTvBtn");
            castTvImageView = null;
        }
        if (!z2) {
            i = 4;
        }
        castTvImageView.setVisibility(i);
        this.isShowingBtn = z2;
        if (z2) {
            autoDismiss();
        } else {
            cancelAutoDismiss();
        }
    }

    public final void showCastMaskLayout(boolean z) {
        CastTvImageView castTvImageView = null;
        if (z) {
            CastMaskLayout castMaskLayout = this.mCastMaskLayout;
            if (castMaskLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
                castMaskLayout = null;
            }
            castMaskLayout.setVisibility(0);
            CastTvImageView castTvImageView2 = this.mCastTvBtn;
            if (castTvImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCastTvBtn");
            } else {
                castTvImageView = castTvImageView2;
            }
            castTvImageView.setVisibility(8);
            return;
        }
        CastMaskLayout castMaskLayout2 = this.mCastMaskLayout;
        if (castMaskLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
            castMaskLayout2 = null;
        }
        castMaskLayout2.setVisibility(8);
        CastTvImageView castTvImageView3 = this.mCastTvBtn;
        if (castTvImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastTvBtn");
        } else {
            castTvImageView = castTvImageView3;
        }
        castTvImageView.setVisibility(0);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.ILivePlayerPlugin
    public boolean handleLivePlayerEvent(ILivePlayerPluginEvent iLivePlayerPluginEvent) {
        Bundle args;
        LivePlayerModel livePlayerModel;
        if (iLivePlayerPluginEvent == null) {
            return false;
        }
        int action = iLivePlayerPluginEvent.getAction();
        CastMaskLayout castMaskLayout = null;
        if (action != 201) {
            if (action != 202) {
                if (action == 701 && (args = iLivePlayerPluginEvent.getArgs()) != null) {
                    Serializable serializable = args.getSerializable("MODEL_SHOW_STATE");
                    if (!(serializable instanceof LivePlayerModel) || (livePlayerModel = (LivePlayerModel) serializable) == null) {
                        return false;
                    }
                    if (livePlayerModel.hasShowCastingButton) {
                        boolean z = livePlayerModel.showCastingButton;
                        this.controlBtn = z;
                        showCastBtn(z);
                        notifyPluginVisibilityChanged(this.controlBtn);
                    } else {
                        notifyPluginVisibilityChanged(false);
                        return false;
                    }
                }
                return false;
            }
            CastMaskLayout castMaskLayout2 = this.mCastMaskLayout;
            if (castMaskLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
            } else {
                castMaskLayout = castMaskLayout2;
            }
            castMaskLayout.uiSetFullScreen(Boolean.FALSE);
            return false;
        }
        CastMaskLayout castMaskLayout3 = this.mCastMaskLayout;
        if (castMaskLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastMaskLayout");
        } else {
            castMaskLayout = castMaskLayout3;
        }
        castMaskLayout.uiSetFullScreen(Boolean.TRUE);
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPlugin
    public void initPluginView(View rootView) {
        VideoGestureSupportViewGroup pluginMainContainer;
        ArrayList<VideoGestureSupportViewGroup.GestureCallback> gestureCallbacks;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.q8l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.microapp_m_video_cast)");
        this.mCastTvBtn = (CastTvImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        showCastBtn(true);
        initCastMaskLayout();
        CastTvImageView castTvImageView = this.mCastTvBtn;
        if (castTvImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCastTvBtn");
            castTvImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(castTvImageView, new View.OnClickListener() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.plugin.LPCastPlugin.initPluginView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1__onClick$___twin___(View view) {
                BaseLivePlayerController baseLivePlayerController;
                Integer componentID;
                ILivePlayerPluginHost host = LPCastPlugin.this.getHost();
                if ((host instanceof BaseLivePlayerController) && (baseLivePlayerController = (BaseLivePlayerController) host) != null && (componentID = baseLivePlayerController.getComponentID()) != null) {
                    int iIntValue = componentID.intValue();
                    MiniAppContext hostMiniAppContext = baseLivePlayerController.getHostMiniAppContext();
                    boolean zIsFullScreen = baseLivePlayerController.isFullScreen();
                    CastInfo.Builder builder = new CastInfo.Builder();
                    builder.setCastVideoType(-102);
                    builder.setStartCastProgress(0L);
                    builder.setMediaType(0);
                    builder.setIsLocalFile(false);
                    builder.setVideoComponentID(String.valueOf(iIntValue));
                    builder.setVideoUrl(baseLivePlayerController.getPlayUrl());
                    ByteCastSourceManager.showCastDeviceDialog(hostMiniAppContext, zIsFullScreen, builder, true, LPCastPlugin.this.mCastDialogListener, null, null);
                }
            }

            public static void com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2434681 viewOnClickListenerC2434681, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434681, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2434681.getClass().getName());
                    com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2434681, view);
                }
            }

            public static void com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2434681 viewOnClickListenerC2434681, View view) {
                String simpleName;
                viewOnClickListenerC2434681.com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2434681.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.co.plu.LPCastPlugin$initPluginView$1", "com_tt_miniapp_component_nativeview_liveplayer_core_plugin_LPCastPlugin$initPluginView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ILivePlayerPluginHost host = getHost();
        if (host != null && (pluginMainContainer = host.getPluginMainContainer()) != null && (gestureCallbacks = pluginMainContainer.getGestureCallbacks()) != null) {
            gestureCallbacks.add(this);
        }
    }
}
