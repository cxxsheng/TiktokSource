package com.tt.miniapp.component.nativeview.video.controller;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoComponent;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.video.event.VideoErrorCode2;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.report.VideoReportLogic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BaseVideoViewController extends PatchAdVideoController {
    public static final Companion Companion = new Companion();
    public String TAG;
    public ViewGroup.LayoutParams mBeforeFullScreenLayoutLp;
    public int mZIndex;
    public final MiniAppContext miniAppContext;
    public final VideoView videoView;

    public final MiniAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    public final VideoView getVideoView() {
        return this.videoView;
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public void onBufferStart() {
        super.onBufferStart();
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoWaiting());
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void destroyPatchAd() {
        super.destroyPatchAd();
        Boolean bool = this.calledVideoAdStarted;
        if (bool != null) {
            onVideoAdClose(Intrinsics.areEqual(Boolean.TRUE, bool));
        }
    }

    private final void sendVideoLoadedMetaDataEvent() throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.mActualViewWidth);
            jSONObject.put("height", this.mActualViewHeight);
            jSONObject.put("duration", innerGetDuration());
            VideoModel engineFetchedVideoModel = getEngineFetchedVideoModel();
            if (engineFetchedVideoModel != null) {
                VideoRef videoRef = engineFetchedVideoModel.getVideoRef();
                JSONObject jsonInfo = engineFetchedVideoModel.getJsonInfo();
                if (jsonInfo != null && videoRef != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put("ttExtra", jSONObject2);
                    if (videoRef.getVersion() != 1) {
                        if (videoRef.getVersion() == 2) {
                            jSONObject2.put("videoModel", jsonInfo);
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = jsonInfo.optJSONObject("video_info");
                        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("data")) != null) {
                            jSONObject2.put("videoModel", jSONObjectOptJSONObject);
                        }
                    }
                    if (TextUtils.isEmpty(jSONObject2.optString("videoModel"))) {
                        jSONObject2.put("videoModel", jsonInfo);
                    }
                }
            }
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLoadedMetaData(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.con2.bas62", "senviloa2met1de", "java/lang/Exception", ProfileManager.VERSION);
            DebugUtil.logOrThrow(this.TAG, "Failed to send onVideoLoadedMetaData", e);
        }
    }

    public final void setZIndex(int i) {
        this.mZIndex = i;
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepare(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onPrepare(engine);
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdLoaded(boolean z) {
        super.onVideoAdLoaded(z);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdLoadEvent(z));
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController, com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public void applyTagPrefix(String str) {
        super.applyTagPrefix(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("BaseVideoViewController");
        this.TAG = StringBuilderCache.release(sb);
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController, com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onCompletion(TTVideoEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onCompletion(engine);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoEnded());
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdClose(boolean z) {
        super.onVideoAdClose(z);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdCloseEvent(z));
        this.calledVideoAdStarted = null;
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdEnded(boolean z) {
        super.onVideoAdEnded(z);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdEndEvent(z));
        this.calledVideoAdStarted = null;
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdStart(boolean z) {
        super.onVideoAdStart(z);
        if (this.calledVideoAdStarted != null) {
            return;
        }
        this.calledVideoAdStarted = Boolean.valueOf(z);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdStartEvent(z));
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        Integer numValueOf;
        super.onError(error);
        VideoErrorCode2.Companion companion = VideoErrorCode2.Companion;
        if (error != null) {
            numValueOf = Integer.valueOf(error.code);
        } else {
            numValueOf = null;
        }
        VideoErrorCode2.ErrorInfo newErrorInfoByErrNo = companion.getNewErrorInfoByErrNo(numValueOf, String.valueOf(error));
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoError(String.valueOf(error), newErrorInfoByErrNo.getCode(), newErrorInfoByErrNo.getType()));
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.callback.IVideoFullScreen
    public void onFullScreen(boolean z, int i) {
        super.onFullScreen(z, i);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoFullscreenChange(z, i));
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController, com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController
    public void onProgressAndTimeUpdate(int i, int i2) {
        super.onProgressAndTimeUpdate(i, i2);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoTimeUpdate(i, i2));
    }

    public static final class Companion {
        public final BaseVideoViewController getImpl(NativeVideoView nativeVideoView, VideoComponent component) {
            Intrinsics.checkNotNullParameter(nativeVideoView, "nativeVideoView");
            Intrinsics.checkNotNullParameter(component, "component");
            if (nativeVideoView.getViewParent().isRenderInBrowserEnabled()) {
                return new RenderInBrowserController(nativeVideoView, component);
            }
            return new NormalController(nativeVideoView, component);
        }
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onStuffOverVideoVisibilityChange(boolean z, boolean z2) {
        super.onStuffOverVideoVisibilityChange(z, z2);
        if (!z2 || this.called2Hidden) {
            this.called2Hidden = !z2;
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdVisibilityChangeEvent(z, this.called2Hidden));
        }
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdFullscreenChange(boolean z, boolean z2) {
        String str;
        super.onVideoAdFullscreenChange(z, z2);
        if (z2) {
            str = "onVideoRequestFullScreen";
        } else {
            str = "onVideoExitFullScreen";
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdFullscreenChangeEvent(str, z, z2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVideoViewController(VideoView videoView, MiniAppContext miniAppContext) {
        super(miniAppContext, videoView.getVideoModel().videoComponentId, videoView);
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.videoView = videoView;
        this.miniAppContext = miniAppContext;
        this.TAG = "video_BaseVideoViewController";
        applyTagPrefix(videoView.getVideoModel().tagPrefix);
    }

    @Override // com.tt.miniapp.video.core.PluginVideoController, com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPlaybackStateChanged(TTVideoEngine engine, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onPlaybackStateChanged(engine, i);
        if (i != 1) {
            if (i == 2) {
                getEventsSubscriber().onEvent(new VideoEvents.OnVideoPause());
            }
        } else {
            VideoView.EventSubscriber eventsSubscriber = getEventsSubscriber();
            VideoReportLogic mVideoReportLogic = this.mVideoReportLogic;
            Intrinsics.checkNotNullExpressionValue(mVideoReportLogic, "mVideoReportLogic");
            eventsSubscriber.onEvent(new VideoEvents.OnVideoPlay(mVideoReportLogic));
            this.mSrHandler.onPlay();
        }
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(engine, "engine");
        super.onVideoSizeChanged(engine, i, i2);
        sendVideoLoadedMetaDataEvent();
    }

    @Override // com.tt.miniapp.video.patchad.PatchAdVideoController
    public void onVideoAdError(boolean z, int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.onVideoAdError(z, i, msg);
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoAdErrorEvent(z, i, msg));
    }
}
