package com.tt.miniapp.video.report;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.controller.EmbedController;
import com.tt.miniapp.component.nativeview.video.controller.NormalController;
import com.tt.miniapp.component.nativeview.video.controller.RenderInBrowserController;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.event.VideoErrorCode2;
import com.tt.miniapp.video.event.VideoModelWrapExtKt;
import com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.report.VideoReporter;
import com.tt.miniapp.view.webcore.ComponentConfig;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoReportLogic {
    public final BdpAppContext appContext;
    public volatile long cacheSize;
    public volatile boolean cached;
    public final TTBaseVideoController controller;
    public volatile String currentRouteType;
    public volatile long durationWaitingSurface;
    public boolean isAdComponent;
    public volatile boolean isLaunchLcpCompleted;
    public volatile boolean isPageLcpCompleted;
    public volatile boolean isPrerender;
    public volatile boolean isPrerenderForScreen;
    public volatile boolean isReportedStuckError;
    public volatile boolean isReportedVideoCastError;
    public volatile boolean isReportedVolumePictureError;
    public final Lazy naVideoInfo$delegate;
    public volatile int pageVideoIndex;
    public volatile int prerenderStatus;
    public volatile int prerenderStatusForScreen;
    public final String renderType;
    public volatile boolean reusedVideoAcrossPages;
    public volatile EnumSourceType sourceType;
    public volatile int uniqueVideoIndex;
    public volatile boolean usePrerender;
    public volatile boolean usePrerenderForScreen;
    public int videoHashCode;
    public volatile VideoInitialInfo videoInitialInfo;
    public final VideoReporter videoReporter;
    public volatile VideoSeekInfo videoSeekInfo;
    public volatile VideoStuckInfo videoStuckInfo;
    public static final Companion Companion = new Companion();
    public static final HashMap<String, Integer> pageVideoIndexMap = new HashMap<>();
    public static final HashMap<String, Integer> uniqueVideoIndexMap = new HashMap<>();
    public static final Lazy<Boolean> useEngineFileFormat$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(633));
    public static final Lazy<String> mp4FormatDecoder$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(632));
    public static final Lazy<String> m3u8FormatDecoder$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(631));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VideoEvents.OnVideoLogicEvent.Action.values().length];
            try {
                iArr[VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.rep1.VideoReportLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.vi.rep1.VideoReportLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public enum EnumInitialScene {
        SOURCE("source"),
        RETRY("retry"),
        DEFINITION("definition");

        public final String strScene;

        public final String getStrScene() {
            return this.strScene;
        }

        EnumInitialScene(String str) {
            this.strScene = str;
        }
    }

    public enum EnumSourceType {
        SRC("src"),
        DEFINITION("definition"),
        VID("vid"),
        VIDEO_MODEL("videoModel");

        public final String strType;

        public final String getStrType() {
            return this.strType;
        }

        EnumSourceType(String str) {
            this.strType = str;
        }
    }

    public enum EnumStatus {
        SUCCESS("success"),
        FAIL("fail"),
        LEAVE("leave"),
        FIRST_PLAY("play"),
        STOP("stop");

        public final String strStatus;

        public final String getStrStatus() {
            return this.strStatus;
        }

        EnumStatus(String str) {
            this.strStatus = str;
        }
    }

    public enum VideoFormat {
        MP4(".mp4"),
        M3U8(".m3u8"),
        OTHER("other");

        public final String format;

        public final String getFormat() {
            return this.format;
        }

        VideoFormat(String str) {
            this.format = str;
        }
    }

    public static final class VideoInitialInfo {
        public final EnumInitialScene scene;
        public final EnumSourceType sourceType;
        public final long startTime;
        public final VideoModelWrap videoModelWrap;

        public final VideoInitialInfo copy(VideoModelWrap videoModelWrap, EnumSourceType sourceType, EnumInitialScene scene, long j) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(scene, "scene");
            return new VideoInitialInfo(videoModelWrap, sourceType, scene, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoInitialInfo)) {
                return false;
            }
            VideoInitialInfo videoInitialInfo = (VideoInitialInfo) obj;
            return Intrinsics.areEqual(this.videoModelWrap, videoInitialInfo.videoModelWrap) && this.sourceType == videoInitialInfo.sourceType && this.scene == videoInitialInfo.scene && this.startTime == videoInitialInfo.startTime;
        }

        public int hashCode() {
            VideoModelWrap videoModelWrap = this.videoModelWrap;
            int iHashCode = (((((videoModelWrap == null ? 0 : videoModelWrap.hashCode()) * 31) + this.sourceType.hashCode()) * 31) + this.scene.hashCode()) * 31;
            long j = this.startTime;
            return iHashCode + ((int) (j ^ (j >>> 32)));
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoInitialInfo(videoModelWrap=");
            sb.append(this.videoModelWrap);
            sb.append(", sourceType=");
            sb.append(this.sourceType);
            sb.append(", scene=");
            sb.append(this.scene);
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final EnumInitialScene getScene() {
            return this.scene;
        }

        public final EnumSourceType getSourceType() {
            return this.sourceType;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final VideoModelWrap getVideoModelWrap() {
            return this.videoModelWrap;
        }

        public VideoInitialInfo(VideoModelWrap videoModelWrap, EnumSourceType sourceType, EnumInitialScene scene, long j) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(scene, "scene");
            this.videoModelWrap = videoModelWrap;
            this.sourceType = sourceType;
            this.scene = scene;
            this.startTime = j;
        }
    }

    public static final class VideoSeekInfo {
        public final String action;
        public final int position;
        public final EnumSourceType sourceType;
        public final long startTime;
        public final VideoModelWrap videoModelWrap;

        public final VideoSeekInfo copy(VideoModelWrap videoModelWrap, EnumSourceType sourceType, long j, int i, String action) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(action, "action");
            return new VideoSeekInfo(videoModelWrap, sourceType, j, i, action);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoSeekInfo)) {
                return false;
            }
            VideoSeekInfo videoSeekInfo = (VideoSeekInfo) obj;
            return Intrinsics.areEqual(this.videoModelWrap, videoSeekInfo.videoModelWrap) && this.sourceType == videoSeekInfo.sourceType && this.startTime == videoSeekInfo.startTime && this.position == videoSeekInfo.position && Intrinsics.areEqual(this.action, videoSeekInfo.action);
        }

        public int hashCode() {
            VideoModelWrap videoModelWrap = this.videoModelWrap;
            int iHashCode = (((videoModelWrap == null ? 0 : videoModelWrap.hashCode()) * 31) + this.sourceType.hashCode()) * 31;
            long j = this.startTime;
            return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.position) * 31) + this.action.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoSeekInfo(videoModelWrap=");
            sb.append(this.videoModelWrap);
            sb.append(", sourceType=");
            sb.append(this.sourceType);
            sb.append(", startTime=");
            sb.append(this.startTime);
            sb.append(", position=");
            sb.append(this.position);
            sb.append(", action=");
            sb.append(this.action);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAction() {
            return this.action;
        }

        public final int getPosition() {
            return this.position;
        }

        public final EnumSourceType getSourceType() {
            return this.sourceType;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final VideoModelWrap getVideoModelWrap() {
            return this.videoModelWrap;
        }

        public VideoSeekInfo(VideoModelWrap videoModelWrap, EnumSourceType sourceType, long j, int i, String action) {
            Intrinsics.checkNotNullParameter(sourceType, "sourceType");
            Intrinsics.checkNotNullParameter(action, "action");
            this.videoModelWrap = videoModelWrap;
            this.sourceType = sourceType;
            this.startTime = j;
            this.position = i;
            this.action = action;
        }
    }

    public static final class VideoStuckInfo {
        public final VideoErrorCode2.ErrorInfo errorInfo;
        public final String source;
        public final long startTime;
        public final String stuckAction;

        private Object[] getObjects() {
            return new Object[]{this.source, this.errorInfo, this.stuckAction, Long.valueOf(this.startTime)};
        }

        public final VideoStuckInfo copy(String source, VideoErrorCode2.ErrorInfo errorInfo, String stuckAction, long j) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            Intrinsics.checkNotNullParameter(stuckAction, "stuckAction");
            return new VideoStuckInfo(source, errorInfo, stuckAction, j);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoStuckInfo) {
                return CheckNpe.checkEqual(((VideoStuckInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoReportLogic$VideoStuckInfo:%s,%s,%s,%s", getObjects());
        }

        public final VideoErrorCode2.ErrorInfo getErrorInfo() {
            return this.errorInfo;
        }

        public final String getSource() {
            return this.source;
        }

        public final long getStartTime() {
            return this.startTime;
        }

        public final String getStuckAction() {
            return this.stuckAction;
        }

        public VideoStuckInfo(String source, VideoErrorCode2.ErrorInfo errorInfo, String stuckAction, long j) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            Intrinsics.checkNotNullParameter(stuckAction, "stuckAction");
            this.source = source;
            this.errorInfo = errorInfo;
            this.stuckAction = stuckAction;
            this.startTime = j;
        }
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final long getCacheSize() {
        return this.cacheSize;
    }

    public final boolean getCached() {
        return this.cached;
    }

    public final TTBaseVideoController getController() {
        return this.controller;
    }

    public final long getDurationWaitingSurface() {
        return this.durationWaitingSurface;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final boolean getReusedVideoAcrossPages() {
        return this.reusedVideoAcrossPages;
    }

    public final boolean isAdComponent() {
        return this.isAdComponent;
    }

    public final String getPageUrl() {
        return this.videoReporter.getPageUrl();
    }

    public static final class Companion {
        public final String getM3u8FormatDecoder() {
            return VideoReportLogic.m3u8FormatDecoder$delegate.getValue();
        }

        public final String getMp4FormatDecoder() {
            return VideoReportLogic.mp4FormatDecoder$delegate.getValue();
        }

        public final boolean getUseEngineFileFormat() {
            return VideoReportLogic.useEngineFileFormat$delegate.getValue().booleanValue();
        }
    }

    public final NaVideoInfo getNaVideoInfo() {
        return (NaVideoInfo) this.naVideoInfo$delegate.getValue();
    }

    public final void startRenderTimeRunnable() {
        BdpPool.postLogic(5000L, new Runnable() { // from class: com.tt.miniapp.video.report.VideoReportLogic.startRenderTimeRunnable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoReportLogic.this.recordVideoSeekResult(EnumStatus.FAIL, VideoErrorCode2.Companion.getNewErrorInfoByErrorCode(54, null));
            }
        });
    }

    public final int startSurfaceTimeRunnable() {
        return BdpPool.postLogic(5000L, new Runnable() { // from class: com.tt.miniapp.video.report.VideoReportLogic.startSurfaceTimeRunnable.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoReportLogic.this.recordVideoInitialResult(EnumStatus.FAIL, VideoErrorCode2.Companion.getNewErrorInfoByErrorCode(51, null));
            }
        });
    }

    public final synchronized void cancelVideoSeek() {
        if (ComponentConfig.Companion.getVideoSeekDirtyReportBugfix()) {
            this.videoSeekInfo = null;
        }
    }

    public final void setAdComponent(boolean z) {
        this.isAdComponent = z;
    }

    public final void setCacheSize(long j) {
        this.cacheSize = j;
    }

    public final void setCached(boolean z) {
        this.cached = z;
    }

    public final void setDurationWaitingSurface(long j) {
        this.durationWaitingSurface = j;
    }

    public final void setReusedVideoAcrossPages(boolean z) {
        this.reusedVideoAcrossPages = z;
    }

    public final void setVideoHash(int i) {
        this.videoHashCode = i;
    }

    public final void recordCacheSize(long j) {
        this.cached = true;
        this.cacheSize = j;
    }

    public final void recordSourceType(EnumSourceType sourceType) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.sourceType = sourceType;
    }

    public final void recordVideoStuckEnd(VideoModelWrap videoModelWrap) {
        recordVideoStuckEnd(videoModelWrap, "playing");
    }

    public final void setBitrate(long j) {
        this.videoReporter.setBitrate(j);
    }

    public final void setPageUrl(String str) {
        this.videoReporter.setPageUrl(str);
    }

    public final void applyTagPrefix(String tagPrefix) {
        Intrinsics.checkNotNullParameter(tagPrefix, "tagPrefix");
        this.videoReporter.applyTagPrefix(tagPrefix);
    }

    public final void recordVideoInitialResult(EnumStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        recordVideoInitialResult(status, 0, null);
    }

    public final void recordVideoSeekResult(EnumStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        recordVideoSeekResult(status, 0, null);
    }

    public final void reportVideoGestureTypeControl(String str) throws JSONException {
        VideoReporter videoReporter = this.videoReporter;
        String controlName = VideoEvents.ControlType.GESTURE.getControlName();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("gestureType", str);
        videoReporter.reportVideoControlClick(controlName, jSONObject);
    }

    public final synchronized void recordVideoCasting(VideoModelWrap videoModelWrap) {
        VideoFormat format;
        this.isReportedVideoCastError = false;
        VideoReporter videoReporter = this.videoReporter;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "videoModelWrap.getSource().toString()");
        EnumSourceType enumSourceType = this.sourceType;
        boolean z = this.cached;
        long j = this.cacheSize;
        if (Companion.getUseEngineFileFormat()) {
            format = this.controller.getContainerFormat();
        } else {
            format = VideoModelWrapExtKt.getFormat(videoModelWrap);
        }
        Intrinsics.checkNotNullExpressionValue(format, "if (useEngineFileFormat)…ideoModelWrap.getFormat()");
        videoReporter.reportVideoCasting(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, enumSourceType, z, j, format);
    }

    public final void reportVideoButtonTapControl(String str, JSONObject jSONObject) {
        this.videoReporter.reportVideoControlClick(str, jSONObject);
    }

    public final void recordVideoInitialResult(EnumStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        recordVideoInitialResult(status, i, null);
    }

    public final void recordVideoSeekResult(EnumStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        recordVideoSeekResult(status, i, null);
    }

    public VideoReportLogic(BdpAppContext appContext, TTBaseVideoController controller) {
        String str;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.appContext = appContext;
        this.controller = controller;
        this.sourceType = EnumSourceType.SRC;
        this.naVideoInfo$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS345S0000000_47.get$arr$(145));
        this.isReportedVideoCastError = true;
        this.isReportedVolumePictureError = true;
        this.isReportedStuckError = true;
        this.currentRouteType = "";
        this.durationWaitingSurface = -1L;
        if (controller instanceof EmbedController) {
            str = "surface";
        } else if (controller instanceof RenderInBrowserController) {
            str = "hole";
        } else if (controller instanceof NormalController) {
            str = "cover";
        } else {
            str = "unknown";
        }
        this.renderType = str;
        VideoReporter videoReporter = new VideoReporter(appContext, str);
        this.videoReporter = videoReporter;
        videoReporter.setProxy(new VideoReporter.Proxy() { // from class: com.tt.miniapp.video.report.VideoReportLogic.1
            @Override // com.tt.miniapp.video.report.VideoReporter.Proxy
            public boolean isPrerender() {
                return VideoReportLogic.this.isPrerender;
            }

            @Override // com.tt.miniapp.video.report.VideoReporter.Proxy
            public boolean isPrerenderForScreen() {
                return VideoReportLogic.this.isPrerenderForScreen;
            }

            @Override // com.tt.miniapp.video.report.VideoReporter.Proxy
            public String getEventName(String str2) {
                String origin = str2;
                Intrinsics.checkNotNullParameter(origin, "origin");
                if (!VideoReportLogic.this.isPrerender && !VideoReportLogic.this.isPrerenderForScreen) {
                    super.getEventName(origin);
                } else {
                    origin = TTVideoPrerender.INSTANCE.getEventName(origin);
                }
                if (VideoReportLogic.this.isAdComponent()) {
                    return StringsKt__StringsJVMKt.replaceFirst$default(origin, "mp_", "mp_ad_", false, 4, (Object) null);
                }
                return origin;
            }

            @Override // com.tt.miniapp.video.report.VideoReporter.Proxy
            public Event.Builder appendEventParam(Event.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                if (!(VideoReportLogic.this.getController() instanceof TTBaseVideoController)) {
                    return builder;
                }
                builder.kv("usePrerender", Integer.valueOf(VideoReportLogic.this.usePrerender ? 1 : 0));
                builder.kv("use_prerender_for_screen", Integer.valueOf(VideoReportLogic.this.usePrerenderForScreen ? 1 : 0));
                builder.kv("is_prerender_for_screen", Integer.valueOf(VideoReportLogic.this.isPrerenderForScreen ? 1 : 0));
                builder.kv("prerenderStatus", Integer.valueOf(VideoReportLogic.this.prerenderStatus));
                builder.kv("prerender_for_screen_status", Integer.valueOf(VideoReportLogic.this.prerenderStatusForScreen));
                builder.kv("coding_format", VideoReportLogic.this.getController().getVideoFormat());
                builder.kv("has_surface", Boolean.valueOf(VideoReportLogic.this.getController().hasSurface()));
                builder.kv("use_precreate_surface", Boolean.valueOf(VideoReportLogic.this.getController().usePreCreateSurface()));
                builder.kv("reused_video_across_pages", Boolean.valueOf(VideoReportLogic.this.getReusedVideoAcrossPages()));
                builder.kv("page_video_index", Integer.valueOf(VideoReportLogic.this.pageVideoIndex));
                builder.kv("unique_video_index", Integer.valueOf(VideoReportLogic.this.uniqueVideoIndex));
                builder.kv("route_type", VideoReportLogic.this.currentRouteType);
                builder.kv("is_page_lcp_completed", Boolean.valueOf(VideoReportLogic.this.isPageLcpCompleted));
                builder.kv("is_launch_lcp_completed", Boolean.valueOf(VideoReportLogic.this.isLaunchLcpCompleted));
                builder.kv("predict_network_speed", Integer.valueOf((int) TTVideoEngine.getNetworkSpeedFromPredictor()));
                builder.kv("ttnet_network_level", Integer.valueOf(((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetQuality()));
                builder.kv("process_mode", Integer.valueOf(!ProcessUtil.isMainProcess(VideoReportLogic.this.getAppContext().getApplicationContext()) ? 1 : 0));
                builder.kv("auto_play", Boolean.valueOf(VideoReportLogic.this.getController().isAutoPlay()));
                builder.kv("origin_video_width", Integer.valueOf(VideoReportLogic.this.getController().getVideoWidth()));
                builder.kv("origin_video_height", Integer.valueOf(VideoReportLogic.this.getController().getVideoHeight()));
                builder.kv("fps", Float.valueOf(VideoReportLogic.this.getController().getFps()));
                builder.kv("enable_sr", Boolean.valueOf(VideoReportLogic.this.getController().enableSuperResolution()));
                builder.kv("support_sr", Boolean.valueOf(VideoReportLogic.this.getController().supportSuperResolution()));
                return builder;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002a A[Catch: all -> 0x0064, PHI: r4
      0x002a: PHI (r4v3 java.lang.String) = (r4v0 java.lang.String), (r4v4 java.lang.String) binds: [B:16:0x0028, B:14:0x0024] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:3:0x0001, B:8:0x0008, B:10:0x0018, B:13:0x0020, B:17:0x002a, B:20:0x0032, B:22:0x0044, B:23:0x004a, B:24:0x005d), top: B:30:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030 A[PHI: r4
      0x0030: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:16:0x0028, B:18:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void recordVideoCastingError(com.tt.miniapp.component.nativeview.api.VideoModelWrap r13, com.tt.miniapp.video.event.VideoErrorCode2.ErrorInfo r14) {
        /*
            r12 = this;
            monitor-enter(r12)
            boolean r0 = r12.isReportedVideoCastError     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L7
            monitor-exit(r12)
            return
        L7:
            r0 = 1
            r12.isReportedVideoCastError = r0     // Catch: java.lang.Throwable -> L64
            com.tt.miniapp.video.report.VideoReporter r1 = r12.videoReporter     // Catch: java.lang.Throwable -> L64
            org.json.JSONObject r0 = com.tt.miniapp.video.event.VideoModelWrapExtKt.getSource(r13)     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> L64
            com.tt.miniapp.video.report.VideoReportLogic$EnumSourceType r3 = r12.sourceType     // Catch: java.lang.Throwable -> L64
            if (r14 == 0) goto L1d
            int r6 = r14.getCode()     // Catch: java.lang.Throwable -> L64
            goto L1e
        L1d:
            r6 = 0
        L1e:
            if (r14 == 0) goto L26
            java.lang.String r4 = r14.getMsg()     // Catch: java.lang.Throwable -> L64
            if (r4 != 0) goto L2a
        L26:
            java.lang.String r4 = ""
            if (r14 == 0) goto L30
        L2a:
            java.lang.String r5 = r14.getType()     // Catch: java.lang.Throwable -> L64
            if (r5 != 0) goto L32
        L30:
            java.lang.String r5 = ""
        L32:
            com.tt.miniapp.video.report.NaVideoInfo r0 = r12.getNaVideoInfo()     // Catch: java.lang.Throwable -> L64
            java.lang.String r7 = r0.routeId     // Catch: java.lang.Throwable -> L64
            boolean r8 = r12.cached     // Catch: java.lang.Throwable -> L64
            long r9 = r12.cacheSize     // Catch: java.lang.Throwable -> L64
            com.tt.miniapp.video.report.VideoReportLogic$Companion r0 = com.tt.miniapp.video.report.VideoReportLogic.Companion     // Catch: java.lang.Throwable -> L64
            boolean r0 = r0.getUseEngineFileFormat()     // Catch: java.lang.Throwable -> L64
            if (r0 == 0) goto L5d
            com.tt.miniapp.video.base.TTBaseVideoController r0 = r12.controller     // Catch: java.lang.Throwable -> L64
            com.tt.miniapp.video.report.VideoReportLogic$VideoFormat r11 = r0.getContainerFormat()     // Catch: java.lang.Throwable -> L64
        L4a:
            java.lang.String r0 = "toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "routeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L64
            java.lang.String r0 = "if (useEngineFileFormat)…ideoModelWrap.getFormat()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)     // Catch: java.lang.Throwable -> L64
            r1.reportVideoCastingError(r2, r3, r4, r5, r6, r7, r8, r9, r11)     // Catch: java.lang.Throwable -> L64
            goto L62
        L5d:
            com.tt.miniapp.video.report.VideoReportLogic$VideoFormat r11 = com.tt.miniapp.video.event.VideoModelWrapExtKt.getFormat(r13)     // Catch: java.lang.Throwable -> L64
            goto L4a
        L62:
            monitor-exit(r12)
            return
        L64:
            r0 = move-exception
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.report.VideoReportLogic.recordVideoCastingError(com.tt.miniapp.component.nativeview.api.VideoModelWrap, com.tt.miniapp.video.event.VideoErrorCode2$ErrorInfo):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030 A[PHI: r15
      0x0030: PHI (r15v3 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:12:0x002e, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[PHI: r15
      0x0036: PHI (r15v2 java.lang.String) = (r15v0 java.lang.String), (r15v3 java.lang.String) binds: [B:12:0x002e, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recordVideoSeekResult(com.tt.miniapp.video.report.VideoReportLogic.EnumStatus r23, com.tt.miniapp.video.event.VideoErrorCode2.ErrorInfo r24) {
        /*
            r22 = this;
            r3 = r22
            com.tt.miniapp.video.report.VideoReportLogic$VideoSeekInfo r5 = r3.videoSeekInfo
            if (r5 == 0) goto L5e
            com.tt.miniapp.video.report.VideoReporter r7 = r3.videoReporter
            com.tt.miniapp.component.nativeview.api.VideoModelWrap r8 = r5.getVideoModelWrap()
            com.tt.miniapp.video.report.VideoReportLogic$EnumSourceType r9 = r5.getSourceType()
            int r10 = r5.getPosition()
            long r12 = android.os.SystemClock.elapsedRealtime()
            long r0 = r5.getStartTime()
            long r12 = r12 - r0
            if (r24 == 0) goto L6b
            int r14 = r24.getCode()
        L23:
            java.lang.String r0 = ""
            if (r24 == 0) goto L2d
            java.lang.String r15 = r24.getMsg()
            if (r15 != 0) goto L30
        L2d:
            r15 = r0
            if (r24 == 0) goto L36
        L30:
            java.lang.String r16 = r24.getType()
            if (r16 != 0) goto L38
        L36:
            r16 = r0
        L38:
            boolean r4 = r3.cached
            long r0 = r3.cacheSize
            com.tt.miniapp.video.report.VideoReportLogic$Companion r2 = com.tt.miniapp.video.report.VideoReportLogic.Companion
            boolean r2 = r2.getUseEngineFileFormat()
            if (r2 == 0) goto L62
            com.tt.miniapp.video.base.TTBaseVideoController r2 = r3.controller
            com.tt.miniapp.video.report.VideoReportLogic$VideoFormat r2 = r2.getContainerFormat()
        L4a:
            java.lang.String r6 = "if (useEngineFileFormat)…ideoModelWrap.getFormat()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            java.lang.String r21 = r5.getAction()
            r11 = r23
            r20 = r2
            r18 = r0
            r17 = r4
            r7.reportVideoSeekResult(r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r20, r21)
        L5e:
            r0 = 0
            r3.videoSeekInfo = r0
            return
        L62:
            com.tt.miniapp.component.nativeview.api.VideoModelWrap r2 = r5.getVideoModelWrap()
            com.tt.miniapp.video.report.VideoReportLogic$VideoFormat r2 = com.tt.miniapp.video.event.VideoModelWrapExtKt.getFormat(r2)
            goto L4a
        L6b:
            r14 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.report.VideoReportLogic.recordVideoSeekResult(com.tt.miniapp.video.report.VideoReportLogic$EnumStatus, com.tt.miniapp.video.event.VideoErrorCode2$ErrorInfo):void");
    }

    public final synchronized void recordVideoStuckEnd(VideoModelWrap videoModelWrap, String stuckType) {
        VideoFormat format;
        Intrinsics.checkNotNullParameter(stuckType, "stuckType");
        VideoStuckInfo videoStuckInfo = this.videoStuckInfo;
        if (videoStuckInfo != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - videoStuckInfo.getStartTime();
            if (!this.isReportedStuckError) {
                this.isReportedStuckError = true;
                VideoReporter videoReporter = this.videoReporter;
                EnumSourceType enumSourceType = this.sourceType;
                String msg = videoStuckInfo.getErrorInfo().getMsg();
                if (msg == null) {
                    msg = "";
                }
                String type = videoStuckInfo.getErrorInfo().getType();
                int code = videoStuckInfo.getErrorInfo().getCode();
                String stuckAction = videoStuckInfo.getStuckAction();
                String str = getNaVideoInfo().routeId;
                Intrinsics.checkNotNullExpressionValue(str, "naVideoInfo.routeId");
                boolean z = this.cached;
                long j = this.cacheSize;
                if (Companion.getUseEngineFileFormat()) {
                    format = this.controller.getContainerFormat();
                } else {
                    format = VideoModelWrapExtKt.getFormat(videoModelWrap);
                }
                Intrinsics.checkNotNullExpressionValue(format, "if (useEngineFileFormat)…ideoModelWrap.getFormat()");
                videoReporter.reportVideoStuck(videoModelWrap, enumSourceType, msg, type, code, stuckAction, stuckType, jCurrentTimeMillis, str, z, j, format);
            }
        }
        this.videoStuckInfo = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0011, B:13:0x0028, B:15:0x002d, B:26:0x0058, B:28:0x005c, B:29:0x006b, B:31:0x0071, B:32:0x009b, B:34:0x00a2, B:37:0x00ba, B:39:0x00db, B:40:0x00e1, B:41:0x00ec, B:18:0x0041, B:21:0x004e), top: B:47:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0011, B:13:0x0028, B:15:0x002d, B:26:0x0058, B:28:0x005c, B:29:0x006b, B:31:0x0071, B:32:0x009b, B:34:0x00a2, B:37:0x00ba, B:39:0x00db, B:40:0x00e1, B:41:0x00ec, B:18:0x0041, B:21:0x004e), top: B:47:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00db A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0011, B:13:0x0028, B:15:0x002d, B:26:0x0058, B:28:0x005c, B:29:0x006b, B:31:0x0071, B:32:0x009b, B:34:0x00a2, B:37:0x00ba, B:39:0x00db, B:40:0x00e1, B:41:0x00ec, B:18:0x0041, B:21:0x004e), top: B:47:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ec A[Catch: all -> 0x00f3, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0011, B:13:0x0028, B:15:0x002d, B:26:0x0058, B:28:0x005c, B:29:0x006b, B:31:0x0071, B:32:0x009b, B:34:0x00a2, B:37:0x00ba, B:39:0x00db, B:40:0x00e1, B:41:0x00ec, B:18:0x0041, B:21:0x004e), top: B:47:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void recordVideoVolumePictureError(com.tt.miniapp.component.nativeview.api.VideoModelWrap r18, com.ss.ttvideoengine.VideoEngineInfos r19) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.report.VideoReportLogic.recordVideoVolumePictureError(com.tt.miniapp.component.nativeview.api.VideoModelWrap, com.ss.ttvideoengine.VideoEngineInfos):void");
    }

    public final synchronized void recordVideoInitialResult(EnumStatus status, VideoErrorCode2.ErrorInfo errorInfo) {
        String msg;
        String type;
        VideoFormat format;
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        VideoInitialInfo videoInitialInfo = this.videoInitialInfo;
        if (videoInitialInfo != null) {
            int code = 0;
            if (videoInitialInfo.getVideoModelWrap() != null) {
                getNaVideoInfo().autoPlay = videoInitialInfo.getVideoModelWrap().autoplay;
                getNaVideoInfo().routeId = videoInitialInfo.getVideoModelWrap().routeId;
                getNaVideoInfo().videoId = videoInitialInfo.getVideoModelWrap().getRealComponentId();
                NaVideoInfo naVideoInfo = getNaVideoInfo();
                if (!TextUtils.isEmpty(videoInitialInfo.getVideoModelWrap().poster)) {
                    z = true;
                } else {
                    z = false;
                }
                naVideoInfo.hasPoster = z;
                getNaVideoInfo().src = videoInitialInfo.getVideoModelWrap().src;
                getNaVideoInfo().usePrerender = this.usePrerender;
                getNaVideoInfo().prerenderStatus = this.prerenderStatus;
                getNaVideoInfo().reusedVideoAcrossPages = this.reusedVideoAcrossPages;
            }
            VideoReporter videoReporter = this.videoReporter;
            VideoModelWrap videoModelWrap = videoInitialInfo.getVideoModelWrap();
            EnumSourceType sourceType = videoInitialInfo.getSourceType();
            EnumInitialScene scene = videoInitialInfo.getScene();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - videoInitialInfo.getStartTime();
            if (errorInfo != null) {
                code = errorInfo.getCode();
            }
            if (errorInfo == null || (msg = errorInfo.getMsg()) == null) {
                msg = "";
            }
            if (errorInfo == null || (type = errorInfo.getType()) == null) {
                type = "";
            }
            String str = getNaVideoInfo().routeId;
            Intrinsics.checkNotNullExpressionValue(str, "naVideoInfo.routeId");
            boolean z2 = this.cached;
            long j = this.cacheSize;
            long j2 = this.durationWaitingSurface;
            if (Companion.getUseEngineFileFormat()) {
                format = this.controller.getContainerFormat();
            } else {
                format = VideoModelWrapExtKt.getFormat(videoInitialInfo.getVideoModelWrap());
            }
            Intrinsics.checkNotNullExpressionValue(format, "if (useEngineFileFormat)…ideoModelWrap.getFormat()");
            videoReporter.reportVideoInitialPlayResult(videoModelWrap, sourceType, scene, status, jElapsedRealtime, code, msg, type, str, z2, j, j2, format);
            if (errorInfo != null) {
                getNaVideoInfo().errCode = Integer.valueOf(errorInfo.getCode());
                getNaVideoInfo().errType = errorInfo.getType();
                getNaVideoInfo().errMsg = errorInfo.getMsg();
            }
        }
        this.videoInitialInfo = null;
        if (!this.isPrerender && !this.isPrerenderForScreen) {
            ((PageTimeline) this.appContext.getService(PageTimeline.class)).firstVideoInfo(getNaVideoInfo());
        }
    }

    public final void reportVideoSelectionResult(VideoModelWrap videoModelWrap, VideoResolutionHelper.ResolutionInfo resolutionInfo, long j) {
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        VideoSelectionInfoCollector videoSelectionInfoCollector = new VideoSelectionInfoCollector();
        videoSelectionInfoCollector.onInfo(-1, "curve_strategy", "default");
        reportVideoSelectionResult(videoModelWrap, resolutionInfo, videoSelectionInfoCollector, j);
    }

    public final synchronized void recordVideoInitialResult(EnumStatus status, int i, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == EnumStatus.FAIL) {
            recordVideoInitialResult(status, VideoErrorCode2.Companion.getNewErrorInfoByErrNo(Integer.valueOf(i), str));
        } else {
            recordVideoInitialResult(status, (VideoErrorCode2.ErrorInfo) null);
        }
    }

    public final synchronized void recordVideoSeekResult(EnumStatus status, int i, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == EnumStatus.FAIL) {
            recordVideoSeekResult(status, VideoErrorCode2.Companion.getNewErrorInfoByErrNo(Integer.valueOf(i), str));
        } else {
            recordVideoSeekResult(status, (VideoErrorCode2.ErrorInfo) null);
        }
    }

    public final synchronized void recordVideoSeek(VideoModelWrap videoModelWrap, int i, VideoEvents.OnVideoLogicEvent.Action action) {
        String str;
        VideoFormat format;
        Intrinsics.checkNotNullParameter(action, "action");
        int i2 = WhenMappings.$EnumSwitchMapping$0[action.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                str = "other";
            } else {
                str = "ui";
            }
        } else {
            str = "context";
        }
        this.videoSeekInfo = new VideoSeekInfo(videoModelWrap, this.sourceType, SystemClock.elapsedRealtime(), i, str);
        VideoReporter videoReporter = this.videoReporter;
        EnumSourceType enumSourceType = this.sourceType;
        boolean z = this.cached;
        long j = this.cacheSize;
        if (Companion.getUseEngineFileFormat()) {
            format = this.controller.getContainerFormat();
        } else {
            format = VideoModelWrapExtKt.getFormat(videoModelWrap);
        }
        Intrinsics.checkNotNullExpressionValue(format, "if (useEngineFileFormat)…ideoModelWrap.getFormat()");
        videoReporter.reportVideoSeek(videoModelWrap, enumSourceType, z, j, format, str);
    }

    public final void reportVideoSrResult(VideoModelWrap videoModel, boolean z, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.videoReporter.reportVideoSrResult(videoModel, z, i, errorMsg);
    }

    public final synchronized void recordVideoStuck(final VideoModelWrap videoModelWrap, int i, int i2, int i3) {
        int i4;
        String str;
        if (i2 == 0) {
            return;
        }
        if (i == 0) {
            i4 = 58;
        } else {
            i4 = 59;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                str = "resolution";
            } else {
                str = "none";
            }
        } else {
            str = "seek";
        }
        VideoErrorCode2.ErrorInfo newErrorInfoByErrorCode = VideoErrorCode2.Companion.getNewErrorInfoByErrorCode(i4, null);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "videoModelWrap.getSource().toString()");
        this.videoStuckInfo = new VideoStuckInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, newErrorInfoByErrorCode, str, System.currentTimeMillis());
        if (!this.isReportedStuckError) {
            BdpPool.postLogic(30000L, new Runnable() { // from class: com.tt.miniapp.video.report.VideoReportLogic.recordVideoStuck.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!VideoReportLogic.this.isReportedStuckError) {
                        VideoReportLogic.this.recordVideoStuckEnd(videoModelWrap, "timeout");
                    }
                }
            });
        }
    }

    public final void reportVideoSelectionResult(VideoModelWrap videoModelWrap, VideoResolutionHelper.ResolutionInfo resolutionInfo, VideoSelectionInfoCollector videoSelectionInfoCollector, long j) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        if (videoSelectionInfoCollector == null) {
            return;
        }
        VideoReporter videoReporter = this.videoReporter;
        String string = resolutionInfo.resolution.toString(VideoRef.TYPE_VIDEO);
        Intrinsics.checkNotNullExpressionValue(string, "resolutionInfo.resolutio…ring(VideoRef.TYPE_VIDEO)");
        long j2 = resolutionInfo.bitrate;
        String str = (String) videoSelectionInfoCollector.getSelectionInfo("curve_strategy");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = (String) videoSelectionInfoCollector.getSelectionInfo("filter_strategy");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) videoSelectionInfoCollector.getSelectionInfo("filter_result");
        if (str4 != null) {
            str2 = str4;
        }
        Long l = (Long) videoSelectionInfoCollector.getSelectionInfo("calculate_speed_duration");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        videoReporter.reportVideoSelectionResult(videoModelWrap, string, j2, str, str3, str2, jLongValue, j);
    }

    public final synchronized void recordVideoInitial(VideoModelWrap videoModelWrap, EnumInitialScene scene, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i;
        int i2;
        String str;
        boolean zBooleanValue;
        String str2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        boolean zBooleanValue2 = false;
        this.isReportedVolumePictureError = false;
        this.isReportedStuckError = false;
        if (videoModelWrap == null) {
            z3 = false;
        } else {
            z3 = videoModelWrap.prerender;
        }
        this.isPrerender = z3;
        if (videoModelWrap == null) {
            z4 = false;
        } else {
            z4 = videoModelWrap.preRenderMode;
        }
        this.isPrerenderForScreen = z4;
        if (videoModelWrap == null) {
            z5 = false;
        } else {
            z5 = videoModelWrap.usePrerender;
        }
        this.usePrerender = z5;
        this.usePrerenderForScreen = z;
        if (videoModelWrap == null) {
            i = 0;
        } else {
            i = videoModelWrap.prerenderStatus;
        }
        this.prerenderStatus = i;
        if (z2) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.prerenderStatusForScreen = i2;
        this.cached = false;
        this.cacheSize = 0L;
        this.durationWaitingSurface = -1L;
        if (videoModelWrap != null && (str = videoModelWrap.routeId) != null && str.length() != 0) {
            Boolean routeLCPState = ((PageTimeline) this.appContext.getService(PageTimeline.class)).getRouteLCPState(str);
            if (routeLCPState != null) {
                zBooleanValue = routeLCPState.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.isPageLcpCompleted = zBooleanValue;
            HashMap<String, Integer> map = pageVideoIndexMap;
            Integer num = map.get(str);
            if (num == null) {
                num = 0;
                map.put(str, num);
            }
            this.pageVideoIndex = num.intValue();
            this.pageVideoIndex++;
            map.put(str, Integer.valueOf(this.pageVideoIndex));
            HashMap<String, Integer> map2 = uniqueVideoIndexMap;
            String uniqueId = this.appContext.getUniqueId();
            Integer num2 = map2.get(uniqueId);
            if (num2 == null) {
                num2 = 0;
                map2.put(uniqueId, num2);
            }
            this.uniqueVideoIndex = num2.intValue();
            String uniqueId2 = this.appContext.getUniqueId();
            this.uniqueVideoIndex++;
            map2.put(uniqueId2, Integer.valueOf(this.uniqueVideoIndex));
            RouteType routeType = ((PageTimeline) this.appContext.getService(PageTimeline.class)).getRouteType(str);
            if (routeType == null || (str2 = routeType.name) == null) {
                str2 = "";
            }
            this.currentRouteType = str2;
        }
        PageTimeline pageTimeline = (PageTimeline) this.appContext.getService(PageTimeline.class);
        Boolean routeLCPState2 = pageTimeline.getRouteLCPState(pageTimeline.getCurLaunchRouteId());
        if (routeLCPState2 != null) {
            zBooleanValue2 = routeLCPState2.booleanValue();
        }
        this.isLaunchLcpCompleted = zBooleanValue2;
        cancelVideoSeek();
        this.videoInitialInfo = new VideoInitialInfo(videoModelWrap, this.sourceType, scene, SystemClock.elapsedRealtime());
        this.videoReporter.reportVideoInitialPlay(videoModelWrap, this.sourceType, scene);
    }
}
