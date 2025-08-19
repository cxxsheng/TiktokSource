package com.tt.miniapp.component.nativeview.video;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.PerfCollector;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS43S1101000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class VideoComponentExistsChecker {
    public static final VideoComponentExistsChecker INSTANCE = new VideoComponentExistsChecker();
    public static final HashMap<Integer, ArrayList<VideoComponent>> videosExistMap = new HashMap<>();
    public static final ConcurrentHashMap<Integer, VideoNetParams> videoNetParamsSetSource = new ConcurrentHashMap<>();

    public interface NetParamReqCallback {
        void onResult(VideoNetParams videoNetParams);
    }

    public static final class VideoFeedBackParams {
        public boolean isAdComponent;
        public VideoNetParams netParams;
        public String playState;
        public int videoHeight;
        public String videoSrc;
        public int videoWidth;

        private Object[] getObjects() {
            return new Object[]{this.playState, this.videoSrc, Integer.valueOf(this.videoWidth), Integer.valueOf(this.videoHeight), this.netParams, Boolean.valueOf(this.isAdComponent)};
        }

        public final VideoFeedBackParams copy(String playState, String videoSrc, int i, int i2, VideoNetParams netParams, boolean z) {
            Intrinsics.checkNotNullParameter(playState, "playState");
            Intrinsics.checkNotNullParameter(videoSrc, "videoSrc");
            Intrinsics.checkNotNullParameter(netParams, "netParams");
            return new VideoFeedBackParams(playState, videoSrc, i, i2, netParams, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoFeedBackParams) {
                return CheckNpe.checkEqual(((VideoFeedBackParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoComponentExistsChecker$VideoFeedBackParams:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final VideoNetParams getNetParams() {
            return this.netParams;
        }

        public final String getPlayState() {
            return this.playState;
        }

        public final int getVideoHeight() {
            return this.videoHeight;
        }

        public final String getVideoSrc() {
            return this.videoSrc;
        }

        public final int getVideoWidth() {
            return this.videoWidth;
        }

        public final boolean isAdComponent() {
            return this.isAdComponent;
        }

        public VideoFeedBackParams() {
            this(VideoPlayState.ERROR.getState(), "", 0, 0, new VideoNetParams("", 0, 0), false);
        }

        public final void setAdComponent(boolean z) {
            this.isAdComponent = z;
        }

        public final void setVideoHeight(int i) {
            this.videoHeight = i;
        }

        public final void setVideoWidth(int i) {
            this.videoWidth = i;
        }

        public final void setNetParams(VideoNetParams videoNetParams) {
            Intrinsics.checkNotNullParameter(videoNetParams, "<set-?>");
            this.netParams = videoNetParams;
        }

        public final void setPlayState(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.playState = str;
        }

        public final void setVideoSrc(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.videoSrc = str;
        }

        public final void reportDiagnosePoint(BdpAppContext bdpAppContext, String routeId, long j) {
            PageTimeline pageTimeline;
            Intrinsics.checkNotNullParameter(routeId, "routeId");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", "na_diagnose_video_info");
                jSONObject.put("timestamp", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject.put("params", jSONObject2);
                jSONObject2.put("playbackState", this.playState);
                jSONObject2.put("width", this.videoWidth);
                jSONObject2.put("height", this.videoHeight);
                jSONObject2.put("url", this.videoSrc);
                if (this.isAdComponent) {
                    jSONObject2.put("is_ad_component", 1);
                }
                jSONObject2.put("net_type_when_set_source", this.netParams.getNetType());
                jSONObject2.put("net_speed_when_set_source", this.netParams.getNetSpeed());
                jSONObject2.put("net_quality_when_set_source", this.netParams.getNetQuality());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.vid144", "rdiapoi1", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.d("VideoComponentExistsChecker", e.getMessage());
            }
            if (bdpAppContext != null && (pageTimeline = (PageTimeline) bdpAppContext.getService(PageTimeline.class)) != null) {
                pageTimeline.diagnosePointEvent(routeId, jSONObject);
            }
        }

        public VideoFeedBackParams(String playState, String videoSrc, int i, int i2, VideoNetParams netParams, boolean z) {
            Intrinsics.checkNotNullParameter(playState, "playState");
            Intrinsics.checkNotNullParameter(videoSrc, "videoSrc");
            Intrinsics.checkNotNullParameter(netParams, "netParams");
            this.playState = playState;
            this.videoSrc = videoSrc;
            this.videoWidth = i;
            this.videoHeight = i2;
            this.netParams = netParams;
            this.isAdComponent = z;
        }
    }

    public static final class VideoNetParams {
        public int netQuality;
        public int netSpeed;
        public String netType;

        private Object[] getObjects() {
            return new Object[]{this.netType, Integer.valueOf(this.netQuality), Integer.valueOf(this.netSpeed)};
        }

        public final VideoNetParams copy(String netType, int i, int i2) {
            Intrinsics.checkNotNullParameter(netType, "netType");
            return new VideoNetParams(netType, i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoNetParams) {
                return CheckNpe.checkEqual(((VideoNetParams) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoComponentExistsChecker$VideoNetParams:%s,%s,%s", getObjects());
        }

        public final int getNetQuality() {
            return this.netQuality;
        }

        public final int getNetSpeed() {
            return this.netSpeed;
        }

        public final String getNetType() {
            return this.netType;
        }

        public VideoNetParams() {
            this("", 0, 0);
        }

        public final void setNetQuality(int i) {
            this.netQuality = i;
        }

        public final void setNetSpeed(int i) {
            this.netSpeed = i;
        }

        public final void setNetType(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.netType = str;
        }

        public final void createVideoNetParams(final NetParamReqCallback callback) {
            boolean z;
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                z = true;
            } else {
                z = false;
            }
            Runnable runnable = new Runnable() { // from class: com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker$VideoNetParams$createVideoNetParams$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoComponentExistsChecker.NetParamReqCallback netParamReqCallback = callback;
                    String netType = ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetType();
                    Intrinsics.checkNotNullExpressionValue(netType, "getInst().getService(Bdp…vice::class.java).netType");
                    netParamReqCallback.onResult(new VideoComponentExistsChecker.VideoNetParams(netType, ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetQuality(), ((BdpNetworkService) BdpManager.getInst().getService(BdpNetworkService.class)).getNetSpeed()));
                }
            };
            if (z) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onCPU();
                builder.nonCancel();
                builder.runnable(runnable);
                builder.start();
                return;
            }
            runnable.run();
        }

        public VideoNetParams(String netType, int i, int i2) {
            Intrinsics.checkNotNullParameter(netType, "netType");
            this.netType = netType;
            this.netQuality = i;
            this.netSpeed = i2;
        }
    }

    public static final class VideoPermData {
        public float cpuUsage;
        public float memUsage;

        private Object[] getObjects() {
            return new Object[]{Float.valueOf(this.cpuUsage), Float.valueOf(this.memUsage)};
        }

        public final VideoPermData copy(float f, float f2) {
            return new VideoPermData(f, f2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VideoPermData) {
                return CheckNpe.checkEqual(((VideoPermData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("VideoComponentExistsChecker$VideoPermData:%s,%s", getObjects());
        }

        public final float getCpuUsage() {
            return this.cpuUsage;
        }

        public final float getMemUsage() {
            return this.memUsage;
        }

        public final void setCpuUsage(float f) {
            this.cpuUsage = f;
        }

        public final void setMemUsage(float f) {
            this.memUsage = f;
        }

        public VideoPermData(float f, float f2) {
            this.cpuUsage = f;
            this.memUsage = f2;
        }
    }

    public enum VideoPlayState {
        STOPPED("Stopped"),
        PLAYING("Playing"),
        PAUSED("Paused"),
        ERROR("Error");

        public final String state;

        public final String getState() {
            return this.state;
        }

        VideoPlayState(String str) {
            this.state = str;
        }
    }

    public final void onVideoSourceSet(final int i) {
        new VideoNetParams("", 0, 0).createVideoNetParams(new NetParamReqCallback() { // from class: com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker.onVideoSourceSet.1
            @Override // com.tt.miniapp.component.nativeview.video.VideoComponentExistsChecker.NetParamReqCallback
            public void onResult(VideoNetParams videoNetParams) {
                Intrinsics.checkNotNullParameter(videoNetParams, "videoNetParams");
                VideoComponentExistsChecker.videoNetParamsSetSource.put(Integer.valueOf(i), videoNetParams);
            }
        });
    }

    public final VideoPlayState formatState(VideoComponent videoComponent) {
        Boolean boolIsPlaying$miniapp_basic_release = videoComponent.isPlaying$miniapp_basic_release();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolIsPlaying$miniapp_basic_release, bool)) {
            return VideoPlayState.PLAYING;
        }
        if (Intrinsics.areEqual(videoComponent.isPause$miniapp_basic_release(), bool)) {
            return VideoPlayState.PAUSED;
        }
        if (Intrinsics.areEqual(videoComponent.isPlayStopped$miniapp_basic_release(), bool)) {
            return VideoPlayState.STOPPED;
        }
        return VideoPlayState.ERROR;
    }

    public final boolean isTopPageHasVideo(BdpAppContext bdpAppContext) {
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        if (bdpAppContext == null || (miniAppViewService = (MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)) == null || (viewWindowRoot = miniAppViewService.getViewWindowRoot()) == null || (topNormalViewWindow = viewWindowRoot.getTopNormalViewWindow()) == null || (currentPage = topNormalViewWindow.getCurrentPage()) == null) {
            return false;
        }
        ArrayList<VideoComponent> arrayList = videosExistMap.get(Integer.valueOf(currentPage.getWebId()));
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return true;
    }

    public final void reportVideoPlayStateBeforeFeedback(BdpAppContext bdpAppContext) {
        MiniAppViewService miniAppViewService;
        AppbrandViewWindowRoot viewWindowRoot;
        AppbrandViewWindowBase topNormalViewWindow;
        AppbrandSinglePage currentPage;
        AppbrandSinglePage currentPage2;
        BaseRenderView renderView;
        String routeId;
        if (bdpAppContext != null && (miniAppViewService = (MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)) != null && (viewWindowRoot = miniAppViewService.getViewWindowRoot()) != null && (topNormalViewWindow = viewWindowRoot.getTopNormalViewWindow()) != null && (currentPage = topNormalViewWindow.getCurrentPage()) != null) {
            int webId = currentPage.getWebId();
            AppbrandViewWindowBase topNormalViewWindow2 = ((MiniAppViewService) bdpAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getTopNormalViewWindow();
            if (topNormalViewWindow2 != null && (currentPage2 = topNormalViewWindow2.getCurrentPage()) != null && (renderView = currentPage2.getRenderView()) != null && (routeId = renderView.getRouteId()) != null) {
                BdpTask.Builder builder = new BdpTask.Builder();
                builder.onCPU();
                builder.nonCancel();
                builder.runnable(new ALambdaS43S1101000_47(bdpAppContext, routeId, webId, 1));
                builder.start();
            }
        }
    }

    public final void onVideoComponentAdded$miniapp_basic_release(int i, VideoComponent videoComponent) {
        ArrayList<VideoComponent> arrayList;
        Intrinsics.checkNotNullParameter(videoComponent, "videoComponent");
        Integer numValueOf = Integer.valueOf(i);
        HashMap<Integer, ArrayList<VideoComponent>> map = videosExistMap;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i), new ArrayList<>());
        }
        ArrayList<VideoComponent> arrayList2 = map.get(Integer.valueOf(i));
        if (arrayList2 != null && !arrayList2.contains(videoComponent) && (arrayList = map.get(Integer.valueOf(i))) != null) {
            arrayList.add(videoComponent);
        }
    }

    public final void onVideoComponentDestoried$miniapp_basic_release(int i, VideoComponent videoComponent) {
        Intrinsics.checkNotNullParameter(videoComponent, "videoComponent");
        HashMap<Integer, ArrayList<VideoComponent>> map = videosExistMap;
        ArrayList<VideoComponent> arrayList = map.get(Integer.valueOf(i));
        if (arrayList != null) {
            if (arrayList.contains(videoComponent)) {
                arrayList.remove(videoComponent);
                videoNetParamsSetSource.remove(Integer.valueOf(videoComponent.getComponentId()));
            }
            if (arrayList.size() == 0) {
                map.remove(Integer.valueOf(i));
            }
        }
    }

    public final VideoPermData getPerfData(String routeId, BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        PerfCollector perfCollector = (PerfCollector) appContext.getService(PerfCollector.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        perfCollector.collectPerfData(routeId, jSONObject, jCurrentTimeMillis, "video_perf");
        return new VideoPermData(new BigDecimal(jSONObject.optDouble("avg_cpu", 0.0d)).setScale(2, RoundingMode.HALF_UP).floatValue(), new BigDecimal(jSONObject.optDouble("avg_mem_rate", 0.0d)).setScale(2, RoundingMode.HALF_UP).floatValue());
    }
}
