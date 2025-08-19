package com.tt.miniapp.report.preload;

import X.C0IX9;
import android.app.Application;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.event.PreloadTimelineService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.he.jsbinding.JsEngine;
import com.tt.miniapp.util.ProcessUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreloadTimelineImpl implements PreloadTimelineService {
    public static final Companion Companion = new Companion();
    public static Integer mLastReportTaskId;
    public static final ConcurrentHashMap<String, Long> mPreloadIdTsMap;
    public static final BdpTask mTaskBuilder;
    public static JSONArray mUsedPoints;
    public static AtomicInteger preloadCount;
    public static AtomicBoolean sdkInitHasReport;
    public final Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    public final Lazy ipcProvider$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(132));

    /* loaded from: classes35.dex */
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getMLastReportTaskId$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMPreloadIdTsMap$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMTaskBuilder$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMUsedPoints$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getPreloadCount$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getSdkInitHasReport$annotations() {
        }
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public Pair<Integer, Boolean> getSampleRateInfo() {
        return PreloadTimelineProviderImpl.Companion.getSampleRateInfo();
    }

    private final PreloadTimelineProvider getIpcProvider() {
        Object value = this.ipcProvider$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-ipcProvider>(...)");
        return (PreloadTimelineProvider) value;
    }

    public final void flushUsedRecord() {
        Integer num = mLastReportTaskId;
        if (num != null) {
            BdpPool.cancelTask(num.intValue());
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.delayedMillis(2000L);
        builderNewBuilder.runnable(AFLambdaS345S0000000_47.get$arr$(131));
        mLastReportTaskId = Integer.valueOf(builderNewBuilder.start());
    }

    static {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(BdpTask.Companion.produceGroup(1));
        builder.nonCancel();
        builder.priority(BdpTask.Priority.V_LOW);
        builder.runnable(AFLambdaS345S0000000_47.get$arr$(130));
        mTaskBuilder = builder.build();
        mUsedPoints = new JSONArray();
        sdkInitHasReport = new AtomicBoolean(false);
        preloadCount = new AtomicInteger(0);
        mPreloadIdTsMap = new ConcurrentHashMap<>();
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public boolean checkCollectMemCpuEnable(PreloadEntryType entryType) {
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        return PreloadTimelineProviderImpl.Companion.checkCollectMemCpuEnable(entryType);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void adDependInitStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.adDependInitStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void adDependInitSuc(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.adDependInitSuc(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void asyncSdkInitStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.asyncSdkInitStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void asyncSdkInitSuc(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.asyncSdkInitSuc(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void cloudInitStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.cloudInitStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void cloudInitSuc(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.cloudInitSuc(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void jscCreatedStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.jscCreatedStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void lynxEnvInitStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.lynxEnvInitStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void lynxEnvInitSuc(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.lynxEnvInitSuc(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void workerCreatedStart(String preloadId) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.workerCreatedStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void sdkInitStart(String preloadId) {
        Map<String, Long> mapEmptyMap;
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            mapEmptyMap = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        if (!ProcessUtils.isMainProcess()) {
            HashMap map = new HashMap();
            map.putAll(mapEmptyMap);
            map.put("process_startup_count", Long.valueOf(PreloadTimelineProviderImpl.Companion.getChildProcessCount()));
            info = map;
        } else {
            info = mapEmptyMap;
        }
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.sdkInitStart(jCurrentTimeMillis, preloadId, processType, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void pitayaReady(String preloadId, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().pitayaReady(System.currentTimeMillis(), preloadId, z);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void preloadClassSuc(String preloadId, long j) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        ipcProvider.preloadClassSuc(jCurrentTimeMillis, preloadId, j, processType);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void webCreatedStart(String preloadId, boolean z) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.webCreatedStart(jCurrentTimeMillis, preloadId, processType, info, z);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void jscUsed(String preloadId, String routeId) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String curSimpleProcessIdentify = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#jscUsed ");
        sb.append(curSimpleProcessIdentify);
        sb.append(" preloadId:");
        sb.append(preloadId);
        sb.append(" routeId:");
        sb.append(routeId);
        BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_id", routeId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res_jsc_create_");
        sb2.append(curSimpleProcessIdentify);
        sb2.append("_suc");
        putUsedRecord(jCurrentTimeMillis, StringBuilderCache.release(sb2), preloadId, null, jSONObject);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void sdkInitUsed(String preloadId, String routeId) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (preloadId.length() == 0 || !sdkInitHasReport.compareAndSet(false, true)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String curSimpleProcessIdentify = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sdkInitUsed ");
        sb.append(curSimpleProcessIdentify);
        sb.append(" preloadId:");
        sb.append(preloadId);
        sb.append(" routeId:");
        sb.append(routeId);
        BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_id", routeId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res_sdk_init_");
        sb2.append(curSimpleProcessIdentify);
        sb2.append("_suc");
        putUsedRecord(jCurrentTimeMillis, StringBuilderCache.release(sb2), preloadId, null, jSONObject);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void videoEngineCreatedSuc(String preloadId, long j) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_video_engine_create_");
        sb.append(processType);
        sb.append("_suc");
        String strRelease = StringBuilderCache.release(sb);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(preloadId);
        sb2.append('_');
        sb2.append(strRelease);
        concurrentHashMap.put(StringBuilderCache.release(sb2), lValueOf);
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        ipcProvider.videoEngineCreatedSuc(jCurrentTimeMillis, preloadId, j, processType);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void webUsed(String preloadId, String routeId) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String curSimpleProcessIdentify = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#webUsed ");
        sb.append(curSimpleProcessIdentify);
        sb.append(" preloadId:");
        sb.append(preloadId);
        sb.append(" routeId:");
        sb.append(routeId);
        BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_id", routeId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res_web_create_");
        sb2.append(curSimpleProcessIdentify);
        sb2.append("_suc");
        putUsedRecord(jCurrentTimeMillis, StringBuilderCache.release(sb2), preloadId, null, jSONObject);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void workerUsed(String preloadId, String routeId) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String curSimpleProcessIdentify = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#workerUsed ");
        sb.append(curSimpleProcessIdentify);
        sb.append(" preloadId:");
        sb.append(preloadId);
        sb.append(" routeId:");
        sb.append(routeId);
        BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_id", routeId);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("res_worker_create_");
        sb2.append(curSimpleProcessIdentify);
        sb2.append("_suc");
        putUsedRecord(jCurrentTimeMillis, StringBuilderCache.release(sb2), preloadId, null, jSONObject);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void ctrScore(String preloadId, double d, double d2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().ctrScore(System.currentTimeMillis(), preloadId, d, d2);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void delayFinish(String preloadId, long j, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().delayFinish(preloadId, j, z);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void preloadModeConfig(String preloadId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().preloadModeConfig(System.currentTimeMillis(), preloadId, z, z2);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void preloadPluginReady(String preloadId, long j, String pluginName) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().preloadPluginReady(System.currentTimeMillis(), preloadId, j, pluginName);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void pkgDownloadFailed(String preloadId, String type, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().pkgDownloadFailed(System.currentTimeMillis(), preloadId, type, msg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void preloadFinish(String preloadId, PreloadFinishType finishType, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().preloadFinish(System.currentTimeMillis(), preloadId, finishType.name, msg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void viewCreatedSuc(String preloadId, long j, long j2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        ipcProvider.viewCreatedSuc(jCurrentTimeMillis, preloadId, j, j2, processType);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void pkgUsed(String preloadId, long j, String routeId) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#pkgUsed preloadId:");
        sb.append(preloadId);
        sb.append(" routeId:");
        sb.append(routeId);
        BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("route_id", routeId);
        putUsedRecord(jCurrentTimeMillis, "res_pkg_download", preloadId, Long.valueOf(j), jSONObject);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void sdkInitSuc(String preloadId, long j, String cpuMemoryLevel) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(cpuMemoryLevel, "cpuMemoryLevel");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_sdk_init_");
        sb.append(processType);
        sb.append("_suc");
        String strRelease = StringBuilderCache.release(sb);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(preloadId);
        sb2.append('_');
        sb2.append(strRelease);
        concurrentHashMap.put(StringBuilderCache.release(sb2), lValueOf);
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.sdkInitSuc(jCurrentTimeMillis, preloadId, processType, j, info, cpuMemoryLevel);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void xPluginPkgUsed(String preloadId, String routeId, List<C0IX9> recordList) throws JSONException {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(recordList, "recordList");
        if (preloadId.length() != 0 && !recordList.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#xPluginPkgUsed preloadId:");
            sb.append(preloadId);
            sb.append(" routeId:");
            sb.append(routeId);
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            long j = recordList.get(0).LJ;
            jSONObject.put("route_id", routeId);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("xplugin_list", jSONObject2);
            for (C0IX9 c0ix9 : recordList) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("used_ts", c0ix9.LIZJ);
                jSONObject3.put("version", c0ix9.LIZLLL);
                jSONObject2.put(c0ix9.LIZIZ, jSONObject3);
            }
            putUsedRecord(jCurrentTimeMillis, "res_xplugin_pkg_download", preloadId, Long.valueOf(j), jSONObject);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void strategyInfer(String preloadId, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().strategyInfer(System.currentTimeMillis(), preloadId, z, z, z3);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void jscCreatedFailed(String preloadId, int i, String baseBundleVersion, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        String v8Version = JsEngine.getVersion();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(v8Version, "v8Version");
        ipcProvider.jscCreatedFailed(jCurrentTimeMillis, preloadId, i, processType, baseBundleVersion, v8Version, msg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void workerCreatedFailed(String preloadId, int i, String baseBundleVersion, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        String v8Version = JsEngine.getVersion();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(v8Version, "v8Version");
        ipcProvider.workerCreatedFailed(jCurrentTimeMillis, preloadId, i, processType, baseBundleVersion, v8Version, msg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void xPluginPkgDownloadFailed(String preloadId, String[] xPluginId, String[] version, String[] errMsg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().xPluginPkgDownloadFailed(System.currentTimeMillis(), preloadId, xPluginId, version, errMsg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void jscCreatedSuc(String preloadId, int i, long j, String baseBundleVersion) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_jsc_create_");
        sb.append(processType);
        sb.append("_suc");
        String strRelease = StringBuilderCache.release(sb);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(preloadId);
        sb2.append('_');
        sb2.append(strRelease);
        concurrentHashMap.put(StringBuilderCache.release(sb2), lValueOf);
        String v8Version = JsEngine.getVersion();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(v8Version, "v8Version");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.jscCreatedSuc(jCurrentTimeMillis, preloadId, i, j, processType, baseBundleVersion, v8Version, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void workerCreatedSuc(String preloadId, int i, long j, String baseBundleVersion) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_worker_create_");
        sb.append(processType);
        sb.append("_suc");
        String strRelease = StringBuilderCache.release(sb);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(preloadId);
        sb2.append('_');
        sb2.append(strRelease);
        concurrentHashMap.put(StringBuilderCache.release(sb2), lValueOf);
        String v8Version = JsEngine.getVersion();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(v8Version, "v8Version");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.workerCreatedSuc(jCurrentTimeMillis, preloadId, i, j, processType, baseBundleVersion, v8Version, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void xPluginPkgDownloadSuc(String preloadId, Long[] downloadDurMs, String[] xPluginId, String[] version) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(downloadDurMs, "downloadDurMs");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(preloadId);
        sb.append('_');
        sb.append("res_xplugin_pkg_download");
        concurrentHashMap.put(StringBuilderCache.release(sb), lValueOf);
        getIpcProvider().xPluginPkgDownloadSuc(jCurrentTimeMillis, preloadId, downloadDurMs, xPluginId, version);
    }

    private final void putUsedRecord(final long j, final String str, final String str2, final Long l, final JSONObject jSONObject) {
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineImpl.putUsedRecord.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", str);
                jSONObject2.put("preload_id", str2);
                jSONObject2.put("timestamp", j);
                ConcurrentHashMap<String, Long> concurrentHashMap = PreloadTimelineImpl.mPreloadIdTsMap;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append('_');
                sb.append(str);
                Long lRemove = concurrentHashMap.remove(StringBuilderCache.release(sb));
                if (lRemove == null && (lRemove = l) == null) {
                    lRemove = 0L;
                }
                jSONObject2.put("preload_ts", lRemove.longValue());
                jSONObject2.put("params", jSONObject);
                PreloadTimelineImpl.mUsedPoints.put(jSONObject2);
                this.flushUsedRecord();
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void webCreatedFailed(String preloadId, int i, String ttWebVer, String baseBundleVersion, String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(ttWebVer, "ttWebVer");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        ipcProvider.webCreatedFailed(jCurrentTimeMillis, preloadId, i, processType, ttWebVer, baseBundleVersion, msg);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void preStart(String preloadId, PreloadEntryType entryType, String str, SchemaInfo schemaInfo, String techType) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        Intrinsics.checkNotNullParameter(techType, "techType");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().preStart(System.currentTimeMillis(), ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getHostStartUpElapsedRealtime(), preloadCount.incrementAndGet(), preloadId, entryType.name, str, schemaInfo, techType);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void webCreatedSuc(String preloadId, int i, long j, String ttWebVer, String baseBundleVersion) {
        Map<String, Long> info;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(ttWebVer, "ttWebVer");
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (BdpPreloadTimelineUtil.INSTANCE.needCollectMemCpu(preloadId)) {
            info = CollectMemoryAndCpuInfo.getCurProcessMemoryInfo();
        } else {
            info = Collections.emptyMap();
        }
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res_web_create_");
        sb.append(processType);
        sb.append("_suc");
        String strRelease = StringBuilderCache.release(sb);
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(preloadId);
        sb2.append('_');
        sb2.append(strRelease);
        concurrentHashMap.put(StringBuilderCache.release(sb2), lValueOf);
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        Intrinsics.checkNotNullExpressionValue(info, "info");
        ipcProvider.webCreatedSuc(jCurrentTimeMillis, preloadId, i, j, processType, ttWebVer, baseBundleVersion, info);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void pkgDownloadSuc(String preloadId, long j, int i, long j2, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ConcurrentHashMap<String, Long> concurrentHashMap = mPreloadIdTsMap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(preloadId);
        sb.append('_');
        sb.append("res_pkg_download");
        concurrentHashMap.put(StringBuilderCache.release(sb), lValueOf);
        getIpcProvider().pkgDownloadSuc(jCurrentTimeMillis, preloadId, j, i, j2, j3, z);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void otherPreloadTasksSuc(String preloadId, long j, long j2, long j3, long j4, long j5, long j6) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String processType = ProcessUtils.getCurSimpleProcessIdentify();
        PreloadTimelineProvider ipcProvider = getIpcProvider();
        Intrinsics.checkNotNullExpressionValue(processType, "processType");
        ipcProvider.otherPreloadTasksSuc(jCurrentTimeMillis, preloadId, processType, j, j2, j3, j4, j5, j6);
    }

    @Override // com.bytedance.bdp.bdpbase.event.PreloadTimelineService
    public void pitayaInferResult(String preloadId, boolean z, boolean z2, String str, JSONObject jSONObject, JSONObject jSONObject2, String str2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        getIpcProvider().pitayaInferResult(System.currentTimeMillis(), preloadId, z, z2, str, jSONObject, jSONObject2, str2);
    }
}
