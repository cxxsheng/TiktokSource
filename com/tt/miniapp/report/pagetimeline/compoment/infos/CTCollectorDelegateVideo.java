package com.tt.miniapp.report.pagetimeline.compoment.infos;

import X.C1CCE;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate;
import com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineEvent;
import com.tt.miniapp.report.pagetimeline.compoment.CompTimelineType;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoBase;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCallPlay;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateComponentResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateComponentStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreatePluginSurfaceResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreatePluginSurfaceStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateVideoEngineResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateVideoEngineStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnPosterShow;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnPrepared;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnRenderStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnSurfaceTextured;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnVideoPlay;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoTTAPIInsertVideo;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoUsePreCreatePluginSurface;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class CTCollectorDelegateVideo extends BaseCompTimelineCollectorDelegate {
    public final JSONObject detail;
    public final VideoStats prerenderStats;
    public final VideoStats renderStats;

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public String getEventName() {
        return "na_video_event";
    }

    public String getLogTAG() {
        return "TimelineInfoVideo";
    }

    public static final class VideoStats {
        public int createComponentCount;
        public int createComponentSuccessCount;
        public int createPluginSurfaceCount;
        public int createPluginSurfaceSuccessCount;
        public int createTtVideoEngineCount;
        public int createTtVideoEngineSuccessCount;
        public int insertVideoCount;
        public int onPosterShowCount;
        public int onPreparedCount;
        public int onRenderStartCount;
        public int onSurfaceTexturedCount;
        public int onVideoPlayCount;
        public int usePreCreatePluginSurfaceSuccessCount;
        public int usePreSurfaceCount;
        public int usePrerenderCount;

        public final int getCreateComponentCount() {
            return this.createComponentCount;
        }

        public final int getCreateComponentSuccessCount() {
            return this.createComponentSuccessCount;
        }

        public final int getCreatePluginSurfaceCount() {
            return this.createPluginSurfaceCount;
        }

        public final int getCreatePluginSurfaceSuccessCount() {
            return this.createPluginSurfaceSuccessCount;
        }

        public final int getCreateTtVideoEngineCount() {
            return this.createTtVideoEngineCount;
        }

        public final int getCreateTtVideoEngineSuccessCount() {
            return this.createTtVideoEngineSuccessCount;
        }

        public final int getInsertVideoCount() {
            return this.insertVideoCount;
        }

        public final int getOnPosterShowCount() {
            return this.onPosterShowCount;
        }

        public final int getOnPreparedCount() {
            return this.onPreparedCount;
        }

        public final int getOnRenderStartCount() {
            return this.onRenderStartCount;
        }

        public final int getOnSurfaceTexturedCount() {
            return this.onSurfaceTexturedCount;
        }

        public final int getOnVideoPlayCount() {
            return this.onVideoPlayCount;
        }

        public final int getUsePreCreatePluginSurfaceSuccessCount() {
            return this.usePreCreatePluginSurfaceSuccessCount;
        }

        public final int getUsePreSurfaceCount() {
            return this.usePreSurfaceCount;
        }

        public final int getUsePrerenderCount() {
            return this.usePrerenderCount;
        }

        public final void setCreateComponentCount(int i) {
            this.createComponentCount = i;
        }

        public final void setCreateComponentSuccessCount(int i) {
            this.createComponentSuccessCount = i;
        }

        public final void setCreatePluginSurfaceCount(int i) {
            this.createPluginSurfaceCount = i;
        }

        public final void setCreatePluginSurfaceSuccessCount(int i) {
            this.createPluginSurfaceSuccessCount = i;
        }

        public final void setCreateTtVideoEngineCount(int i) {
            this.createTtVideoEngineCount = i;
        }

        public final void setCreateTtVideoEngineSuccessCount(int i) {
            this.createTtVideoEngineSuccessCount = i;
        }

        public final void setInsertVideoCount(int i) {
            this.insertVideoCount = i;
        }

        public final void setOnPosterShowCount(int i) {
            this.onPosterShowCount = i;
        }

        public final void setOnPreparedCount(int i) {
            this.onPreparedCount = i;
        }

        public final void setOnRenderStartCount(int i) {
            this.onRenderStartCount = i;
        }

        public final void setOnSurfaceTexturedCount(int i) {
            this.onSurfaceTexturedCount = i;
        }

        public final void setOnVideoPlayCount(int i) {
            this.onVideoPlayCount = i;
        }

        public final void setUsePreCreatePluginSurfaceSuccessCount(int i) {
            this.usePreCreatePluginSurfaceSuccessCount = i;
        }

        public final void setUsePreSurfaceCount(int i) {
            this.usePreSurfaceCount = i;
        }

        public final void setUsePrerenderCount(int i) {
            this.usePrerenderCount = i;
        }
    }

    public CTCollectorDelegateVideo() {
        super(CompTimelineType.VIDEO);
        this.prerenderStats = new VideoStats();
        this.renderStats = new VideoStats();
        this.detail = new JSONObject();
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public JSONObject toJson() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("name", getEventName()).put("params", new JSONObject().put("prerender", new JSONObject().put("insert_video_api_count", this.prerenderStats.getInsertVideoCount()).put("create_component_count", this.prerenderStats.getCreateComponentCount()).put("create_component_success_count", this.prerenderStats.getCreateComponentSuccessCount()).put("create_plugin_surface_count", this.prerenderStats.getCreatePluginSurfaceCount()).put("create_plugin_surface_success_count", this.prerenderStats.getCreatePluginSurfaceSuccessCount()).put("create_tt_video_engine_count", this.prerenderStats.getCreateTtVideoEngineCount()).put("create_tt_video_engine_success_count", this.prerenderStats.getCreateTtVideoEngineSuccessCount()).put("use_pre_create_plugin_surface_success_count", this.prerenderStats.getUsePreCreatePluginSurfaceSuccessCount()).put("onSurfaceTextured_count", this.prerenderStats.getOnSurfaceTexturedCount()).put("onPrepared_count", this.prerenderStats.getOnPreparedCount()).put("onRenderStart_count", this.prerenderStats.getOnRenderStartCount()).put("usePrerender_count", this.prerenderStats.getUsePrerenderCount()).put("usePreSurface_count", this.prerenderStats.getUsePreSurfaceCount())).put("render", new JSONObject().put("insert_video_api_count", this.renderStats.getInsertVideoCount()).put("create_component_count", this.renderStats.getCreateComponentCount()).put("create_component_success_count", this.renderStats.getCreateComponentSuccessCount()).put("create_plugin_surface_count", this.renderStats.getCreatePluginSurfaceCount()).put("create_plugin_surface_success_count", this.renderStats.getCreatePluginSurfaceSuccessCount()).put("create_tt_video_engine_count", this.renderStats.getCreateTtVideoEngineCount()).put("create_tt_video_engine_success_count", this.renderStats.getCreateTtVideoEngineSuccessCount()).put("use_pre_create_plugin_surface_success_count", this.renderStats.getUsePreCreatePluginSurfaceSuccessCount()).put("onSurfaceTextured_count", this.renderStats.getOnSurfaceTexturedCount()).put("onPrepared_count", this.renderStats.getOnPreparedCount()).put("onRenderStart_count", this.renderStats.getOnRenderStartCount()).put("usePrerender_count", this.renderStats.getUsePrerenderCount()).put("usePreSurface_count", this.renderStats.getUsePreSurfaceCount()).put("onVideoPlayCount_count", this.renderStats.getOnVideoPlayCount()).put("onPosterShow_count", this.renderStats.getOnPosterShowCount())).put("detail", this.detail));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …   .put(\"params\", params)");
        return jSONObjectPut;
    }

    private final boolean isNeedRealTimeReport(BaseCompTimelineEvent baseCompTimelineEvent) {
        return baseCompTimelineEvent instanceof TEVideoOnVideoPlay;
    }

    @Override // com.tt.miniapp.report.pagetimeline.compoment.BaseCompTimelineCollectorDelegate
    public boolean appendEvent(BaseCompTimelineEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (event.getType() != getType()) {
                String logTAG = getLogTAG();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("appendEvent: type not match event type = ");
                sb.append(event.getType());
                sb.append(" info type = ");
                sb.append(getType());
                BdpLogger.e(logTAG, StringBuilderCache.release(sb));
                return false;
            }
            TEVideoBase tEVideoBase = (TEVideoBase) event;
            if (tEVideoBase.getEntity() == null) {
                String logTAG2 = getLogTAG();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appendEvent: entity is null, type = ");
                sb2.append(event.getType());
                sb2.append(" info type = ");
                sb2.append(getType());
                BdpLogger.e(logTAG2, StringBuilderCache.release(sb2));
                return false;
            }
            String realComponentId = tEVideoBase.getEntity().getRealComponentId();
            String src = tEVideoBase.getEntity().src;
            if (realComponentId != null && realComponentId.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(src, "src");
                if (src.length() != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("component_");
                    sb3.append(realComponentId);
                    String strRelease = StringBuilderCache.release(sb3);
                    String logTAG3 = getLogTAG();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("appendEvent: type = ");
                    sb4.append(event.getType());
                    sb4.append(' ');
                    sb4.append(event);
                    BdpLogger.d(logTAG3, StringBuilderCache.release(sb4));
                    return handlerEvent((TEVideoBase) event, strRelease);
                }
            }
            String logTAG4 = getLogTAG();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("appendEvent: compId or src is null, type = ");
            sb5.append(event.getType());
            sb5.append(" info type = ");
            sb5.append(getType());
            sb5.append(" compId = ");
            sb5.append(realComponentId);
            sb5.append("  src = ");
            sb5.append(src);
            BdpLogger.e(logTAG4, StringBuilderCache.release(sb5));
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.rep1.pag22.compoment.inf129.CTCollectorDelegateVideo", "appendEvent", "java/lang/Exception", ProfileManager.VERSION);
            String logTAG5 = getLogTAG();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("appendEvent: error = ");
            sb6.append(e.getMessage());
            BdpLogger.e(logTAG5, StringBuilderCache.release(sb6));
            return false;
        }
    }

    public boolean handlerEvent(TEVideoBase event, String eventKey) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (event.getEntity() == null) {
            BdpLogger.e(getLogTAG(), "handlerEvent: event entity is null");
            return false;
        }
        VideoStats videoStats = this.renderStats;
        if (event.getEntity().prerender) {
            videoStats = this.prerenderStats;
            str = "prerender";
        } else {
            str = "render";
        }
        processVideoStats(videoStats, event);
        processVideoDetails(event, str, eventKey);
        return isNeedRealTimeReport(event);
    }

    private final void processVideoStats(VideoStats videoStats, TEVideoBase tEVideoBase) {
        if (tEVideoBase instanceof TEVideoTTAPIInsertVideo) {
            videoStats.setInsertVideoCount(videoStats.getInsertVideoCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreateComponentStart) {
            videoStats.setCreateComponentCount(videoStats.getCreateComponentCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreateComponentResult) {
            if (!Intrinsics.areEqual(tEVideoBase.getResultType(), "success")) {
                return;
            }
            videoStats.setCreateComponentSuccessCount(videoStats.getCreateComponentSuccessCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreateVideoEngineStart) {
            videoStats.setCreateTtVideoEngineCount(videoStats.getCreateTtVideoEngineCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreateVideoEngineResult) {
            if (!Intrinsics.areEqual(tEVideoBase.getResultType(), "success")) {
                return;
            }
            videoStats.setCreateTtVideoEngineSuccessCount(videoStats.getCreateTtVideoEngineSuccessCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoUsePreCreatePluginSurface) {
            if (!Intrinsics.areEqual(tEVideoBase.getResultType(), "success")) {
                return;
            }
            videoStats.setUsePreCreatePluginSurfaceSuccessCount(videoStats.getUsePreCreatePluginSurfaceSuccessCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreatePluginSurfaceStart) {
            videoStats.setCreatePluginSurfaceCount(videoStats.getCreatePluginSurfaceCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreatePluginSurfaceResult) {
            if (!Intrinsics.areEqual(tEVideoBase.getResultType(), "success")) {
                return;
            }
            videoStats.setCreatePluginSurfaceSuccessCount(videoStats.getCreatePluginSurfaceSuccessCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoCallPlay) {
            VideoModelWrap entity = tEVideoBase.getEntity();
            if (entity != null && entity.usePrerender) {
                videoStats.setUsePrerenderCount(videoStats.getUsePrerenderCount() + 1);
            }
            if (!((TEVideoCallPlay) tEVideoBase).getUsePreSurface()) {
                return;
            }
            videoStats.setUsePreSurfaceCount(videoStats.getUsePreSurfaceCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoOnSurfaceTextured) {
            videoStats.setOnSurfaceTexturedCount(videoStats.getOnSurfaceTexturedCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoOnPrepared) {
            videoStats.setOnPreparedCount(videoStats.getOnPreparedCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoOnRenderStart) {
            videoStats.setOnRenderStartCount(videoStats.getOnRenderStartCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoOnVideoPlay) {
            videoStats.setOnVideoPlayCount(videoStats.getOnVideoPlayCount() + 1);
            return;
        }
        if (tEVideoBase instanceof TEVideoOnPosterShow) {
            videoStats.setOnPosterShowCount(videoStats.getOnPosterShowCount() + 1);
            return;
        }
        String logTAG = getLogTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processVideoStats: event type not match event type = ");
        sb.append(tEVideoBase.getType());
        BdpLogger.e(logTAG, StringBuilderCache.release(sb));
    }

    private final void processVideoDetails(TEVideoBase tEVideoBase, String str, String str2) throws JSONException {
        Object obj;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        String str3;
        Object obj2;
        boolean z3;
        boolean z4;
        long j4;
        long j5;
        long j6;
        String str4;
        boolean z5 = false;
        if (tEVideoBase.getEntity() == null) {
            BdpLogger.e(getLogTAG(), "processVideoDetails: event entity is null");
            return;
        }
        JSONObject jSONObjectOptJSONObject = this.detail.optJSONObject(str2);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            this.detail.put(str2, jSONObjectOptJSONObject);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
            jSONObjectOptJSONObject.put(str, jSONObjectOptJSONObject2);
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(tEVideoBase.getEventName());
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject3.put("callCounter", jSONObjectOptJSONObject3.optInt("callCounter", 0) + 1);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("timestamp", tEVideoBase.getTimestamp());
        jSONObject.put("componentId", tEVideoBase.getEntity().getRealComponentId());
        jSONObject.put("result", tEVideoBase.getResultType());
        jSONObject.put("callCounter", 1);
        jSONObjectOptJSONObject2.put(tEVideoBase.getEventName(), jSONObject);
        if (tEVideoBase instanceof TEVideoTTAPIInsertVideo) {
            jSONObject.put("prerender", tEVideoBase.getEntity().prerender);
            jSONObject.put("videoId", tEVideoBase.getEntity().videoId);
            jSONObject.put("preRenderMode", tEVideoBase.getEntity().preRenderMode);
            jSONObject.put("src", tEVideoBase.getEntity().src);
            return;
        }
        if (tEVideoBase instanceof TEVideoCreatePluginSurfaceResult) {
            jSONObject.put("requestId", ((TEVideoCreatePluginSurfaceResult) tEVideoBase).getRequestId());
            return;
        }
        if (tEVideoBase instanceof TEVideoCreateVideoEngineResult) {
            jSONObject.put("isPreCreated", ((TEVideoCreateVideoEngineResult) tEVideoBase).isPreCreated());
            return;
        }
        String str5 = "";
        if (tEVideoBase instanceof TEVideoUsePreCreatePluginSurface) {
            TEVideoUsePreCreatePluginSurface tEVideoUsePreCreatePluginSurface = (TEVideoUsePreCreatePluginSurface) tEVideoBase;
            jSONObject.put("embedId", tEVideoUsePreCreatePluginSurface.getEmbedId());
            C1CCE pluginInfo = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo == null || (obj2 = pluginInfo.LJ) == null) {
                obj2 = "";
            }
            jSONObject.put("requestId", obj2);
            C1CCE pluginInfo2 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo2 != null && (str4 = pluginInfo2.LIZ) != null) {
                str5 = str4;
            }
            jSONObject.put("pluginId", str5);
            C1CCE pluginInfo3 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo3 != null) {
                z3 = pluginInfo3.LIZIZ;
            } else {
                z3 = false;
            }
            jSONObject.put("isPreCreated", z3);
            C1CCE pluginInfo4 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo4 != null) {
                z4 = pluginInfo4.LIZJ;
            } else {
                z4 = false;
            }
            jSONObject.put("isUsed", z4);
            C1CCE pluginInfo5 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo5 != null) {
                z5 = pluginInfo5.LIZLLL;
            }
            jSONObject.put("isDestroyed", z5);
            C1CCE pluginInfo6 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo6 != null) {
                j4 = pluginInfo6.LJFF;
            } else {
                j4 = 0;
            }
            jSONObject.put("pluginStartCreateTimestamp", j4);
            C1CCE pluginInfo7 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo7 != null) {
                j5 = pluginInfo7.LJI;
            } else {
                j5 = 0;
            }
            jSONObject.put("pluginCreatedTimestamp", j5);
            C1CCE pluginInfo8 = tEVideoUsePreCreatePluginSurface.getPluginInfo();
            if (pluginInfo8 != null) {
                j6 = pluginInfo8.LJII;
            } else {
                j6 = 0;
            }
            jSONObject.put("surfaceCreatedTimestamp", j6);
            return;
        }
        if (tEVideoBase instanceof TEVideoCallPlay) {
            jSONObject.put("usePrerender", tEVideoBase.getEntity().usePrerender);
            jSONObject.put("src", tEVideoBase.getEntity().src);
            jSONObject.put("usePreSurface", ((TEVideoCallPlay) tEVideoBase).getUsePreSurface());
            return;
        }
        if (tEVideoBase instanceof TEVideoOnSurfaceTextured) {
            TEVideoOnSurfaceTextured tEVideoOnSurfaceTextured = (TEVideoOnSurfaceTextured) tEVideoBase;
            C1CCE pluginInfo9 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo9 == null || (obj = pluginInfo9.LJ) == null) {
                obj = "";
            }
            jSONObject.put("requestId", obj);
            C1CCE pluginInfo10 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo10 != null && (str3 = pluginInfo10.LIZ) != null) {
                str5 = str3;
            }
            jSONObject.put("pluginId", str5);
            C1CCE pluginInfo11 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo11 != null) {
                z = pluginInfo11.LIZIZ;
            } else {
                z = false;
            }
            jSONObject.put("isPreCreated", z);
            C1CCE pluginInfo12 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo12 != null) {
                z2 = pluginInfo12.LIZJ;
            } else {
                z2 = false;
            }
            jSONObject.put("isUsed", z2);
            C1CCE pluginInfo13 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo13 != null) {
                z5 = pluginInfo13.LIZLLL;
            }
            jSONObject.put("isDestroyed", z5);
            C1CCE pluginInfo14 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo14 != null) {
                j = pluginInfo14.LJFF;
            } else {
                j = 0;
            }
            jSONObject.put("pluginStartCreateTimestamp", j);
            C1CCE pluginInfo15 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo15 != null) {
                j2 = pluginInfo15.LJI;
            } else {
                j2 = 0;
            }
            jSONObject.put("pluginCreatedTimestamp", j2);
            C1CCE pluginInfo16 = tEVideoOnSurfaceTextured.getPluginInfo();
            if (pluginInfo16 != null) {
                j3 = pluginInfo16.LJII;
            } else {
                j3 = 0;
            }
            jSONObject.put("surfaceCreatedTimestamp", j3);
            jSONObject.put("interceptResetVideoEngineSurface", tEVideoOnSurfaceTextured.getInterceptResetVideoEngineSurface());
            return;
        }
        if (!(tEVideoBase instanceof TEVideoOnRenderStart)) {
            return;
        }
        jSONObject.put("hasPoster", tEVideoBase.getEntity().hasPoster);
    }
}
