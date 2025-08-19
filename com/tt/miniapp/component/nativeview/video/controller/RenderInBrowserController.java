package com.tt.miniapp.component.nativeview.video.controller;

import X.C0XNK;
import X.C1077710e2g;
import android.os.Trace;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RenderInBrowserController extends BaseVideoViewController {
    public final VideoComponent component;

    public final VideoComponent getComponent() {
        return this.component;
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void exitFullScreen(VideoEvents.OnVideoLogicEvent.Action action) {
        AbsoluteLayout viewParent;
        Intrinsics.checkNotNullParameter(action, "action");
        if (!isFullScreen() && !isMediaKeepFullScreen()) {
            return;
        }
        super.exitFullScreen(action);
        ((MediaService) getAppContext().getService(MediaService.class)).exitFullScreen(getVideoView());
        if ((getVideoView() instanceof NativeVideoView) && (viewParent = ((NativeVideoView) getVideoView()).getViewParent()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getVideoView(), this.mBeforeFullScreenLayoutLp);
            final ViewTreeObserver viewTreeObserver = viewParent.getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: com.tt.miniapp.component.nativeview.video.controller.RenderInBrowserController.exitFullScreen.1
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        return com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
                    }

                    public boolean com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___() {
                        RenderInBrowserController.this.notifyVideoPluginEvent(new VideoCommonEvent(209));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        return true;
                    }

                    public static boolean com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(ViewTreeObserverOnPreDrawListenerC2434771 viewTreeObserverOnPreDrawListenerC2434771) {
                        boolean zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___ = viewTreeObserverOnPreDrawListenerC2434771.com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___();
                        if (!zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___) {
                            String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC2434771.class.getName());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("predraw false ");
                            sb.append(strCheckClassName);
                            Trace.beginSection(StringBuilderCache.release(sb));
                            OnPreDrawLancet.cancelCount++;
                            C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("predraw false ");
                            sb2.append(strCheckClassName);
                            ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                            if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                                OnPreDrawLancet.cancelCount = 0;
                                int i = OnPreDrawLancet.reportCount;
                                OnPreDrawLancet.reportCount = i + 1;
                                if (i % ReportExperiment.MASK_REPORT == 0) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("OnPreDrawLancet ");
                                    sb3.append(strCheckClassName);
                                    Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                                    FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                                }
                            }
                            Trace.endSection();
                            return zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___;
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$exitFullScreen$1__onPreDraw$___twin___;
                    }
                });
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RenderInBrowserController(NativeVideoView videoView, VideoComponent component) {
        super(videoView, component.getMiniAppContext());
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(component, "component");
        this.component = component;
        applyTagPrefix(videoView.getVideoModel().tagPrefix);
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        int iInnerGetBufferingUpdatePercent = innerGetBufferingUpdatePercent(i);
        super.onBufferingUpdate(tTVideoEngine, iInnerGetBufferingUpdatePercent);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoBufferProgress(iInnerGetBufferingUpdatePercent));
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void interceptFullScreen(boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
        Event onVideoExitFullscreenChange;
        Intrinsics.checkNotNullParameter(action, "action");
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(action));
        VideoView.EventSubscriber eventsSubscriber = getEventsSubscriber();
        if (z) {
            onVideoExitFullscreenChange = new VideoEvents.OnVideoRequestFullscreenChange();
        } else {
            onVideoExitFullscreenChange = new VideoEvents.OnVideoExitFullscreenChange();
        }
        eventsSubscriber.onEvent(onVideoExitFullscreenChange);
        if (z) {
            setZIndex(999999);
            enterFullScreen(getVideoView().getVideoModel().direction, VideoEvents.OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS, false);
        } else {
            exitFullScreen(VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS);
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnOperateVideoFullscreenDivChange(z));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void enterFullScreen(int i, VideoEvents.OnVideoLogicEvent.Action action, boolean z) {
        final ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(action, "action");
        super.enterFullScreen(i, action, z);
        MediaService mediaService = (MediaService) getAppContext().getService(MediaService.class);
        if (i != 0) {
            if (i != 90) {
                mediaService.enterFullScreen(getVideoView(), MediaService.ScreenOrientation.LANDSCAPE, z);
            } else {
                mediaService.enterFullScreen(getVideoView(), MediaService.ScreenOrientation.REVERSE_LANDSCAPE, z);
            }
        } else {
            mediaService.enterFullScreen(getVideoView(), MediaService.ScreenOrientation.PORTRAIT, z);
        }
        ViewGroup.LayoutParams layoutParams = getVideoView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
        this.mBeforeFullScreenLayoutLp = layoutParams;
        if (!(getVideoView() instanceof NativeVideoView) || (viewTreeObserver = ((NativeVideoView) getVideoView()).getViewParent().getViewTreeObserver()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.component.nativeview.video.controller.RenderInBrowserController.enterFullScreen.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int renderWidth;
                int renderHeight;
                AppbrandSinglePage page = RenderInBrowserController.this.getComponent().getPage();
                if (page != null) {
                    renderWidth = page.getRenderWidth();
                    renderHeight = page.getRenderHeight();
                } else {
                    renderWidth = 0;
                    renderHeight = 0;
                }
                AbsoluteLayout.LayoutParams layoutParams2 = new AbsoluteLayout.LayoutParams(new ViewGroup.LayoutParams(renderWidth, renderHeight));
                layoutParams2.x = 0;
                layoutParams2.y = 0;
                RenderInBrowserController renderInBrowserController = RenderInBrowserController.this;
                layoutParams2.zIndex = renderInBrowserController.mZIndex;
                layoutParams2.isFullScreen = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(renderInBrowserController.getVideoView(), layoutParams2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: com.tt.miniapp.component.nativeview.video.controller.RenderInBrowserController.enterFullScreen.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                return com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(this);
            }

            public boolean com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___() {
                RenderInBrowserController.this.notifyVideoPluginEvent(new VideoCommonEvent(209));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                return true;
            }

            public static boolean com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2_com_ss_android_ugc_aweme_lancet_OnPreDrawLancet_onPreDraw(AnonymousClass2 anonymousClass2) {
                boolean zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___ = anonymousClass2.com_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___();
                if (!zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___) {
                    String strCheckClassName = OnPreDrawLancet.checkClassName(AnonymousClass2.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i2 = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i2 + 1;
                        if (i2 % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___;
                }
                OnPreDrawLancet.cancelCount = 0;
                return zCom_tt_miniapp_component_nativeview_video_controller_RenderInBrowserController$enterFullScreen$2__onPreDraw$___twin___;
            }
        });
    }
}
