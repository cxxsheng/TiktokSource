package com.tt.miniapp.component.nativeview.video;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.AudioStatus;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.component.nativeview.api.VideoModel;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.api.VideoModelWrapBuilder;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateComponentResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateComponentStart;
import com.tt.miniapp.service.audiocross.AudioCrossServiceImpl;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.video.patchad.PatchAdVideoController;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.option.ext.WebEventCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoComponent extends StatefulNativeComponent {
    public final LinkedList<Event> eventQueue;
    public long lastPlayStartTime;
    public NativeVideoView nativeVideoView;
    public volatile AudioStatus oldAudioStatus;
    public String tag;
    public VideoModel videoModel;
    public List<IVideoStatusListener> videoStatusListeners;

    public interface IVideoStatusListener {
        void statusEvent(Event event);
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final long getLastPlayStartTime() {
        return this.lastPlayStartTime;
    }

    public final void onClickMore() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            nativeVideoView.onClickMore();
        }
    }

    public final boolean enablePlayInBackground() {
        VideoModelWrap videoModel;
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null && (videoModel = nativeVideoView.getVideoModel()) != null) {
            return videoModel.enablePlayInBackground;
        }
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public String getConsoleMsg() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            return nativeVideoView.getConsoleMsg();
        }
        return null;
    }

    public final Integer getVideoHeight$miniapp_basic_release() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            return Integer.valueOf(nativeVideoView.getVideoHeight());
        }
        return null;
    }

    public final String getVideoSrc$miniapp_basic_release() {
        VideoModelWrap videoModel;
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null && (videoModel = nativeVideoView.getVideoModel()) != null) {
            return videoModel.src;
        }
        return null;
    }

    public final Integer getVideoWidth$miniapp_basic_release() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            return Integer.valueOf(nativeVideoView.getVideoWidth());
        }
        return null;
    }

    public final Boolean isPlaying$miniapp_basic_release() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            return Boolean.valueOf(nativeVideoView.isPlaying());
        }
        return null;
    }

    public final boolean isPlayingBeforePause() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            return nativeVideoView.isVideoPlayingBeforePause();
        }
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean onBackPressed() {
        NativeVideoView nativeVideoView = this.nativeVideoView;
        Intrinsics.checkNotNull(nativeVideoView);
        return nativeVideoView.onBackPressed();
    }

    public final boolean isAdComponent() {
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        return videoModel.getVideoModelWrap().isAdComponent;
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public boolean isDrawAdPlaying() {
        NativeVideoView nativeVideoView;
        if (!isAdComponent() || (nativeVideoView = this.nativeVideoView) == null || !nativeVideoView.isPlaying()) {
            return false;
        }
        return true;
    }

    public final Boolean isPause$miniapp_basic_release() {
        PatchAdVideoController videoController;
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null && (videoController = nativeVideoView.getVideoController()) != null) {
            return Boolean.valueOf(videoController.isVideoPaused());
        }
        return null;
    }

    public final Boolean isPlayStopped$miniapp_basic_release() {
        PatchAdVideoController videoController;
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null && (videoController = nativeVideoView.getVideoController()) != null) {
            return Boolean.valueOf(videoController.isVideoPlaybackCompleted());
        }
        return null;
    }

    public final void playInBackground() {
        String str = this.tag;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        sb.append(videoModel.getVideoModelWrap().videoId);
        sb.append(", play in background");
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView != null) {
            nativeVideoView.playInBackground();
        }
    }

    public final void onAudioStatusChangeWrap() {
        AudioStatus.AudioStatusState audioStatusState;
        String strValueOf;
        AudioStatus.AudioStatusState audioStatusState2;
        if (this.oldAudioStatus == null) {
            AudioStatus audioStatus = new AudioStatus();
            audioStatus.audioType = AudioStatus.AudioType.COMPONENT;
            if (!TextUtils.isEmpty(getEmbedId())) {
                strValueOf = getEmbedId();
            } else {
                strValueOf = String.valueOf(getComponentId());
            }
            audioStatus.componentId = strValueOf;
            audioStatus.componentName = getComponentName();
            NativeVideoView nativeVideoView = this.nativeVideoView;
            if (nativeVideoView != null && nativeVideoView.isPlaying()) {
                audioStatusState2 = AudioStatus.AudioStatusState.PLAYING;
            } else {
                audioStatusState2 = AudioStatus.AudioStatusState.PAUSE;
            }
            audioStatus.state = audioStatusState2;
            BDPAudioFocusRequest.Companion companion = BDPAudioFocusRequest.Companion;
            VideoModel videoModel = this.videoModel;
            if (videoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoModel");
                videoModel = null;
            }
            audioStatus.shareMode = companion.convertToShareMode(videoModel.getVideoModelWrap().shareMode);
            this.oldAudioStatus = audioStatus;
        } else {
            AudioStatus audioStatus2 = this.oldAudioStatus;
            if (audioStatus2 != null) {
                NativeVideoView nativeVideoView2 = this.nativeVideoView;
                if (nativeVideoView2 != null && nativeVideoView2.isPlaying()) {
                    audioStatusState = AudioStatus.AudioStatusState.PLAYING;
                } else {
                    audioStatusState = AudioStatus.AudioStatusState.PAUSE;
                }
                audioStatus2.state = audioStatusState;
            }
        }
        AudioStatus audioStatus3 = this.oldAudioStatus;
        if (audioStatus3 != null) {
            ((AudioCrossServiceImpl) getMiniAppContext().getService(AudioCrossServiceImpl.class)).sendAudioStatus(audioStatus3);
        }
    }

    public final class EventHandler implements VideoView.EventSubscriber {
        public final VideoEvents.EventFilter eventFilter = new VideoEvents.EventFilter();

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VideoEvents.OnVideoLogicEvent.Action.values().length];
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                    CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                    CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                    CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.SET_SPEED_BY_UI_CONTROLS.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                    CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                    CatcherTrace.reportThrowable(e6, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                    CatcherTrace.reportThrowable(e7, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.SHOW_CAST_DEVICES_DIALOG_BY_UI_CONTROLS.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                    CatcherTrace.reportThrowable(e8, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                try {
                    iArr[VideoEvents.OnVideoLogicEvent.Action.START_BY_SETUP.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                    CatcherTrace.reportThrowable(e9, "c.tt.m.com3.na.vi.VideoComponent$EventHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public EventHandler() {
        }

        private final JSONObject wrapEventJson(Event event) throws JSONException {
            JSONObject json = event.toJson(new JSONObject());
            VideoComponent videoComponent = VideoComponent.this;
            NativeVideoView nativeVideoView = videoComponent.nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView);
            json.put("videoId", nativeVideoView.getVideoId());
            if (event.autoAddData()) {
                NativeVideoView nativeVideoView2 = videoComponent.nativeVideoView;
                Intrinsics.checkNotNull(nativeVideoView2);
                json.put("data", nativeVideoView2.getVideoModel().data);
            }
            VideoModel videoModel = videoComponent.videoModel;
            if (videoModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoModel");
                videoModel = null;
            }
            if (videoModel.getVideoModelWrap().preRenderMode && !(event instanceof VideoEvents.OnVideoPrepared)) {
                json.put("preRenderStatus", true);
            }
            return json;
        }

        /* JADX WARN: Removed duplicated region for block: B:206:0x04e2  */
        @Override // com.tt.miniapp.component.nativeview.video.VideoView.EventSubscriber
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onEvent(com.tt.miniapp.component.Event r13) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1290
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.video.VideoComponent.EventHandler.onEvent(com.tt.miniapp.component.Event):void");
        }
    }

    public final void addVideoStatusListener(IVideoStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.videoStatusListeners.add(listener);
    }

    public final void notifyVideoStatusListener(Event event) {
        Iterator<T> it = this.videoStatusListeners.iterator();
        while (it.hasNext()) {
            ((IVideoStatusListener) it.next()).statusEvent(event);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoComponent(MiniAppContext miniAppContext) {
        super(miniAppContext);
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.tag = "VideoComponent";
        this.eventQueue = new LinkedList<>();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IVideoStatusListener() { // from class: com.tt.miniapp.component.nativeview.video.VideoComponent$videoStatusListeners$1$1
            @Override // com.tt.miniapp.component.nativeview.video.VideoComponent.IVideoStatusListener
            public void statusEvent(Event event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if ((event instanceof VideoEvents.OnVideoPlay) || (event instanceof VideoEvents.OnVideoPause) || (event instanceof VideoEvents.OnVideoEnded) || (event instanceof VideoEvents.OnVideoError)) {
                    this.this$0.onAudioStatusChangeWrap();
                }
            }
        });
        this.videoStatusListeners = arrayList;
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent, com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onDestroy(WebEventCallback webEventCallback) {
        String str = this.tag;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        VideoModel videoModel = this.videoModel;
        VideoModel videoModel2 = null;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        sb.append(videoModel.getVideoModelWrap().videoId);
        sb.append(", onDestroy");
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        super.onDestroy(webEventCallback);
        NativeVideoView nativeVideoView = this.nativeVideoView;
        Intrinsics.checkNotNull(nativeVideoView);
        nativeVideoView.removeView();
        VideoComponentExistsChecker.INSTANCE.onVideoComponentDestoried$miniapp_basic_release(getWebViewId(), this);
        TTVideoEvent tTVideoEvent = TTVideoEvent.INSTANCE;
        if (tTVideoEvent.getEnable()) {
            VideoModel videoModel3 = this.videoModel;
            if (videoModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            } else {
                videoModel2 = videoModel3;
            }
            tTVideoEvent.onVideoDestroy(videoModel2.getVideoModelWrap().videoId);
        }
        this.videoStatusListeners.clear();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPagePause(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        String str = this.tag;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        sb.append(videoModel.getVideoModelWrap().videoId);
        sb.append(", onPagePause");
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        super.onPagePause(owner);
        BdpAudioCrossConfig bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE;
        Application applicationContext = getMiniAppContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
        if (bdpAudioCrossConfig.pagePauseComponentPause(applicationContext)) {
            NativeVideoView nativeVideoView = this.nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView);
            nativeVideoView.onViewPause();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        String str = this.tag;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        sb.append(videoModel.getVideoModelWrap().videoId);
        sb.append(", onPageResume");
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        super.onPageResume(owner);
        NativeVideoView nativeVideoView = this.nativeVideoView;
        Intrinsics.checkNotNull(nativeVideoView);
        nativeVideoView.onViewResume();
    }

    @Override // com.tt.miniapp.component.nativeview.StatefulNativeComponent
    public void onPageStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        String str = this.tag;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        sb.append(videoModel.getVideoModelWrap().videoId);
        sb.append(", onPageStop");
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        super.onPageStop(owner);
        BdpAudioCrossConfig bdpAudioCrossConfig = BdpAudioCrossConfig.INSTANCE;
        Application applicationContext = getMiniAppContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "miniAppContext.applicationContext");
        if (bdpAudioCrossConfig.pagePauseComponentPause(applicationContext)) {
            NativeVideoView nativeVideoView = this.nativeVideoView;
            Intrinsics.checkNotNull(nativeVideoView);
            nativeVideoView.onViewStop();
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onAdStateChange(String adType, AudioStatus.AudioStatusState adState) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adState, "adState");
        super.onAdStateChange(adType, adState);
        if (!isAdComponent()) {
            BdpPool.runOnMain(new ALambdaS572S0200000_47(adState, this, 44));
        }
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onWebViewChanged(AbsoluteLayout container, WebEventCallback webEventCallback) {
        Intrinsics.checkNotNullParameter(container, "container");
        NativeVideoView nativeVideoView = this.nativeVideoView;
        if (nativeVideoView instanceof EmbedVideoView) {
            ((EmbedVideoView) nativeVideoView).changeViewParent(container);
        }
    }

    public final void waitListenerReadyAndPublishEventToJsc(String str, String str2) {
        TTVideoEvent tTVideoEvent = TTVideoEvent.INSTANCE;
        BdpAppContext bdpAppContext = getBdpAppContext();
        VideoModel videoModel = this.videoModel;
        if (videoModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel = null;
        }
        if (tTVideoEvent.onVideoEventOccurs(bdpAppContext, videoModel.getVideoModelWrap().videoId, str, str2, getWebViewId())) {
            return;
        }
        publishEventToJsc(str, str2);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void onUpdateView(ParamsProvider updateProperties, WebEventCallback webEventCallback) {
        String pageUrl;
        Intrinsics.checkNotNullParameter(updateProperties, "updateProperties");
        VideoModelWrap videoModelWrapData = new VideoModelWrapBuilder(updateProperties.asJsonObj()).data();
        videoModelWrapData.prerender = false;
        videoModelWrapData.videoComponentId = getComponentId();
        AppbrandSinglePage page = getPage();
        VideoModel videoModel = null;
        if (page != null) {
            pageUrl = page.getPageUrl();
        } else {
            pageUrl = null;
        }
        videoModelWrapData.pageUrl = pageUrl;
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-90, 0, 90}).contains(Integer.valueOf(videoModelWrapData.direction))) {
            videoModelWrapData.direction = -90;
        }
        VideoModel videoModel2 = this.videoModel;
        if (videoModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
            videoModel2 = null;
        }
        videoModel2.updateVideoModel(videoModelWrapData);
        String str = this.tag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoId: ");
        sb.append(videoModelWrapData.videoId);
        sb.append(", onUpdateView, wait event ready: ");
        sb.append(videoModelWrapData.waitingServiceEventReady);
        VideoLogger.i(str, StringBuilderCache.release(sb));
        if (videoModelWrapData.usePrerender) {
            VideoComponentExistsChecker.INSTANCE.onVideoComponentAdded$miniapp_basic_release(getWebViewId(), this);
        }
        NativeVideoView nativeVideoView = this.nativeVideoView;
        Intrinsics.checkNotNull(nativeVideoView);
        VideoModel videoModel3 = this.videoModel;
        if (videoModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoModel");
        } else {
            videoModel = videoModel3;
        }
        nativeVideoView.updateView(videoModel.getVideoModelWrap());
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public View onCreateView(Context context, AbsoluteLayout container, ParamsProvider properties, WebEventCallback webEventCallback) {
        String curRouteId;
        NativeVideoView nativeVideoView;
        String curRouteId2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(properties, "properties");
        VideoModelWrap videoModelWrapData = new VideoModelWrapBuilder(properties.asJsonObj()).data();
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-90, 0, 90}).contains(Integer.valueOf(videoModelWrapData.direction))) {
            videoModelWrapData.direction = -90;
        }
        videoModelWrapData.videoComponentId = getComponentId();
        AppbrandSinglePage page = getPage();
        String pageUrl = null;
        if (page != null) {
            pageUrl = page.getPageUrl();
        }
        videoModelWrapData.pageUrl = pageUrl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getComponentId());
        sb.append('_');
        videoModelWrapData.tagPrefix = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(videoModelWrapData.tagPrefix);
        sb2.append("VideoComponent");
        String strRelease = StringBuilderCache.release(sb2);
        this.tag = strRelease;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("videoId: ");
        sb3.append(videoModelWrapData.videoId);
        sb3.append(", pageUrl: ");
        sb3.append(videoModelWrapData.pageUrl);
        sb3.append(", onCreateView, renderType: ");
        sb3.append(getRenderType());
        sb3.append(", wait event ready: ");
        sb3.append(videoModelWrapData.waitingServiceEventReady);
        VideoLogger.i(strRelease, StringBuilderCache.release(sb3));
        PageTimeline pageTimeline = (PageTimeline) getMiniAppContext().getService(PageTimeline.class);
        String str = videoModelWrapData.routeId;
        if (str != null && str.length() != 0) {
            curRouteId = videoModelWrapData.routeId;
        } else {
            curRouteId = ((PageTimeline) getMiniAppContext().getService(PageTimeline.class)).getCurRouteId();
        }
        Intrinsics.checkNotNullExpressionValue(curRouteId, "if (videoModelWrap.route… videoModelWrap.routeId }");
        pageTimeline.collectCompInfo(new TEVideoCreateComponentStart(curRouteId, videoModelWrapData), false);
        this.videoModel = new VideoModel(videoModelWrapData);
        if (getRenderType() != null) {
            if (getRenderType() == NativeComponentService.RenderType.SURFACE) {
                nativeVideoView = new EmbedVideoView(container, this, videoModelWrapData);
            } else {
                nativeVideoView = new NativeVideoView(container, this, videoModelWrapData);
            }
        } else if (!TextUtils.isEmpty(videoModelWrapData.videoId)) {
            nativeVideoView = new EmbedVideoView(container, this, videoModelWrapData);
        } else {
            nativeVideoView = new NativeVideoView(container, this, videoModelWrapData);
        }
        this.nativeVideoView = nativeVideoView;
        nativeVideoView.initView(videoModelWrapData);
        nativeVideoView.subscribeEvents(new EventHandler());
        nativeVideoView.addView(videoModelWrapData);
        if (!videoModelWrapData.prerender) {
            VideoComponentExistsChecker.INSTANCE.onVideoComponentAdded$miniapp_basic_release(getWebViewId(), this);
        }
        PageTimeline pageTimeline2 = (PageTimeline) getMiniAppContext().getService(PageTimeline.class);
        String str2 = videoModelWrapData.routeId;
        if (str2 != null && str2.length() != 0) {
            curRouteId2 = videoModelWrapData.routeId;
        } else {
            curRouteId2 = ((PageTimeline) getMiniAppContext().getService(PageTimeline.class)).getCurRouteId();
        }
        Intrinsics.checkNotNullExpressionValue(curRouteId2, "if (videoModelWrap.route… videoModelWrap.routeId }");
        pageTimeline2.collectCompInfo(new TEVideoCreateComponentResult(curRouteId2, videoModelWrapData), false);
        return nativeVideoView;
    }
}
