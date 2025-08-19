package com.tt.miniapp.video.preload;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidItemListener;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.DefinitionEntityBuilder;
import com.tt.miniapp.manager.basebundle.prettrequest.PreTTRequestManager;
import com.tt.miniapp.video.common.VideoUrlDepend;
import com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.strategy.VideoStrategyCenter;
import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import com.tt.miniapp.video.utils.VideoLogger;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class PreloadVideoTask {
    public static final Companion Companion = new Companion();
    public final String apiVersion;
    public final String authToken;
    public final JSONObject definition;
    public volatile int from;
    public volatile String key;
    public final String keyPrefix;
    public final String resolution;
    public volatile boolean reuseSelectionResult;
    public volatile VideoResolutionHelper.ResolutionInfo selectedResolution;
    public volatile VideoSelectionInfoCollector selectionInfoCollector;
    public final long size;
    public final String src;
    public volatile long startTimestamp;
    public final AtomicReference<State> state;
    public volatile Function2<? super State, ? super Exception, Unit> stateListener;
    public final int taskId;
    public final Lazy timeoutDuration$delegate;
    public final String vid;
    public final String vidDataSourceUrl;
    public final String videoModel;
    public final WeakReference<BdpAppContext> weakAppContext;

    public static final class Companion {
    }

    public enum State {
        SUCCEED,
        ERROR
    }

    public final void markHasReusedSelectionResult() {
        this.reuseSelectionResult = true;
    }

    public final JSONObject getDefinition() {
        return this.definition;
    }

    public final int getFrom() {
        return this.from;
    }

    public final String getKeyPrefix() {
        return this.keyPrefix;
    }

    public final VideoResolutionHelper.ResolutionInfo getSelectedResolution() {
        return this.selectedResolution;
    }

    public final VideoSelectionInfoCollector getSelectionInfoCollector() {
        return this.selectionInfoCollector;
    }

    public final long getSize() {
        return this.size;
    }

    public final Function2<State, Exception, Unit> getStateListener() {
        return this.stateListener;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final boolean hasReusedSelectionResult() {
        return this.reuseSelectionResult;
    }

    public final void cancel() {
        TTVideoEngine.cancelPreloadTask(this.key);
    }

    private final long getTimeoutDuration() {
        return ((Number) this.timeoutDuration$delegate.getValue()).longValue();
    }

    public final State getState() {
        return this.state.get();
    }

    public final boolean isInvalid() {
        if (this.state.get() != State.ERROR && !timeout()) {
            return false;
        }
        return true;
    }

    public final void notifyPreloadSucceed() {
        AtomicReference<State> atomicReference = this.state;
        State state = State.SUCCEED;
        while (!atomicReference.compareAndSet(null, state) && atomicReference.get() == null) {
        }
        Function2<? super State, ? super Exception, Unit> function2 = this.stateListener;
        if (function2 != null) {
            function2.invoke(State.SUCCEED, null);
        }
    }

    public final boolean timeout() {
        if (System.currentTimeMillis() - this.startTimestamp >= getTimeoutDuration()) {
            return true;
        }
        return false;
    }

    private final void notifyIllegalArguments() {
        AtomicReference<State> atomicReference = this.state;
        State state = State.ERROR;
        while (!atomicReference.compareAndSet(null, state) && atomicReference.get() == null) {
        }
        Function2<? super State, ? super Exception, Unit> function2 = this.stateListener;
        if (function2 != null) {
            function2.invoke(State.ERROR, new IllegalArgumentException("failed to parse resource params."));
        }
    }

    public final void notifyPreloadFailed() {
        AtomicReference<State> atomicReference = this.state;
        State state = State.ERROR;
        while (!atomicReference.compareAndSet(null, state) && atomicReference.get() == null) {
        }
        Function2<? super State, ? super Exception, Unit> function2 = this.stateListener;
        if (function2 != null) {
            function2.invoke(State.ERROR, new RuntimeException("preload failed or canceled."));
        }
    }

    public final void start() {
        this.startTimestamp = System.currentTimeMillis();
        Resolution resolution = parseResolution(this.resolution);
        String str = this.videoModel;
        if (str != null && str.length() != 0) {
            this.from = 1;
            startFromVideoModel(this.videoModel, resolution);
            return;
        }
        String str2 = this.vid;
        if (str2 != null && str2.length() != 0) {
            this.from = 2;
            startFromVid(this.vid, this.apiVersion, this.authToken, this.vidDataSourceUrl, resolution);
            return;
        }
        if (!PreTTRequestManager.INSTANCE.isNullOrEmpty$miniapp_basic_release(this.definition)) {
            this.from = 3;
            JSONObject jSONObject = this.definition;
            Intrinsics.checkNotNull(jSONObject);
            startFromDefinition(jSONObject);
            return;
        }
        String str3 = this.src;
        if (str3 != null && str3.length() != 0) {
            this.from = 4;
            startFromSrc(this.src);
        } else {
            notifyIllegalArguments();
        }
    }

    public final void setStateListener(Function2<? super State, ? super Exception, Unit> function2) {
        this.stateListener = function2;
    }

    private final Resolution parseResolution(String str) {
        Resolution resolution = Resolution.SuperHigh;
        if (str != null && str.length() != 0) {
            Resolution[] allResolutions = Resolution.getAllResolutions();
            Intrinsics.checkNotNullExpressionValue(allResolutions, "getAllResolutions()");
            for (Resolution resolution2 : allResolutions) {
                if (StringsKt__StringsJVMKt.equals(resolution2.toString(VideoRef.TYPE_VIDEO), str, true)) {
                    return resolution2;
                }
            }
        }
        return resolution;
    }

    private final void startFromSrc(final String str) {
        BdpAppContext bdpAppContext;
        this.key = TTVideoEngine.computeMD5(str);
        PreloaderURLItem preloaderURLItem = new PreloaderURLItem(this.key, (String) null, this.size, new String[]{str});
        preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: com.tt.miniapp.video.preload.PreloadVideoTask.startFromSrc.1
            @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
            public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                if (preLoaderItemCallBackInfo != null) {
                    int key = preLoaderItemCallBackInfo.getKey();
                    if (key != 2) {
                        if (key != 3 && key != 5) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[Preload] preload error, src: ");
                        sb.append(str);
                        VideoLogger.i("PreloadVideoTask", StringBuilderCache.release(sb));
                        this.notifyPreloadFailed();
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[Preload] preload success, src: ");
                    sb2.append(str);
                    VideoLogger.i("PreloadVideoTask", StringBuilderCache.release(sb2));
                    this.notifyPreloadSucceed();
                }
            }
        });
        PreloadVideoReferer preloadVideoReferer = PreloadVideoReferer.INSTANCE;
        WeakReference<BdpAppContext> weakReference = this.weakAppContext;
        if (weakReference != null) {
            bdpAppContext = weakReference.get();
        } else {
            bdpAppContext = null;
        }
        preloadVideoReferer.appendReferer(bdpAppContext, preloaderURLItem, str);
        TTVideoEngine.addTask(preloaderURLItem);
    }

    private final void startFromDefinition(JSONObject jSONObject) {
        BdpAppContext bdpAppContext;
        VideoResolutionHelper.ResolutionInfo resolutionInfo;
        String str;
        WeakReference<BdpAppContext> weakReference = this.weakAppContext;
        if (weakReference != null && (bdpAppContext = weakReference.get()) != null) {
            DefinitionEntity definitionEntityData = new DefinitionEntityBuilder(jSONObject).data();
            JSONArray jSONArray = definitionEntityData.list;
            if (jSONArray != null && jSONArray.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Preload][Definition] start preload from definition: ");
                sb.append(definitionEntityData);
                VideoLogger.i("PreloadVideoTask", StringBuilderCache.release(sb));
                VideoSelectionInfoCollector videoSelectionInfoCollector = new VideoSelectionInfoCollector();
                VideoResolutionHelper.ResolutionInfo resolutionInfoFindBestDefinition = ((VideoSelectionStrategyModule) VideoStrategyCenter.INSTANCE.getModule(VideoSelectionStrategyModule.class)).findBestDefinition(bdpAppContext, null, definitionEntityData, null, videoSelectionInfoCollector);
                if (resolutionInfoFindBestDefinition != null) {
                    this.selectedResolution = resolutionInfoFindBestDefinition;
                    this.selectionInfoCollector = videoSelectionInfoCollector;
                    String str2 = resolutionInfoFindBestDefinition.url;
                    Intrinsics.checkNotNullExpressionValue(str2, "result.url");
                    startFromSrc(str2);
                    return;
                }
                Resolution resolutionString2Resolution = VideoResolutionHelper.string2Resolution(definitionEntityData.defaultDefinition);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Preload][Definition] default resolution: ");
                sb2.append(resolutionString2Resolution);
                VideoLogger.i("PreloadVideoTask", StringBuilderCache.release(sb2));
                VideoResolutionHelper.ResolutionInfo[] supportResolutions = VideoResolutionHelper.entityArray2ResolutionInfoArray(definitionEntityData.list);
                if (resolutionString2Resolution != null) {
                    Intrinsics.checkNotNullExpressionValue(supportResolutions, "supportResolutions");
                    int length = supportResolutions.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            resolutionInfo = supportResolutions[i];
                            if (resolutionInfo.resolution == resolutionString2Resolution) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            resolutionInfo = (VideoResolutionHelper.ResolutionInfo) ArraysKt___ArraysKt.firstOrNull(supportResolutions);
                            break;
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[Preload][Definition] final resolution: ");
                    sb3.append(resolutionInfo);
                    VideoLogger.i("PreloadVideoTask", StringBuilderCache.release(sb3));
                    if (resolutionInfo != null && (str = resolutionInfo.url) != null && str.length() != 0) {
                        this.selectedResolution = resolutionInfo;
                        VideoSelectionInfoCollector videoSelectionInfoCollector2 = new VideoSelectionInfoCollector();
                        videoSelectionInfoCollector2.onInfo(-1, "curve_strategy", "default");
                        this.selectionInfoCollector = videoSelectionInfoCollector2;
                        startFromSrc(str);
                        return;
                    }
                    notifyIllegalArguments();
                    return;
                }
                notifyIllegalArguments();
                return;
            }
            notifyIllegalArguments();
            return;
        }
        notifyIllegalArguments();
    }

    private final void startFromVideoModel(String str, Resolution resolution) {
        VideoRef videoRef = new VideoRef();
        try {
            videoRef.extractFields(new JSONObject(str));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre1.pre65", "stfvimod", "org/json/JSONException", ProfileManager.VERSION);
        }
        VideoModel videoModel = new VideoModel();
        videoModel.setVideoRef(videoRef);
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, this.size, false);
        preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: com.tt.miniapp.video.preload.PreloadVideoTask.startFromVideoModel.1
            @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
            public void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                if (preLoaderItemCallBackInfo == null) {
                    return;
                }
                int key = preLoaderItemCallBackInfo.getKey();
                if (key != 1) {
                    if (key != 2) {
                        if (key != 3 && key != 5) {
                            return;
                        }
                        PreloadVideoTask.this.notifyPreloadFailed();
                        return;
                    }
                    PreloadVideoTask.this.notifyPreloadSucceed();
                    return;
                }
                List<VideoInfo> list = preLoaderItemCallBackInfo.usingUrlInfos;
                if (list == null || list.size() <= 0) {
                    return;
                }
                VideoInfo videoInfo = list.get(0);
                PreloadVideoTask.this.key = videoInfo.getValueStr(15);
            }
        });
        TTVideoEngine.addTask(preloaderVideoModelItem);
    }

    private final void startFromVid(String str, String str2, final String str3, final String str4, Resolution resolution) {
        int i;
        PreloaderVidItem preloaderVidItem = new PreloaderVidItem(str, resolution, this.size, false);
        if (str2 != null && str2.length() != 0 && str4 != null && str4.length() != 0) {
            try {
                i = Integer.parseInt(str2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.vi.pre1.pre65", "stfvid2", "java/lang/Throwable", ProfileManager.VERSION);
                i = 2;
            }
            preloaderVidItem.mApiVersion = i;
            preloaderVidItem.mListener = new PreloaderVidItemListener() { // from class: com.tt.miniapp.video.preload.PreloadVideoTask.startFromVid.1
                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public void onUsingUrlInfos(List<VideoInfo> list) {
                    if (list != null && list.size() != 0) {
                        VideoInfo videoInfo = list.get(0);
                        this.key = videoInfo.getValueStr(15);
                    }
                }

                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public String authString(String str5, int i2) {
                    String str6 = str3;
                    if (str6 == null) {
                        return "";
                    }
                    return str6;
                }

                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public String apiString(Map<String, String> map, String str5, int i2) {
                    String strUrlWithVideoId = VideoUrlDepend.urlWithVideoId(str4, map);
                    Intrinsics.checkNotNullExpressionValue(strUrlWithVideoId, "urlWithVideoId(vidDataSourceUrl, param)");
                    return strUrlWithVideoId;
                }
            };
            preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: com.tt.miniapp.video.preload.PreloadVideoTask.startFromVid.2
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    if (preLoaderItemCallBackInfo != null) {
                        int key = preLoaderItemCallBackInfo.getKey();
                        if (key != 2) {
                            if (key != 3 && key != 5) {
                                return;
                            }
                            PreloadVideoTask.this.notifyPreloadFailed();
                            return;
                        }
                        PreloadVideoTask.this.notifyPreloadSucceed();
                    }
                }
            });
            TTVideoEngine.addTask(preloaderVidItem);
            return;
        }
        notifyIllegalArguments();
    }

    public PreloadVideoTask(String keyPrefix, int i, long j, String str, JSONObject jSONObject, String str2, String str3, String str4, String str5, String str6, String str7, WeakReference<BdpAppContext> weakReference) {
        Intrinsics.checkNotNullParameter(keyPrefix, "keyPrefix");
        this.keyPrefix = keyPrefix;
        this.taskId = i;
        this.size = j;
        this.src = str;
        this.definition = jSONObject;
        this.vid = str2;
        this.apiVersion = str3;
        this.authToken = str4;
        this.vidDataSourceUrl = str5;
        this.videoModel = str6;
        this.resolution = str7;
        this.weakAppContext = weakReference;
        this.state = new AtomicReference<>(null);
        this.timeoutDuration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(630));
    }
}
