package com.tt.miniapp.report.preload;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS0S2100200_47;
import kotlin.jvm.internal.ALambdaS0S4201200_47;
import kotlin.jvm.internal.ALambdaS0S5101100_47;
import kotlin.jvm.internal.ALambdaS135S1000000_47;
import kotlin.jvm.internal.ALambdaS3S1400100_47;
import kotlin.jvm.internal.ALambdaS3S2200100_47;
import kotlin.jvm.internal.ALambdaS4S1110100_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class PreloadTimelineProviderImpl implements PreloadTimelineProvider {
    public static int childProcessCount;
    public static final Lazy<JSONObject> config$delegate;
    public static final Lazy<JSONObject> entryConfig$delegate;
    public static final Lazy<JSONObject> libraConfig$delegate;
    public static final BdpTask mTaskBuilder;
    public static final Lazy<File> rateFileDir$delegate;
    public static final Lazy<Pair<Integer, Boolean>> sampleRateInfo$delegate;
    public static final GroupConfig taskGroup;
    public static final Companion Companion = new Companion();
    public static final Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
    public static final ConcurrentHashMap<String, PreloadLineData> mPointsMap = new ConcurrentHashMap<>();

    @JvmStatic
    public static final boolean checkCollectMemCpuEnable(PreloadEntryType preloadEntryType) {
        return Companion.checkCollectMemCpuEnable(preloadEntryType);
    }

    @JvmStatic
    public static final void cleanAndSavePreloadRate(int i, int i2, boolean z) {
        Companion.cleanAndSavePreloadRate(i, i2, z);
    }

    @JvmStatic
    public static final boolean disableLowValueDataReport(PreloadEntryType preloadEntryType) {
        return Companion.disableLowValueDataReport(preloadEntryType);
    }

    @JvmStatic
    public static final boolean disableStartFinishCollectMemCpu(PreloadEntryType preloadEntryType) {
        return Companion.disableStartFinishCollectMemCpu(preloadEntryType);
    }

    @JvmStatic
    public static final Pair<Integer, Boolean> findPreloadRateAndHitSample() {
        return Companion.findPreloadRateAndHitSample();
    }

    public static final int getChildProcessCount() {
        return Companion.getChildProcessCount();
    }

    public static final JSONObject getConfig() {
        return Companion.getConfig();
    }

    public static final JSONObject getEntryConfig() {
        return Companion.getEntryConfig();
    }

    public static final JSONObject getLibraConfig() {
        return Companion.getLibraConfig();
    }

    public static final File getRateFileDir() {
        return Companion.getRateFileDir();
    }

    public static final Pair<Integer, Boolean> getSampleRateInfo() {
        return Companion.getSampleRateInfo();
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getChildProcessCount$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getConfig$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getContext$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getEntryConfig$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getLibraConfig$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMPointsMap$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getMTaskBuilder$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getRateFileDir$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getSampleRateInfo$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getTaskGroup$annotations() {
        }

        public final int getChildProcessCount() {
            return PreloadTimelineProviderImpl.childProcessCount;
        }

        public final JSONObject getConfig() {
            return PreloadTimelineProviderImpl.config$delegate.getValue();
        }

        public final JSONObject getEntryConfig() {
            return PreloadTimelineProviderImpl.entryConfig$delegate.getValue();
        }

        public final JSONObject getLibraConfig() {
            return PreloadTimelineProviderImpl.libraConfig$delegate.getValue();
        }

        public final File getRateFileDir() {
            return PreloadTimelineProviderImpl.rateFileDir$delegate.getValue();
        }

        public final Pair<Integer, Boolean> getSampleRateInfo() {
            return PreloadTimelineProviderImpl.sampleRateInfo$delegate.getValue();
        }

        @JvmStatic
        public final Pair<Integer, Boolean> findPreloadRateAndHitSample() {
            File file;
            try {
                File[] fileArrListFiles = getRateFileDir().listFiles(new FileFilter() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl$Companion$findPreloadRateAndHitSample$file$1
                    @Override // java.io.FileFilter
                    public final boolean accept(File file2) {
                        if (file2.isDirectory()) {
                            return false;
                        }
                        String name = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "file.name");
                        if (!StringsKt__StringsJVMKt.startsWith$default(name, "preloadRate", false, 2, null)) {
                            return false;
                        }
                        return true;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "dir.listFiles { file -> …ELOAD_FILE_RATE_PREFIX) }");
                file = (File) ArraysKt___ArraysKt.firstOrNull(fileArrListFiles);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pre1.pre58", "finpreratandhitsam2", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("PreloadTimeLine", "#findPreloadRateAndHitSample fail", th);
            }
            if (file == null) {
                return TuplesKt.to(0, Boolean.FALSE);
            }
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "file.name");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 5) {
                return TuplesKt.to(0, Boolean.FALSE);
            }
            if (ProcessUtil.checkProcessExist(PreloadTimelineProviderImpl.context, Integer.parseInt((String) listSplit$default.get(1)))) {
                PreloadTimelineProviderImpl.childProcessCount = Integer.parseInt((String) listSplit$default.get(4)) + 1;
                File parentFile = file.getParentFile();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((String) listSplit$default.get(0));
                sb.append('_');
                sb.append((String) listSplit$default.get(1));
                sb.append('_');
                sb.append((String) listSplit$default.get(2));
                sb.append('_');
                sb.append((String) listSplit$default.get(3));
                sb.append('_');
                sb.append(getChildProcessCount());
                file.renameTo(new File(parentFile, StringBuilderCache.release(sb)));
                return TuplesKt.to(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(2))), Boolean.valueOf(Boolean.parseBoolean((String) listSplit$default.get(3))));
            }
            return TuplesKt.to(0, Boolean.FALSE);
        }

        @JvmStatic
        public final boolean disableLowValueDataReport(PreloadEntryType entryType) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            JSONObject entryConfig = getEntryConfig();
            if (entryConfig != null && (jSONObjectOptJSONObject = entryConfig.optJSONObject(entryType.name)) != null) {
                return jSONObjectOptJSONObject.optBoolean("disable_low_value_report", false);
            }
            JSONObject config = getConfig();
            if (config != null) {
                return config.optBoolean("disable_low_value_report", false);
            }
            if (DebugUtil.DEBUG) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final boolean disableStartFinishCollectMemCpu(PreloadEntryType entryType) {
            JSONObject jSONObjectOptJSONObject;
            Intrinsics.checkNotNullParameter(entryType, "entryType");
            JSONObject entryConfig = getEntryConfig();
            if (entryConfig != null && (jSONObjectOptJSONObject = entryConfig.optJSONObject(entryType.name)) != null) {
                return jSONObjectOptJSONObject.optBoolean("disable_start_end_meminfo", true);
            }
            JSONObject config = getConfig();
            if (config != null) {
                return config.optBoolean("disable_start_end_meminfo", true);
            }
            if (!DebugUtil.DEBUG) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean checkCollectMemCpuEnable(com.bytedance.bdp.bdpbase.event.PreloadEntryType r7) {
            /*
                r6 = this;
                java.lang.String r0 = "entryType"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                org.json.JSONObject r1 = r6.getEntryConfig()
                java.lang.String r3 = "meminfo_rate"
                r5 = 1
                if (r1 == 0) goto L3b
                java.lang.String r0 = r7.name
                org.json.JSONObject r0 = r1.optJSONObject(r0)
                if (r0 == 0) goto L3b
                double r0 = r0.optDouble(r3)
                java.lang.Double r2 = java.lang.Double.valueOf(r0)
                double r0 = r2.doubleValue()
                boolean r0 = java.lang.Double.isNaN(r0)
                r0 = r0 ^ 1
                if (r0 == 0) goto L3b
                double r3 = r2.doubleValue()
            L2e:
                kotlin.random.Random$Default r0 = kotlin.random.Random.Default
                float r0 = r0.nextFloat()
                double r1 = (double) r0
                int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r0 < 0) goto L3a
                r5 = 0
            L3a:
                return r5
            L3b:
                org.json.JSONObject r0 = r6.getConfig()
                if (r0 == 0) goto L5a
                double r0 = r0.optDouble(r3)
                java.lang.Double r2 = java.lang.Double.valueOf(r0)
                double r0 = r2.doubleValue()
                boolean r0 = java.lang.Double.isNaN(r0)
                r0 = r0 ^ 1
                if (r0 == 0) goto L5a
                double r3 = r2.doubleValue()
                goto L2e
            L5a:
                boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUG
                if (r0 == 0) goto L61
                r3 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                goto L2e
            L61:
                r3 = 0
                goto L2e
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.Companion.checkCollectMemCpuEnable(com.bytedance.bdp.bdpbase.event.PreloadEntryType):boolean");
        }

        @JvmStatic
        public final void cleanAndSavePreloadRate(int i, int i2, boolean z) {
            try {
                File rateFileDir = getRateFileDir();
                File[] fileArrListFiles = rateFileDir.listFiles(new FileFilter() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl$Companion$cleanAndSavePreloadRate$1
                    @Override // java.io.FileFilter
                    public final boolean accept(File file) {
                        if (file.isDirectory()) {
                            return false;
                        }
                        String name = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "file.name");
                        if (!StringsKt__StringsJVMKt.startsWith$default(name, "preloadRate", false, 2, null)) {
                            return false;
                        }
                        return true;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "dir.listFiles { file -> …ELOAD_FILE_RATE_PREFIX) }");
                for (File file : fileArrListFiles) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadRate_");
                sb.append(i);
                sb.append('_');
                sb.append(i2);
                sb.append('_');
                sb.append(z);
                sb.append("_0");
                new File(rateFileDir, StringBuilderCache.release(sb)).createNewFile();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pre1.pre58", "cle1andsaprerat", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("PreloadTimeLine", "#cleanAndSavePreloadRate", th);
            }
        }
    }

    static {
        GroupConfig groupConfigProduceGroup = BdpTask.Companion.produceGroup(1);
        taskGroup = groupConfigProduceGroup;
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(groupConfigProduceGroup);
        builder.priority(BdpTask.Priority.V_LOW);
        builder.onCPU();
        builder.nonCancel();
        builder.runnable(AFLambdaS345S0000000_47.get$arr$(135));
        mTaskBuilder = builder.build();
        config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(133));
        libraConfig$delegate = LazyKt__LazyJVMKt.lazy((PreloadTimelineProviderImpl$Companion$libraConfig$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl$Companion$libraConfig$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() {
                JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_preload_resource_config_ab");
                if (settingJson != null && !Double.isNaN(settingJson.optDouble("rate"))) {
                    return settingJson;
                }
                return null;
            }
        });
        entryConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(134));
        sampleRateInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(137));
        rateFileDir$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(136));
    }

    public final int flushEvent(String str) {
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS135S1000000_47(str, 4));
        return builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void delayFinish(String preloadId, long j, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS4S1110100_47(preloadId, j, z, this, 0));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pitayaReady(long j, String preloadId, boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS4S1110100_47(preloadId, j, z, this, 1));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void adDependInitStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 0));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void adDependInitSuc(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 1));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void asyncSdkInitStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 2));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void asyncSdkInitSuc(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 3));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void cloudInitStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 4));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void cloudInitSuc(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 5));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void ctrScore(final long j, final String preloadId, final double d, final double d2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.ctrScore.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#ctrScore no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#ctrScore preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("ev_ctr_score", PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    preloadLineItem.isLowValue = true;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("ctr_prob", d);
                    orCreateParams.put("threshold", d2);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void jscCreatedStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 7));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void lynxEnvInitStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 8));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void lynxEnvInitSuc(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 9));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pdfCreatedSuc(long j, String preloadId, long j2, String processType) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S2100200_47(preloadId, processType, j, j2, this, 0));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pfCreatedSuc(long j, String preloadId, long j2, String processType) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S2100200_47(preloadId, processType, j, j2, this, 1));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pkgDownloadFailed(final long j, final String preloadId, final String type, final String msg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.pkgDownloadFailed.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#pkgDownloadFailed no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#pkgDownloadFailed preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("ev_pkg_failed", PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("type", type);
                    orCreateParams.put("fail_msg", msg);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void preloadClassSuc(long j, String preloadId, long j2, String processType) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S2100200_47(preloadId, processType, j, j2, this, 2));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void preloadFinish(long j, String preloadId, String finishType, String msg) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(finishType, "finishType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        PreloadFinishType preloadFinishTypeFrom = PreloadFinishType.Companion.from(finishType);
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        doFinish(j, preloadId, preloadFinishTypeFrom, msg, j2);
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void preloadModeConfig(final long j, final String preloadId, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.preloadModeConfig.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#preloadModeConfig no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#preloadModeConfig preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("ev_mode_config", PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    preloadLineItem.isLowValue = true;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("preload_main", z);
                    orCreateParams.put("preload_miniappX", z2);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void preloadPluginReady(long j, String preloadId, long j2, String pluginName) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(pluginName, "pluginName");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new ALambdaS0S2100200_47(preloadId, j, j2, pluginName, this, 3));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void sdkInitStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 10));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void videoEngineCreatedSuc(long j, String preloadId, long j2, String processType) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S2100200_47(preloadId, processType, j, j2, this, 4));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void workerCreatedStart(long j, String preloadId, String processType, Map<String, Long> info) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS3S2200100_47(preloadId, processType, (String) j, (long) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 11));
        builderNewBuilder.start();
    }

    public final int doFinish(long j, String str, PreloadFinishType preloadFinishType, String str2, long j2) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(taskGroup);
        builder.delayedMillis(j2);
        builder.runnable(new ALambdaS3S2200100_47(str, j, preloadFinishType, str2, this, 6));
        return builder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void strategyInfer(final long j, final String preloadId, final boolean z, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.strategyInfer.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#strategyInfer no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#strategyInfer preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("ev_strategy_infer", PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    preloadLineItem.isLowValue = true;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("high_active", z);
                    orCreateParams.put("high_avg_load", z2);
                    orCreateParams.put("pythia_low_pref", z3);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void viewCreatedSuc(final long j, final String preloadId, final long j2, final long j3, final String processType) {
        long j4;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j4 = 100;
        } else {
            j4 = 0;
        }
        builderNewBuilder.delayedMillis(j4);
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.viewCreatedSuc.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#viewCreatedSuc no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#viewCreatedSuc ");
                    sb2.append(processType);
                    sb2.append(" preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ev_view_create_");
                    sb3.append(processType);
                    sb3.append("_suc");
                    PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
                    preloadLineItem.timestamp = j;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("mini_app_view_duration", j2);
                    orCreateParams.put("single_page_duration", j3);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void webCreatedStart(final long j, final String preloadId, final String processType, final Map<String, Long> info, final boolean z) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.webCreatedStart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#webCreatedStart no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#webCreatedStart ");
                    sb2.append(processType);
                    sb2.append(" preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ev_web_create_");
                    sb3.append(processType);
                    sb3.append("_start");
                    PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    preloadLineData.addItem(preloadLineItem);
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("is_preload_pf", z);
                    for (Map.Entry<String, Long> entry : info.entrySet()) {
                        orCreateParams.put(entry.getKey(), entry.getValue().longValue());
                    }
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void xPluginPkgDownloadFailed(long j, String preloadId, String[] xPluginId, String[] version, String[] errMsg) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (preloadId.length() != 0 && xPluginId.length != 0 && xPluginId.length == version.length && xPluginId.length == errMsg.length) {
            BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
            builderNewBuilder.runnable(new ALambdaS3S1400100_47(preloadId, j, xPluginId, errMsg, version, this, 0));
            builderNewBuilder.start();
        }
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void xPluginPkgDownloadSuc(long j, String preloadId, Long[] downloadDurMs, String[] xPluginId, String[] version) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(downloadDurMs, "downloadDurMs");
        Intrinsics.checkNotNullParameter(xPluginId, "xPluginId");
        Intrinsics.checkNotNullParameter(version, "version");
        if (preloadId.length() != 0 && xPluginId.length != 0 && xPluginId.length == downloadDurMs.length && xPluginId.length == version.length) {
            BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
            builderNewBuilder.runnable(new ALambdaS3S1400100_47(preloadId, j, xPluginId, downloadDurMs, version, this, 1));
            builderNewBuilder.start();
        }
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void sdkInitSuc(final long j, final String preloadId, final String processType, final long j2, final Map<String, Long> info, final String cpuMemoryLevel) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(cpuMemoryLevel, "cpuMemoryLevel");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.sdkInitSuc.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#sdkInitSuc no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#sdkInitSuc ");
                    sb2.append(processType);
                    sb2.append(" preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("res_sdk_init_");
                    sb3.append(processType);
                    sb3.append("_suc");
                    PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
                    preloadLineItem.timestamp = j;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    long j4 = j2;
                    if (j4 > 0) {
                        orCreateParams.put("ipc_dur", j4);
                    }
                    if (cpuMemoryLevel.length() > 0) {
                        orCreateParams.put("cpu_memory_level", cpuMemoryLevel);
                    }
                    preloadLineData.addItem(preloadLineItem);
                    for (Map.Entry<String, Long> entry : info.entrySet()) {
                        orCreateParams.put(entry.getKey(), entry.getValue().longValue());
                    }
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    public final void addPreStartParams(PreloadLineData preloadLineData, PreloadLineItem preloadLineItem, SchemaInfo schemaInfo, String str, String str2, String str3) throws JSONException {
        Object objOpt;
        Object objOpt2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject orCreateCommon = preloadLineItem.getOrCreateCommon();
        orCreateCommon.put("entry_type", preloadLineData.entryType.name);
        orCreateCommon.put("mp_type", str3);
        if (str != null) {
            orCreateCommon.put("schema_mp_id", str);
        }
        if (schemaInfo != null) {
            String startPage = schemaInfo.getStartPage();
            String str4 = "";
            if (startPage == null) {
                startPage = "";
            }
            orCreateCommon.put("schema_start_page", startPage);
            JSONObject query = schemaInfo.getQuery();
            if (query != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) != null) {
                str4 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            orCreateCommon.put("schema_query", str4);
            orCreateCommon.put("schema_scene", schemaInfo.getScene());
            orCreateCommon.put("schema_launch_from", schemaInfo.getLaunchFrom());
            orCreateCommon.put("schema_location", schemaInfo.getLocation());
            JSONObject bdpLog = schemaInfo.getBdpLog();
            Object objOpt3 = null;
            if (bdpLog != null) {
                objOpt = bdpLog.opt("entrance_form");
            } else {
                objOpt = null;
            }
            orCreateCommon.put("schema_entrance_from", objOpt);
            JSONObject bdpLog2 = schemaInfo.getBdpLog();
            if (bdpLog2 != null) {
                objOpt2 = bdpLog2.opt("enter_from_merge");
            } else {
                objOpt2 = null;
            }
            orCreateCommon.put("schema_enter_from_merge", objOpt2);
            JSONObject bdpLog3 = schemaInfo.getBdpLog();
            if (bdpLog3 != null) {
                objOpt3 = bdpLog3.opt("enter_position");
            }
            orCreateCommon.put("schema_enter_position", objOpt3);
            orCreateCommon.put("schema_mp_type", schemaInfo.getMpType());
            orCreateCommon.put("schema_mp_version_type", schemaInfo.getVersionType().name());
            orCreateCommon.put("schema_bdp_log", String.valueOf(schemaInfo.getBdpLog()));
        }
        Companion companion = Companion;
        orCreateCommon.put("sample_rate", companion.getSampleRateInfo().getFirst().intValue());
        orCreateCommon.put("sample_rate_restore", Math.round((1.0d / (companion.getSampleRateInfo().getFirst().doubleValue() / 100.0d)) * 100) / 100.0d);
        orCreateCommon.put("can_collect_mem_cpu", preloadLineData.canCollectMemCpuInfo);
        orCreateCommon.put("bdp_sdk_version", BdpManager.getInst().getSDKInfo().getBdpSDKVersion());
        orCreateCommon.put("tech_type", str2);
        orCreateCommon.put("vid", StringUtils.append(((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids(), Constants.ACCEPT_TIME_SEPARATOR_SP));
        JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
        if (preloadLineData.canCollectMemCpuInfo && !companion.disableStartFinishCollectMemCpu(preloadLineData.entryType)) {
            Application context2 = context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            for (Map.Entry<String, Long> entry : CollectMemoryAndCpuInfo.getHostAndAppXMemoryInfo(context2).entrySet()) {
                orCreateParams.put(entry.getKey(), entry.getValue().longValue());
            }
        }
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pkgDownloadSuc(final long j, final String preloadId, final long j2, final int i, final long j3, final long j4, final boolean z) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.pkgDownloadSuc.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#pkgDownloadSuc no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#pkgDownloadSuc preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("res_pkg_download", PreloadItemType.RESOURCE.INSTANCE);
                    preloadLineItem.timestamp = j;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("download_dur", j2);
                    orCreateParams.put("pkg_count", i);
                    orCreateParams.put("is_upgrade", z);
                    if (z) {
                        orCreateParams.put("old_version", j3);
                        orCreateParams.put("new_version", j4);
                    }
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void jscCreatedFailed(long j, String preloadId, int i, String processType, String baseBundleVer, String v8Ver, String msg) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(v8Ver, "v8Ver");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS0S5101100_47(preloadId, processType, j, i, msg, v8Ver, baseBundleVer, this, 0));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void webCreatedFailed(long j, String preloadId, int i, String processType, String ttWebVer, String baseBundleVer, String msg) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(ttWebVer, "ttWebVer");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS0S5101100_47(preloadId, processType, j, i, ttWebVer, baseBundleVer, msg, this, 1));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void workerCreatedFailed(long j, String preloadId, int i, String processType, String baseBundleVer, String v8Ver, String msg) {
        long j2;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(v8Ver, "v8Ver");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j2 = 100;
        } else {
            j2 = 0;
        }
        builderNewBuilder.delayedMillis(j2);
        builderNewBuilder.runnable(new ALambdaS0S5101100_47(preloadId, processType, j, i, msg, v8Ver, baseBundleVer, this, 2));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void pitayaInferResult(final long j, final String preloadId, final boolean z, final boolean z2, final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final String str2) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.pitayaInferResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str3 = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#pitayaInferResult no preloadId:");
                    sb.append(str3);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#pitayaInferResult preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    PreloadLineItem preloadLineItem = new PreloadLineItem("ev_pitaya_infer", PreloadItemType.EVENT.INSTANCE);
                    preloadLineItem.timestamp = j;
                    preloadLineItem.isLowValue = true;
                    if (z) {
                        preloadLineItem.getOrCreateCommon().put("pitaya_need_preload", z2);
                    }
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("success", z);
                    orCreateParams.put("err_msg", str);
                    orCreateParams.put("outputData", jSONObject);
                    orCreateParams.put("extraParamsPitaya", jSONObject2);
                    orCreateParams.put("packageInfo", str2);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void preStart(long j, long j2, int i, String preloadId, String entryTypeString, String str, SchemaInfo schemaInfo, String techType) {
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryTypeString, "entryTypeString");
        Intrinsics.checkNotNullParameter(techType, "techType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        builderNewBuilder.priority(1);
        builderNewBuilder.runnable(new ALambdaS0S4201200_47(entryTypeString, preloadId, schemaInfo, techType, str, j, this, j2, i, 1));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void jscCreatedSuc(long j, String preloadId, int i, long j2, String processType, String baseBundleVer, String v8Ver, Map<String, Long> info) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(v8Ver, "v8Ver");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S4201200_47(preloadId, processType, (String) j, (long) i, (int) j2, (long) v8Ver, baseBundleVer, (String) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 0));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void webCreatedSuc(long j, String preloadId, int i, long j2, String processType, String ttWebVer, String baseBundleVer, Map<String, Long> info) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(ttWebVer, "ttWebVer");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S4201200_47(preloadId, processType, (String) j, (long) i, (int) j2, (long) ttWebVer, baseBundleVer, (String) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 2));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void workerCreatedSuc(long j, String preloadId, int i, long j2, String processType, String baseBundleVer, String v8Ver, Map<String, Long> info) {
        long j3;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        Intrinsics.checkNotNullParameter(baseBundleVer, "baseBundleVer");
        Intrinsics.checkNotNullParameter(v8Ver, "v8Ver");
        Intrinsics.checkNotNullParameter(info, "info");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j3 = 100;
        } else {
            j3 = 0;
        }
        builderNewBuilder.delayedMillis(j3);
        builderNewBuilder.runnable(new ALambdaS0S4201200_47(preloadId, processType, (String) j, (long) i, (int) j2, (long) v8Ver, baseBundleVer, (String) info, (Map<String, Long>) this, (PreloadTimelineProviderImpl) 3));
        builderNewBuilder.start();
    }

    @Override // com.tt.miniapp.report.preload.PreloadTimelineProvider
    public void otherPreloadTasksSuc(final long j, final String preloadId, final String processType, final long j2, final long j3, final long j4, final long j5, final long j6, final long j7) {
        long j8;
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(processType, "processType");
        if (preloadId.length() == 0) {
            return;
        }
        BdpTask.Builder builderNewBuilder = mTaskBuilder.newBuilder();
        if (mPointsMap.get(preloadId) == null) {
            j8 = 100;
        } else {
            j8 = 0;
        }
        builderNewBuilder.delayedMillis(j8);
        builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.report.preload.PreloadTimelineProviderImpl.otherPreloadTasksSuc.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(preloadId);
                if (preloadLineData == null) {
                    String str = preloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("#otherPreloadTasksSuc no preloadId:");
                    sb.append(str);
                    sb.append(" exist");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("#otherPreloadTasksSuc ");
                    sb2.append(processType);
                    sb2.append(" preloadId:");
                    sb2.append(preloadId);
                    sb2.append(" start");
                    BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ev_other_preload_tasks_");
                    sb3.append(processType);
                    sb3.append("_suc");
                    PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
                    preloadLineItem.timestamp = j;
                    JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
                    orCreateParams.put("config_update_duration", j2);
                    orCreateParams.put("cloud_clean_app_duration", j3);
                    orCreateParams.put("clear_mini_app_cache_duration", j4);
                    orCreateParams.put("clear_plugin_cache_duration", j5);
                    orCreateParams.put("screen_shot_init_duration", j6);
                    orCreateParams.put("offline_zip_duration", j7);
                    preloadLineData.addItem(preloadLineItem);
                    PreloadTimelineProvider.DefaultImpls.delayFinish$default(this, preloadId, 0L, false, 6, null);
                }
                return Unit.INSTANCE;
            }
        });
        builderNewBuilder.start();
    }
}
