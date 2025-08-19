package com.tt.miniapp.video.report;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.video.event.VideoModelWrapExtKt;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.tt.miniapp.video.utils.VideoLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoReporter {
    public static final Companion Companion = new Companion();
    public static final HashMap<Integer, Long> preCreateSurfaceTimestampMap = new HashMap<>();
    public String TAG$1;
    public final BdpAppContext appContext;
    public volatile long bitrate;
    public volatile String pageUrl;
    public Proxy proxy;
    public final String renderType;

    public static class Proxy {
        public Event.Builder appendEventParam(Event.Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return builder;
        }

        public String getEventName(String origin) {
            Intrinsics.checkNotNullParameter(origin, "origin");
            return origin;
        }

        public boolean isPrerender() {
            return false;
        }

        public boolean isPrerenderForScreen() {
            return false;
        }
    }

    @JvmStatic
    public static final void reportPreCreateSurfaceAsyncResult(int i, int i2, BdpAppContext bdpAppContext) {
        Companion.reportPreCreateSurfaceAsyncResult(i, i2, bdpAppContext);
    }

    @JvmStatic
    public static final void reportPreCreateSurfaceSyncResult(int i, BdpAppContext bdpAppContext) {
        Companion.reportPreCreateSurfaceSyncResult(i, bdpAppContext);
    }

    @JvmStatic
    public static final void reportSurfaceError(int i, String str, BdpAppContext bdpAppContext) {
        Companion.reportSurfaceError(i, str, bdpAppContext);
    }

    @JvmStatic
    public static final void reportSurfaceStep(String str, String str2, String str3, BdpAppContext bdpAppContext) {
        Companion.reportSurfaceStep(str, str2, str3, bdpAppContext);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final long getBitrate() {
        return this.bitrate;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final Proxy getProxy() {
        return this.proxy;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final void setBitrate(long j) {
        this.bitrate = j;
    }

    public final void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public final void setProxy(Proxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "<set-?>");
        this.proxy = proxy;
    }

    public final void applyTagPrefix(String tagPrefix) {
        Intrinsics.checkNotNullParameter(tagPrefix, "tagPrefix");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tagPrefix);
        sb.append("VideoReporter");
        this.TAG$1 = StringBuilderCache.release(sb);
    }

    private final Event.Builder appendCommonParams(Event.Builder builder) {
        builder.kv("isWeb", Boolean.FALSE);
        builder.kv("renderType", this.renderType);
        builder.kv("pageUrl", this.pageUrl);
        builder.kv("bitrate", Long.valueOf(this.bitrate));
        this.proxy.appendEventParam(builder);
        return builder;
    }

    public VideoReporter(BdpAppContext appContext, String renderType) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        this.appContext = appContext;
        this.renderType = renderType;
        this.TAG$1 = "video_VideoReporter";
        this.proxy = new Proxy();
    }

    private final Event.Builder print(Event.Builder builder, String str) {
        String str2 = this.TAG$1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(builder.obtainPrintMessage());
        sb.append(", renderType=");
        sb.append(this.renderType);
        sb.append(", isPrerender=");
        sb.append(this.proxy.isPrerender());
        BdpLogger.i(str2, StringBuilderCache.release(sb));
        return builder;
    }

    public static final class Companion {
        public final void reportPreCreateSurfaceCanceled(int i, BdpAppContext bdpAppContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPreCreateSurfaceCanceled, requestId: ");
            sb.append(i);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            Long lRemove = VideoReporter.preCreateSurfaceTimestampMap.remove(Integer.valueOf(i));
            if (lRemove == null) {
                lRemove = 0L;
            }
            long jLongValue = lRemove.longValue();
            if (jLongValue <= 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            Event.Builder builder = Event.builder("mp_prerender_video_surface_canceled", bdpAppContext, null, null);
            builder.kv("duration", Long.valueOf(jCurrentTimeMillis));
            builder.flush();
        }

        @JvmStatic
        public final void reportPreCreateSurfaceSyncResult(int i, BdpAppContext bdpAppContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPreCreateSurfaceSyncResult, id: ");
            sb.append(i);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            if (i > 0) {
                VideoReporter.preCreateSurfaceTimestampMap.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
            }
            Event.Builder builder = Event.builder("mp_prerender_video_surface_sync_result", bdpAppContext, null, null);
            if (i > 0) {
                builder.kv("errNo", 0);
            } else {
                builder.kv("errNo", 137961);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preCreatePlugin error, requestId = ");
                sb2.append(i);
                builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb2));
            }
            builder.flush();
        }

        public final void reportPreCreatedPlugin(int i, BdpAppContext bdpAppContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPreCreatedPlugin, requestId: ");
            sb.append(i);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = VideoReporter.preCreateSurfaceTimestampMap.get(Integer.valueOf(i));
            if (l == null) {
                l = 0L;
            }
            long jLongValue = jCurrentTimeMillis - l.longValue();
            Event.Builder builder = Event.builder("mp_prerender_video_surface_created_plugin", bdpAppContext, null, null);
            builder.kv("duration", Long.valueOf(jLongValue));
            builder.flush();
        }

        public final void reportPreCreatedSurface(int i, BdpAppContext bdpAppContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPreCreatedSurface, requestId: ");
            sb.append(i);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            Long lRemove = VideoReporter.preCreateSurfaceTimestampMap.remove(Integer.valueOf(i));
            if (lRemove == null) {
                lRemove = 0L;
            }
            long jLongValue = lRemove.longValue();
            if (jLongValue <= 0) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            Event.Builder builder = Event.builder("mp_prerender_video_surface_created_surface", bdpAppContext, null, null);
            builder.kv("duration", Long.valueOf(jCurrentTimeMillis));
            builder.flush();
        }

        @JvmStatic
        public final void reportSurfaceError(int i, String errorMsg, BdpAppContext bdpAppContext) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportSurfaceError, error code: ");
            sb.append(i);
            sb.append(", msg: ");
            sb.append(errorMsg);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            Event.Builder builder = Event.builder("mp_video_temp_surface_error", bdpAppContext, null, null);
            builder.kv("errorCode", Integer.valueOf(i));
            builder.kv("errorMsg", errorMsg);
            builder.flush();
        }

        @JvmStatic
        public final void reportPreCreateSurfaceAsyncResult(int i, int i2, BdpAppContext bdpAppContext) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportPreCreateSurfaceAsyncResult, requestId: ");
            sb.append(i);
            sb.append(", state: ");
            sb.append(i2);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = VideoReporter.preCreateSurfaceTimestampMap.get(Integer.valueOf(i));
            if (l == null) {
                l = 0L;
            }
            long jLongValue = jCurrentTimeMillis - l.longValue();
            Event.Builder builder = Event.builder("mp_prerender_video_surface_async_result", bdpAppContext, null, null);
            if (i2 >= 0) {
                builder.kv("errNo", 0);
            } else {
                builder.kv("errNo", 137962);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preCreateStateChange error, state = ");
                sb2.append(i2);
                builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, StringBuilderCache.release(sb2));
            }
            builder.kv("duration", Long.valueOf(jLongValue));
            builder.flush();
        }

        @JvmStatic
        public final void reportSurfaceStep(String stepName, String msg1, String msg2, BdpAppContext bdpAppContext) {
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(msg1, "msg1");
            Intrinsics.checkNotNullParameter(msg2, "msg2");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportSurfaceStep, step: ");
            sb.append(stepName);
            sb.append(", msg1: ");
            sb.append(msg1);
            sb.append(", msg2: ");
            sb.append(msg2);
            VideoLogger.i("VideoReporter", StringBuilderCache.release(sb));
            Event.Builder builder = Event.builder("mp_video_temp_surface_step", bdpAppContext, null, null);
            builder.kv("stepName", stepName);
            builder.kv("msg1", msg1);
            builder.kv("msg2", msg2);
            builder.flush();
        }
    }

    private final JSONObject diagnosePoint(String str, Function1<? super JSONObject, Unit> function1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", str);
        jSONObject.put("timestamp", System.currentTimeMillis());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        function1.invoke(jSONObject2);
        jSONObject2.put("isWeb", false);
        jSONObject2.put("renderType", this.renderType);
        jSONObject2.put("pageUrl", this.pageUrl);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("common", new JSONObject());
        jSONObject3.put("na_diagnose_type", "video_error");
        return jSONObject;
    }

    public final void reportVideoControlClick(String str, JSONObject jSONObject) {
        Iterator<String> itKeys;
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_control"), this.appContext, null, null);
        builder.kv("type", str);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj != null) {
                    builder.kv(next, obj);
                }
            }
        }
        builder.kv("isWeb", Boolean.FALSE);
        print(builder, "reportVideoControlClick");
        builder.flush();
    }

    private final Event.Builder appendResourceParams(Event.Builder builder, VideoModelWrap videoModelWrap) throws JSONException {
        DefinitionEntity definitionEntity;
        Object objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (videoModelWrap != null) {
            String str = videoModelWrap.src;
            if (str != null && str.length() != 0 && str != null) {
                builder.kv("src", str);
            }
            if (videoModelWrap != null && (definitionEntity = videoModelWrap.definition) != null) {
                if (videoModelWrap.currentResolution != null) {
                    VideoResolutionHelper.ResolutionInfo[] resolutionInfos = VideoResolutionHelper.entityArray2ResolutionInfoArray(definitionEntity.list);
                    if (resolutionInfos != null && resolutionInfos.length != 0) {
                        Intrinsics.checkNotNullExpressionValue(resolutionInfos, "resolutionInfos");
                        for (VideoResolutionHelper.ResolutionInfo resolutionInfo : resolutionInfos) {
                            if (resolutionInfo.resolution == videoModelWrap.currentResolution) {
                                JSONObject jSONObject = resolutionInfo.toJSONObject();
                                if (jSONObject == null || (objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                                    objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                }
                                builder.kv("current_definition_item", objCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        }
                    }
                    String string = videoModelWrap.currentResolution.toString(VideoRef.TYPE_VIDEO);
                    Intrinsics.checkNotNullExpressionValue(string, "videoModel.currentResolution.toString(TYPE_VIDEO)");
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    Object upperCase = string.toUpperCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    builder.kv("current_resolution", upperCase);
                }
                JSONObject jSONObject2 = definitionEntity.toJSONObject();
                if (jSONObject2 != null) {
                    jSONObject2.remove("list");
                    builder.kv("definition_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
            }
        }
        return builder;
    }

    public final void reportVideoInitialPlay(VideoModelWrap videoModelWrap, VideoReportLogic.EnumSourceType type, VideoReportLogic.EnumInitialScene initialScene) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(initialScene, "initialScene");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_initial_play"), this.appContext, null, null);
        builder.kv("source", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap)));
        builder.kv("type", type.getStrType());
        builder.kv("initialScene", initialScene.getStrScene());
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoInitialPlay");
        builder.flush();
    }

    public final void reportVideoSrResult(VideoModelWrap videoModel, boolean z, int i, String errorMsg) {
        String str;
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_sr_result"), this.appContext, null, null);
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("status", str);
        builder.kv("errCode", Integer.valueOf(i));
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errorMsg);
        appendCommonParams(builder);
        appendResourceParams(builder, videoModel);
        print(builder, "reportVideoSrResult");
        builder.flush();
    }

    public final void reportVideoCasting(String source, VideoReportLogic.EnumSourceType type, boolean z, long j, VideoReportLogic.VideoFormat videoFormat) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_casting"), this.appContext, null, null);
        builder.kv("source", source);
        builder.kv("type", type.getStrType());
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j));
        builder.kv("video_format", videoFormat.getFormat());
        appendCommonParams(builder);
        print(builder, "reportVideoCasting");
        builder.flush();
    }

    public final void reportVideoSeek(VideoModelWrap videoModelWrap, VideoReportLogic.EnumSourceType type, boolean z, long j, VideoReportLogic.VideoFormat videoFormat, String action) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        Intrinsics.checkNotNullParameter(action, "action");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_seek"), this.appContext, null, null);
        builder.kv("source", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap)));
        builder.kv("type", type.getStrType());
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j));
        builder.kv("video_format", videoFormat.getFormat());
        builder.kv("seek_action", action);
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoSeek");
        builder.flush();
    }

    public final void reportVideoSelectionResult(VideoModelWrap videoModelWrap, String definition, long j, String strategy, String filterStrategy, String filterResult, long j2, long j3) throws JSONException {
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(filterStrategy, "filterStrategy");
        Intrinsics.checkNotNullParameter(filterResult, "filterResult");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_definition_select_result"), this.appContext, null, null);
        builder.kv("definition_name", definition);
        builder.kv("definition_bitrate", Long.valueOf(j));
        builder.kv("definition_strategy", strategy);
        builder.kv("definition_filter_name_list", filterStrategy);
        builder.kv("definition_filter_list", filterResult);
        builder.kv("cal_speed_duration", Long.valueOf(j2));
        builder.kv("duration", Long.valueOf(j3));
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoSelectionResult");
        builder.flush();
    }

    public final void reportVideoCastingError(final String source, final VideoReportLogic.EnumSourceType type, final String errMsg, final String errorType, final int i, String routeId, boolean z, long j, VideoReportLogic.VideoFormat videoFormat) throws JSONException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_casting_error"), this.appContext, null, null);
        builder.kv("source", source);
        builder.kv("type", type.getStrType());
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        builder.kv("errorType", errorType);
        builder.kv("errorCode", Integer.valueOf(i));
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j));
        builder.kv("video_format", videoFormat.getFormat());
        appendCommonParams(builder);
        print(builder, "reportVideoCastingError");
        builder.flush();
        ((PageTimeline) this.appContext.getService(PageTimeline.class)).diagnosePointEvent(routeId, diagnosePoint("mp_video_casting_error", new Function1<JSONObject, Unit>() { // from class: com.tt.miniapp.video.report.VideoReporter$reportVideoCastingError$point$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                params.put("source", source);
                params.put("type", type.getStrType());
                params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                params.put("errorType", errorType);
                params.put("errorCode", i);
                return Unit.INSTANCE;
            }
        }));
    }

    public final void reportVideoVolumePictureError(VideoModelWrap videoModelWrap, final VideoReportLogic.EnumSourceType type, final int i, final String errMsg, final String errorType, final int i2, final String desc, final String routeId, boolean z, long j, VideoReportLogic.VideoFormat videoFormat) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "videoModel.getSource().toString()");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_volume_picture"), this.appContext, null, null);
        builder.kv("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builder.kv("type", type.getStrType());
        builder.kv("volumePictureType", Integer.valueOf(i));
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        builder.kv("errorType", errorType);
        builder.kv("errorCode", Integer.valueOf(i2));
        builder.kv("desc", desc);
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j));
        builder.kv("video_format", videoFormat.getFormat());
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoVolumePictureError");
        builder.flush();
        ((PageTimeline) this.appContext.getService(PageTimeline.class)).diagnosePointEvent(routeId, diagnosePoint("mp_video_volume_picture", new Function1<JSONObject, Unit>() { // from class: com.tt.miniapp.video.report.VideoReporter$reportVideoVolumePictureError$point$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                params.put("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                params.put("type", type.getStrType());
                params.put("volumePictureType", i);
                params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                params.put("errorType", errorType);
                params.put("errorCode", i2);
                params.put("desc", desc);
                VideoComponentExistsChecker.VideoPermData perfData = VideoComponentExistsChecker.INSTANCE.getPerfData(routeId, this.getAppContext());
                params.put("cpu_usage", Float.valueOf(perfData.getCpuUsage()));
                params.put("mem_app_usage_rate", Float.valueOf(perfData.getMemUsage()));
                return Unit.INSTANCE;
            }
        }));
    }

    public final void reportVideoSeekResult(VideoModelWrap videoModelWrap, VideoReportLogic.EnumSourceType type, int i, VideoReportLogic.EnumStatus status, long j, int i2, String errMsg, String errorType, boolean z, long j2, VideoReportLogic.VideoFormat videoFormat, String action) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        Intrinsics.checkNotNullParameter(action, "action");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_seek_result"), this.appContext, null, null);
        builder.kv("source", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap)));
        builder.kv("type", type.getStrType());
        builder.kv("position", Integer.valueOf(i));
        builder.kv("status", status.getStrStatus());
        builder.kv("duration", Long.valueOf(j));
        builder.kv("errorCode", Integer.valueOf(i2));
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        builder.kv("errorType", errorType);
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j2));
        builder.kv("video_format", videoFormat.getFormat());
        builder.kv("seek_action", action);
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoSeekResult");
        builder.flush();
    }

    public final void reportVideoStuck(VideoModelWrap videoModelWrap, final VideoReportLogic.EnumSourceType type, final String errMsg, final String errorType, final int i, final String stuckAction, String stuckType, final long j, final String routeId, boolean z, long j2, VideoReportLogic.VideoFormat videoFormat) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(stuckAction, "stuckAction");
        Intrinsics.checkNotNullParameter(stuckType, "stuckType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "videoModel.getSource().toString()");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_stuck"), this.appContext, null, null);
        builder.kv("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builder.kv("type", type.getStrType());
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        builder.kv("errorType", errorType);
        builder.kv("errorCode", Integer.valueOf(i));
        builder.kv("stuckAction", stuckAction);
        builder.kv("stuckType", stuckAction);
        builder.kv("duration", Long.valueOf(j));
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j2));
        builder.kv("video_format", videoFormat.getFormat());
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoStuck");
        builder.flush();
        final JSONObject jSONObjectDiagnosePoint = diagnosePoint("mp_video_stuck", new Function1<JSONObject, Unit>() { // from class: com.tt.miniapp.video.report.VideoReporter$reportVideoStuck$point$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                params.put("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                params.put("type", type.getStrType());
                params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                params.put("errorType", errorType);
                params.put("errorCode", i);
                params.put("stuckAction", stuckAction);
                params.put("stuckType", stuckAction);
                params.put("duration", j);
                return Unit.INSTANCE;
            }
        });
        new VideoComponentExistsChecker.VideoNetParams("", 0, 0).createVideoNetParams(new VideoComponentExistsChecker.NetParamReqCallback() { // from class: com.tt.miniapp.video.report.VideoReporter.reportVideoStuck.1
            @Override // com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker.NetParamReqCallback
            public void onResult(VideoComponentExistsChecker.VideoNetParams videoNetParams) throws JSONException {
                Intrinsics.checkNotNullParameter(videoNetParams, "videoNetParams");
                JSONObject jSONObjectOptJSONObject = jSONObjectDiagnosePoint.optJSONObject("params");
                if (jSONObjectOptJSONObject != null) {
                    String str = routeId;
                    VideoReporter videoReporter = this;
                    JSONObject jSONObject = jSONObjectDiagnosePoint;
                    try {
                        jSONObjectOptJSONObject.put("net_type", videoNetParams.getNetType());
                        jSONObjectOptJSONObject.put("net_quality", videoNetParams.getNetQuality());
                        jSONObjectOptJSONObject.put("net_speed", videoNetParams.getNetSpeed());
                        VideoComponentExistsChecker.VideoPermData perfData = VideoComponentExistsChecker.INSTANCE.getPerfData(str, videoReporter.getAppContext());
                        jSONObjectOptJSONObject.put("cpu_usage", Float.valueOf(perfData.getCpuUsage()));
                        jSONObjectOptJSONObject.put("mem_app_usage_rate", Float.valueOf(perfData.getMemUsage()));
                        ((PageTimeline) videoReporter.getAppContext().getService(PageTimeline.class)).diagnosePointEvent(str, jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.vi.rep1.VideoReporter$reportVideoStuck$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                        BdpLogger.d(videoReporter.TAG$1, e.getMessage());
                    }
                }
            }
        });
    }

    public final void reportVideoInitialPlayResult(VideoModelWrap videoModelWrap, final VideoReportLogic.EnumSourceType type, final VideoReportLogic.EnumInitialScene initialScene, final VideoReportLogic.EnumStatus status, final long j, final int i, final String errMsg, final String errorType, final String routeId, boolean z, long j2, final long j3, VideoReportLogic.VideoFormat videoFormat) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(initialScene, "initialScene");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(videoFormat, "videoFormat");
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getSource(videoModelWrap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "videoModel.getSource().toString()");
        Event.Builder builder = Event.builder(this.proxy.getEventName("mp_video_initial_play_result"), this.appContext, null, null);
        builder.kv("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        builder.kv("type", type.getStrType());
        builder.kv("initialScene", initialScene);
        builder.kv("status", status.getStrStatus());
        builder.kv("duration", Long.valueOf(j));
        builder.kv("errorCode", Integer.valueOf(i));
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
        builder.kv("errorType", errorType);
        builder.kv("cached", Integer.valueOf(z ? 1 : 0));
        builder.kv("cache_size", Long.valueOf(j2));
        builder.kv("duration_waiting_surface", Long.valueOf(j3));
        builder.kv("video_format", videoFormat.getFormat());
        appendCommonParams(builder);
        appendResourceParams(builder, videoModelWrap);
        print(builder, "reportVideoInitialPlayResult");
        builder.flush();
        if (i != 0) {
            ((PageTimeline) this.appContext.getService(PageTimeline.class)).diagnosePointEvent(routeId, diagnosePoint("mp_video_initial_play_result", new Function1<JSONObject, Unit>() { // from class: com.tt.miniapp.video.report.VideoReporter$reportVideoInitialPlayResult$point$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                    JSONObject params = jSONObject;
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.put("source", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    params.put("type", type.getStrType());
                    params.put("initialScene", initialScene);
                    params.put("status", status.getStrStatus());
                    params.put("duration", j);
                    params.put("errorCode", i);
                    params.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, errMsg);
                    params.put("errorType", errorType);
                    params.put("duration_waiting_surface", j3);
                    VideoComponentExistsChecker.VideoPermData perfData = VideoComponentExistsChecker.INSTANCE.getPerfData(routeId, this.getAppContext());
                    params.put("cpu_usage", Float.valueOf(perfData.getCpuUsage()));
                    params.put("mem_app_usage_rate", Float.valueOf(perfData.getMemUsage()));
                    return Unit.INSTANCE;
                }
            }));
        }
    }
}
