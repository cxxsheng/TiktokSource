package com.tt.miniapp.component.nativeview.video.controller;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.ttvideoengine.TTVideoEngine;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class NormalController extends BaseVideoViewController {
    public final VideoComponent component;

    public final VideoComponent getComponent() {
        return this.component;
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void exitFullScreen(VideoEvents.OnVideoLogicEvent.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!isFullScreen() && !isMediaKeepFullScreen()) {
            return;
        }
        super.exitFullScreen(action);
        ((MediaService) getAppContext().getService(MediaService.class)).exitFullScreen(getVideoView());
        UIUtils.detachFromParent(getVideoView());
        if (getVideoView() instanceof NativeVideoView) {
            AbsoluteLayout viewParent = ((NativeVideoView) getVideoView()).getViewParent();
            View childViewByTag = getChildViewByTag(this.component.getComponentId(), viewParent);
            if (childViewByTag != null) {
                ViewGroup.LayoutParams layoutParams = childViewByTag.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
                this.mBeforeFullScreenLayoutLp = layoutParams;
                UIUtils.detachFromParent(childViewByTag);
            }
            if (viewParent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getVideoView(), this.mBeforeFullScreenLayoutLp);
                viewParent.addView(getVideoView(), this.mBeforeFullScreenLayoutLp);
                viewParent.addNativeView(getVideoView());
            }
            notifyVideoPluginEvent(new VideoCommonEvent(209));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalController(NativeVideoView videoView, VideoComponent component) {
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

    private final View getChildViewByTag(int i, ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount >= 0) {
            int i2 = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                if (Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(), Integer.valueOf(i))) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
                if (i2 != childCount) {
                    i2++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController
    public void interceptFullScreen(boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (z) {
            enterFullScreen(getVideoView().getVideoModel().direction, action, false);
        } else {
            exitFullScreen(action);
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnOperateVideoFullscreenDivChange(z));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void enterFullScreen(int i, VideoEvents.OnVideoLogicEvent.Action action, boolean z) {
        AbsoluteLayout viewParent;
        Intrinsics.checkNotNullParameter(action, "action");
        super.enterFullScreen(i, action, z);
        if (getVideoView().getLayoutParams() instanceof AbsoluteLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = getVideoView().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            View view = new View(getContext());
            view.setTag(Integer.valueOf(this.component.getComponentId()));
            if ((getVideoView() instanceof NativeVideoView) && (viewParent = ((NativeVideoView) getVideoView()).getViewParent()) != null) {
                viewParent.addView(view, -2, layoutParams);
                viewParent.addNativeView(view);
            }
        }
        MediaService mediaService = (MediaService) this.component.getMiniAppContext().getService(MediaService.class);
        mediaService.enterFullScreen(getVideoView(), mediaService.convertDirectionAngle2ScreenOrientation(i), z);
        ViewGroup.LayoutParams layoutParams2 = getVideoView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
        this.mBeforeFullScreenLayoutLp = layoutParams2;
        UIUtils.attachToDecorView(this.component.getMiniAppContext().getCurrentActivity(), getVideoView());
        notifyVideoPluginEvent(new VideoCommonEvent(209));
    }
}
