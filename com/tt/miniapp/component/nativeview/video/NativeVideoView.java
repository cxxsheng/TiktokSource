package com.tt.miniapp.component.nativeview.video;

import X.C0XNL;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.ComponentSignatureEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.controller.BaseVideoViewController;
import com.tt.miniapp.video.console.VideoConsole;
import com.tt.miniapp.video.core.PluginVideoController;
import com.tt.miniapp.video.event.VideoModelWrapExtKt;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.plugin.feature.watermark.WaterMarkLayout;
import com.tt.miniapp.video.plugin.feature.watermark.WaterMarkPlugin;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class NativeVideoView extends VideoView {
    public static final Companion Companion = new Companion();
    public final VideoComponent mVideoComponent;
    public ViewGroup parentView;
    public VideoBgPlayWindow videoBgPlayWindow;
    public final AbsoluteLayout viewParent;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_video_NativeVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.video.VideoView, com.tt.miniapp.video.patchad.PatchAdVideoView, com.tt.miniapp.video.TTVideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_video_NativeVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void onVideoSizeChanged(int i, int i2, int i3, int i4) {
    }

    public final VideoComponent getMVideoComponent() {
        return this.mVideoComponent;
    }

    public final ViewGroup getParentView() {
        return this.parentView;
    }

    public final VideoBgPlayWindow getVideoBgPlayWindow() {
        return this.videoBgPlayWindow;
    }

    public final AbsoluteLayout getViewParent() {
        return this.viewParent;
    }

    @Override // com.tt.miniapp.video.TTVideoView
    public PluginVideoController createVideoController() {
        return BaseVideoViewController.Companion.getImpl(this, this.mVideoComponent);
    }

    public final String getConsoleMsg() {
        return getVideoController().getConsoleMsg();
    }

    public String getVideoId() {
        return String.valueOf(this.mVideoComponent.getComponentId());
    }

    public VideoBgPlayWindow initVideoBgPlayWindow() {
        return new VideoBgPlayWindow(getAppContext(), this);
    }

    public boolean isLandScape() {
        if (getWidth() > getHeight()) {
            return true;
        }
        return false;
    }

    public final void releaseBgPlay() {
        VideoBgPlayWindow videoBgPlayWindow = this.videoBgPlayWindow;
        if (videoBgPlayWindow != null) {
            videoBgPlayWindow.release();
        }
        this.videoBgPlayWindow = null;
    }

    public int getVideoHeight() {
        VideoConsole videoConsole;
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null && (videoConsole = videoController.mVideoConsole) != null) {
            return videoConsole.getHeight();
        }
        return 0;
    }

    public int getVideoWidth() {
        VideoConsole videoConsole;
        PatchAdVideoController videoController = getVideoController();
        if (videoController != null && (videoConsole = videoController.mVideoConsole) != null) {
            return videoConsole.getWidth();
        }
        return 0;
    }

    @Override // com.tt.miniapp.component.nativeview.video.VideoView
    public void onViewResume() {
        VideoBgPlayWindow videoBgPlayWindow = this.videoBgPlayWindow;
        if (videoBgPlayWindow != null && videoBgPlayWindow.isVideoBgPlayShowing()) {
            BdpLogger.i(getTAG(), "video bg play scene , hide it");
            VideoBgPlayWindow videoBgPlayWindow2 = this.videoBgPlayWindow;
            if (videoBgPlayWindow2 != null) {
                videoBgPlayWindow2.hide();
                return;
            }
            return;
        }
        super.onViewResume();
    }

    public final void playInBackground() {
        VideoBgPlayWindow videoBgPlayWindow;
        RelativeLayout relativeLayoutM1071getRootView;
        if (!((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
            BdpLogger.i(getTAG(), "current app return foreground, not need bg play");
            return;
        }
        if (getMIsVideoPlayingBeforePause()) {
            BdpLogger.i(getTAG(), "video play before pause, playInBackground");
            if (this.videoBgPlayWindow == null) {
                this.videoBgPlayWindow = initVideoBgPlayWindow();
            }
            VideoBgPlayWindow videoBgPlayWindow2 = this.videoBgPlayWindow;
            Intrinsics.checkNotNull(videoBgPlayWindow2);
            videoBgPlayWindow2.show(isLandScape());
            WaterMarkPlugin waterMarkPlugin = (WaterMarkPlugin) getVideoController().findPlugin(211);
            if (waterMarkPlugin != null && (videoBgPlayWindow = this.videoBgPlayWindow) != null) {
                WaterMarkLayout waterMarkLayout = waterMarkPlugin.getWaterMarkLayout();
                if (waterMarkLayout != null) {
                    relativeLayoutM1071getRootView = waterMarkLayout.m1071getRootView();
                } else {
                    relativeLayoutM1071getRootView = null;
                }
                videoBgPlayWindow.addWaterMark(relativeLayoutM1071getRootView);
                return;
            }
            return;
        }
        BdpLogger.i(getTAG(), "video is not playing before pause , should not play bg");
    }

    public final void setVideoBgPlayWindow(VideoBgPlayWindow videoBgPlayWindow) {
        this.videoBgPlayWindow = videoBgPlayWindow;
    }

    public final void setParentView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.parentView = viewGroup;
    }

    public void addView(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.viewParent.addView(this);
        updateView(entity);
    }

    @Override // com.tt.miniapp.component.nativeview.video.VideoView
    public void updateView(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        startUpdateVideoModel(entity);
        ComponentSignatureEntity componentSignatureEntity = entity.signature;
        Bundle bundle = new Bundle();
        if (componentSignatureEntity != null) {
            bundle.putBoolean("enable", componentSignatureEntity.enable);
            bundle.putString(MiPushMessage.KEY_CONTENT, componentSignatureEntity.content);
            bundle.putString("color", componentSignatureEntity.color);
            bundle.putInt("position", componentSignatureEntity.position);
        } else {
            bundle.putBoolean("enable", false);
        }
        getVideoController().notifyPatchAdEvent(502, bundle);
        if (entity.enableDarkWaterMark) {
            getVideoController().notifyPatchAdEvent(503, new Bundle());
        } else {
            getVideoController().notifyPatchAdEvent(BuildConfig.VERSION_CODE, new Bundle());
        }
        updateViewPreference(entity);
    }

    public void updateViewPreference(VideoModelWrap entity) {
        int i;
        int i2;
        boolean z;
        boolean zIsRenderInBrowserEnabled;
        boolean z2;
        BaseWebView webView;
        Intrinsics.checkNotNullParameter(entity, "entity");
        VideoConsole videoConsole = getVideoController().mVideoConsole;
        ComponentPositionEntity componentPositionEntity = entity.position;
        if (componentPositionEntity != null) {
            i = componentPositionEntity.width;
        } else {
            i = 0;
        }
        videoConsole.setWidth(i);
        VideoConsole videoConsole2 = getVideoController().mVideoConsole;
        ComponentPositionEntity componentPositionEntity2 = entity.position;
        if (componentPositionEntity2 != null) {
            i2 = componentPositionEntity2.height;
        } else {
            i2 = 0;
        }
        videoConsole2.setHeight(i2);
        getVideoController().mVideoConsole.setHidden(entity.hidden);
        getVideoController().mVideoConsole.setComponentId(entity.videoComponentId);
        getVideoController().mVideoConsole.setDesensitizedSource(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getDesensitizedSource(entity)));
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof AbsoluteLayout.LayoutParams) && !((AbsoluteLayout.LayoutParams) layoutParams).isFullScreen) {
            z = true;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
            WebViewManager.IRender webViewRuntime = this.mVideoComponent.getWebViewRuntime();
            if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
                zIsRenderInBrowserEnabled = webView.isRenderInBrowserEnabled();
            } else {
                zIsRenderInBrowserEnabled = false;
            }
            if (entity.hasPosition && !zIsRenderInBrowserEnabled) {
                ComponentPositionEntity componentPositionEntity3 = entity.position;
                int i3 = componentPositionEntity3.left;
                int i4 = componentPositionEntity3.top;
                int webScrollX = i3 - this.viewParent.getWebScrollX();
                int webScrollY = i4 - this.viewParent.getWebScrollY();
                ComponentPositionEntity componentPositionEntity4 = entity.position;
                ((ViewGroup.LayoutParams) layoutParams2).height = componentPositionEntity4.height;
                ((ViewGroup.LayoutParams) layoutParams2).width = componentPositionEntity4.width;
                layoutParams2.x = webScrollX;
                layoutParams2.y = webScrollY;
                z2 = true;
            } else {
                z2 = false;
            }
            if (entity.hasFixed) {
                layoutParams2.isFixed = entity.fixed;
            }
            if (entity.hasZIndex) {
                layoutParams2.zIndex = entity.zIndex;
            } else if (z2) {
            }
            requestLayout();
        } else {
            z = false;
        }
        if (entity.hidden) {
            if (getVisibility() == 0) {
                setVisibility(8);
                pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_VISIBILITY_HIDE);
            }
        } else {
            updateShowState(entity);
            setVisibility(0);
            playVideo(entity);
        }
        if (z) {
            Bundle bundle = new Bundle();
            bundle.putInt("video_view_width", entity.position.width);
            bundle.putInt("video_view_height", entity.position.height);
            getVideoController().notifyPatchAdEvent(309, bundle);
        }
    }

    public static boolean com_tt_miniapp_component_nativeview_video_NativeVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(NativeVideoView nativeVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(nativeVideoView.com_tt_miniapp_component_nativeview_video_NativeVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, nativeVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.NativeVideoView", "com_tt_miniapp_component_nativeview_video_NativeVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoView(AbsoluteLayout viewParent, VideoComponent mVideoComponent, VideoModelWrap videoModel) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(mVideoComponent, "mVideoComponent");
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        MiniAppContext miniAppContext = mVideoComponent.getMiniAppContext();
        Context context = viewParent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "viewParent.context");
        super(miniAppContext, context, videoModel);
        this.viewParent = viewParent;
        this.mVideoComponent = mVideoComponent;
        this.parentView = viewParent;
    }
}
