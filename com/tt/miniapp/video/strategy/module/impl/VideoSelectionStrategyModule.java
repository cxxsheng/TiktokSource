package com.tt.miniapp.video.strategy.module.impl;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoRef;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.video.feature.FeatureContext;
import com.tt.miniapp.video.feature.VideoFeatureCenter;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.strategy.VideoMainIpcProvider;
import com.tt.miniapp.video.strategy.condition.ConditionConfigGroup;
import com.tt.miniapp.video.strategy.condition.Param;
import com.tt.miniapp.video.strategy.module.IVideoStrategyModule;
import com.tt.miniapp.video.utils.VideoLogger;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class VideoSelectionStrategyModule implements IVideoStrategyModule {
    public static final Companion Companion = new Companion();
    public final Lazy config$delegate = LazyKt__LazyJVMKt.lazy((VideoSelectionStrategyModule$config$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("miniapp_video_play_selection");
        }
    });
    public final Lazy enabled$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 674));
    public final Lazy enableFilter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 673));
    public final Lazy filterConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 439));
    public final Lazy curveConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 438));
    public final Lazy priorityConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 675));

    public static final class Companion {
    }

    public interface VideoSelectionInfoListener {
        public static final Companion Companion = Companion.$$INSTANCE;

        public static final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        }

        void onInfo(int i, String str, Object obj);
    }

    private final ConditionConfigGroup getCurveConfig() {
        return (ConditionConfigGroup) this.curveConfig$delegate.getValue();
    }

    private final boolean getEnableFilter() {
        return ((Boolean) this.enableFilter$delegate.getValue()).booleanValue();
    }

    private final ConditionConfigGroup getFilterConfig() {
        return (ConditionConfigGroup) this.filterConfig$delegate.getValue();
    }

    private final List<String> getPriorityConfig() {
        return (List) this.priorityConfig$delegate.getValue();
    }

    public final JSONObject getConfig() {
        return (JSONObject) this.config$delegate.getValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) this.enabled$delegate.getValue()).booleanValue();
    }

    public final boolean isSupported(DefinitionEntity definitionEntity) {
        JSONArray jSONArray;
        if (getEnabled() && definitionEntity != null && definitionEntity.adaptiveBitrate && (jSONArray = definitionEntity.list) != null && jSONArray.length() > 0) {
            return true;
        }
        return false;
    }

    private final String dumpDefinition(List<? extends VideoResolutionHelper.ResolutionInfo> list) {
        if (list != null && !list.isEmpty()) {
            return CollectionsKt___CollectionsKt.joinToString$default(list, ", ", "[", "]", 0, null, AFLambdaS393S0000000_35.get$arr$(80), 24, null);
        }
        return "[]";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [T, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.util.ArrayList] */
    private final List<VideoResolutionHelper.ResolutionInfo> filter(List<? extends VideoResolutionHelper.ResolutionInfo> list, Param param, VideoSelectionInfoListener videoSelectionInfoListener) {
        List<JSONObject> listPickAll;
        JSONArray jSONArrayOptJSONArray;
        ArrayList<String> arrayListJsonArray2List;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply filter strategy, enabled: ");
        sb.append(getEnableFilter());
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb));
        if (!getEnableFilter()) {
            return list;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? arrayList = new ArrayList();
        for (Object obj : list) {
            if (((VideoResolutionHelper.ResolutionInfo) obj).bitrate > 0) {
                arrayList.add(obj);
            }
        }
        objectRef.element = arrayList;
        Collection collection = null;
        if (arrayList.isEmpty()) {
            VideoLogger.i("VideoSelectionStrategyModule", "definition list lacks bitrate");
            return null;
        }
        ConditionConfigGroup filterConfig = getFilterConfig();
        if (filterConfig != null) {
            listPickAll = filterConfig.pickAll(param);
        } else {
            listPickAll = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("final filter config list: ");
        sb2.append(listPickAll);
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb2));
        if (listPickAll != null) {
            Iterator<T> it = listPickAll.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = ((JSONObject) it.next()).optJSONObject("forbidden_group");
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("definition_list")) != null && (arrayListJsonArray2List = JsonUtils.Companion.jsonArray2List(jSONArrayOptJSONArray, true)) != null && !arrayListJsonArray2List.isEmpty()) {
                    Iterable iterable = (Iterable) objectRef.element;
                    ?? arrayList2 = new ArrayList();
                    for (Object obj2 : iterable) {
                        String string = ((VideoResolutionHelper.ResolutionInfo) obj2).resolution.toString(VideoRef.TYPE_VIDEO);
                        Intrinsics.checkNotNullExpressionValue(string, "it.resolution.toString(VideoRef.TYPE_VIDEO)");
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                        Intrinsics.checkNotNullExpressionValue(string.toUpperCase(locale), "toUpperCase(...)");
                        if (!arrayListJsonArray2List.contains(r1)) {
                            arrayList2.add(obj2);
                        }
                    }
                    objectRef.element = arrayList2;
                }
            }
            if (!listPickAll.isEmpty() && videoSelectionInfoListener != null) {
                videoSelectionInfoListener.onInfo(2, "filter_strategy", CollectionsKt___CollectionsKt.joinToString$default(listPickAll, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (C2437692) new Function1<JSONObject, CharSequence>() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule.filter.2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ CharSequence invoke(JSONObject jSONObject) {
                        JSONObject it2 = jSONObject;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        String strOptString = it2.optString("name");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"name\")");
                        return strOptString;
                    }
                }, 30, null));
            }
        }
        Collection collection2 = (Collection) objectRef.element;
        if (!collection2.isEmpty()) {
            collection = collection2;
        }
        return (List) collection;
    }

    private final void reportVideoSpeedPredictMonitor(BdpAppContext bdpAppContext, boolean z, long j, String str) {
        int i = !ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext()) ? 1 : 0;
        Event.Builder builder = Event.builder("mp_video_definition_select_speed_predict", bdpAppContext, null, null);
        builder.kv("from", str);
        builder.kv("status", Integer.valueOf(z ? 1 : 0));
        builder.kv("process_mode", Integer.valueOf(i));
        builder.kv("duration", Long.valueOf(SystemClock.uptimeMillis() - j));
        builder.flush();
    }

    public final VideoResolutionHelper.ResolutionInfo findBestDefinition(BdpAppContext appContext, String str, DefinitionEntity entity, List<? extends IFeatureSupplier<?>> list, VideoSelectionInfoListener videoSelectionInfoListener) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findBestDefinition, enabled: ");
        sb.append(getEnabled());
        sb.append(", ");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("open adaptive bitrate: ");
        sb2.append(entity.adaptiveBitrate);
        sb2.append(", ");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("definition size: ");
        sb3.append(entity.list.length());
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb), StringBuilderCache.release(sb2), StringBuilderCache.release(sb3));
        if (!isSupported(entity)) {
            return null;
        }
        VideoResolutionHelper.ResolutionInfo[] resolutionInfoArrEntityArray2ResolutionInfoArray = VideoResolutionHelper.entityArray2ResolutionInfoArray(entity.list);
        Intrinsics.checkNotNullExpressionValue(resolutionInfoArrEntityArray2ResolutionInfoArray, "entityArray2ResolutionInfoArray(entity.list)");
        return doFind(appContext, str, resolutionInfoArrEntityArray2ResolutionInfoArray, list, videoSelectionInfoListener);
    }

    private final VideoResolutionHelper.ResolutionInfo doFind(BdpAppContext bdpAppContext, String str, VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr, List<? extends IFeatureSupplier<?>> list, final VideoSelectionInfoListener videoSelectionInfoListener) {
        boolean z;
        if (resolutionInfoArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        Param param = new Param(((VideoFeatureCenter) bdpAppContext.getService(VideoFeatureCenter.class)).getFeatureMap(), list, new FeatureContext(str), getPriorityConfig());
        param.setFeatureCollector(new Param.FeatureCollector() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule.doFind.1
            @Override // com.tt.miniapp.video.strategy.condition.Param.FeatureCollector
            public void collect(String key, List<String> value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                VideoSelectionInfoListener videoSelectionInfoListener2 = videoSelectionInfoListener;
                if (videoSelectionInfoListener2 != null) {
                    videoSelectionInfoListener2.onInfo(1, key, value);
                }
            }
        });
        param.setLogger(new Param.Logger() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule.doFind.2
            @Override // com.tt.miniapp.video.strategy.condition.Param.Logger
            public void log(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                VideoLogger.i("VideoSelectionStrategyModule", message);
            }
        });
        List<? extends VideoResolutionHelper.ResolutionInfo> list2 = ArraysKt___ArraysKt.toList(resolutionInfoArr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do find, definitions: ");
        sb.append(dumpDefinition(list2));
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb));
        List<VideoResolutionHelper.ResolutionInfo> listFilter = filter(list2, param, videoSelectionInfoListener);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("filtered definitions: ");
        sb2.append(dumpDefinition(listFilter));
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb2));
        if (listFilter == null || listFilter.isEmpty()) {
            return null;
        }
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(-1, "filter_result", CollectionsKt___CollectionsKt.joinToString$default(listFilter, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS393S0000000_35.get$arr$(79), 30, null));
        }
        return curveSelect(bdpAppContext, jUptimeMillis, listFilter, param, videoSelectionInfoListener);
    }

    private final VideoResolutionHelper.ResolutionInfo curveSelect(BdpAppContext bdpAppContext, long j, List<? extends VideoResolutionHelper.ResolutionInfo> list, Param param, VideoSelectionInfoListener videoSelectionInfoListener) {
        JSONObject jSONObjectPick;
        boolean z;
        Object objPrevious;
        Object next;
        Object objCreateFailure;
        String str = ProfileManager.VERSION;
        VideoLogger.i("VideoSelectionStrategyModule", "apply curve strategy");
        ConditionConfigGroup curveConfig = getCurveConfig();
        if (curveConfig == null || (jSONObjectPick = curveConfig.pick(param)) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("final curve config: ");
        sb.append(jSONObjectPick);
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb));
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(3, "curve_strategy", jSONObjectPick.optString("name"));
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        float networkSpeedFromPredictor = TTVideoEngine.getNetworkSpeedFromPredictor();
        if (networkSpeedFromPredictor == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            str = "0";
        } else {
            if (ProcessUtil.isMainProcess(bdpAppContext.getApplicationContext())) {
                str = "0";
            } else {
                try {
                    objCreateFailure = Float.valueOf(((VideoMainIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(VideoMainIpcProvider.class)).getNetworkSpeed());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.vi.str.mod.im.VideoSelectionStrategyModule", "curveSelect", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Float fValueOf = Float.valueOf(0.0f);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = fValueOf;
                }
                networkSpeedFromPredictor = ((Number) objCreateFailure).floatValue();
            }
            if (networkSpeedFromPredictor == 0.0f) {
                reportVideoSpeedPredictMonitor(bdpAppContext, false, jUptimeMillis, str);
                return null;
            }
        }
        reportVideoSpeedPredictMonitor(bdpAppContext, true, jUptimeMillis, str);
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(-1, "calculate_speed_duration", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
        }
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(-1, "speed", Integer.valueOf((int) (networkSpeedFromPredictor / 1024)));
        }
        double dOptDouble = (jSONObjectPick.optDouble("param_a", 0.0d) * ((float) Math.pow(r2, 3))) + (jSONObjectPick.optDouble("param_b", 0.0d) * ((float) Math.pow(r2, 2))) + (jSONObjectPick.optDouble("param_c", 0.0d) * networkSpeedFromPredictor) + jSONObjectPick.optDouble("param_d", 0.0d);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("speed: ");
        sb2.append(networkSpeedFromPredictor);
        sb2.append(", recommend bitrate: ");
        sb2.append(dOptDouble);
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb2));
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(-1, "recommend_bitrate", Integer.valueOf((int) (dOptDouble / 1024)));
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule$curveSelect$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((VideoResolutionHelper.ResolutionInfo) t2).bitrate), Long.valueOf(((VideoResolutionHelper.ResolutionInfo) t3).bitrate));
            }
        });
        ListIterator listIterator = listSortedWith.listIterator(listSortedWith.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((VideoResolutionHelper.ResolutionInfo) objPrevious).bitrate < dOptDouble) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        VideoResolutionHelper.ResolutionInfo resolutionInfo = (VideoResolutionHelper.ResolutionInfo) objPrevious;
        if (resolutionInfo == null) {
            Iterator it = listSortedWith.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((VideoResolutionHelper.ResolutionInfo) next).bitrate >= dOptDouble) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            resolutionInfo = (VideoResolutionHelper.ResolutionInfo) next;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("final definition: ");
        sb3.append(resolutionInfo);
        VideoLogger.i("VideoSelectionStrategyModule", StringBuilderCache.release(sb3));
        if (videoSelectionInfoListener != null) {
            videoSelectionInfoListener.onInfo(-1, "selection_duration", Long.valueOf(SystemClock.uptimeMillis() - j));
        }
        return resolutionInfo;
    }
}
