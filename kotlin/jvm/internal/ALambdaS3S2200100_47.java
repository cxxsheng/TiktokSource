package kotlin.jvm.internal;

import android.app.Application;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadFinishType;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.preload.CollectMemoryAndCpuInfo;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS3S2200100_47 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#adDependInitStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#adDependInitStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_ad_depend_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#adDependInitSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#adDependInitSuc ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_ad_depend_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#sdkInitStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#sdkInitStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_sdk_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#workerCreatedStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#workerCreatedStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_worker_create_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            preloadLineData.addItem(preloadLineItem);
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#asyncSdkInitStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#asyncSdkInitStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_async_sdk_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#asyncSdkInitSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#asyncSdkInitSuc ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_async_sdk_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#cloudInitStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#cloudInitStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_cloud_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#cloudInitSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#cloudInitSuc ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_cloud_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s1);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadFinish no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadFinish preloadId:");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            PreloadLineItem preloadLineItem = new PreloadLineItem("ev_preload_finish", PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            preloadLineItem.isLowValue = true;
            preloadLineItem.getOrCreateCommon().put("preload_finish_type", ((PreloadFinishType) aLambdaS3S2200100_47.l2).name);
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("preload_finish_msg", aLambdaS3S2200100_47.s0);
            preloadLineData.addItem(preloadLineItem);
            if (preloadLineData.canCollectMemCpuInfo && !PreloadTimelineProviderImpl.Companion.disableStartFinishCollectMemCpu(preloadLineData.entryType)) {
                Application context = PreloadTimelineProviderImpl.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                for (Map.Entry<String, Long> entry : CollectMemoryAndCpuInfo.getHostAndAppXMemoryInfo(context).entrySet()) {
                    orCreateParams.put(entry.getKey(), entry.getValue().longValue());
                }
            }
            ((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3).flushEvent(aLambdaS3S2200100_47.s1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#jscCreatedStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#jscCreatedStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_jsc_create_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            preloadLineData.addItem(preloadLineItem);
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lynxEnvInitStart no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#lynxEnvInitStart ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_lynx_env_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_start");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS3S2200100_47 aLambdaS3S2200100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS3S2200100_47.s0);
        if (preloadLineData == null) {
            String str = aLambdaS3S2200100_47.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#lynxEnvInitSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#lynxEnvInitSuc ");
            sb2.append(aLambdaS3S2200100_47.s1);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS3S2200100_47.s0);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_lynx_env_init_");
            sb3.append(aLambdaS3S2200100_47.s1);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS3S2200100_47.j4;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS3S2200100_47.l2).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS3S2200100_47.l3, aLambdaS3S2200100_47.s0, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS3S2200100_47(String str, long j, PreloadFinishType preloadFinishType, String str2, PreloadTimelineProviderImpl preloadTimelineProviderImpl, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.j4 = j;
        this.l2 = preloadFinishType;
        this.s0 = str2;
        this.l3 = preloadTimelineProviderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0009: IPUT (r7 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS3S2200100_47) (LINE:100925449) kotlin.jvm.internal.ALambdaS3S2200100_47.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS3S2200100_47(String str, String str2, String str3, long j, Map<String, Long> map, PreloadTimelineProviderImpl preloadTimelineProviderImpl) {
        Object obj;
        super(0);
        this.$t = preloadTimelineProviderImpl;
        this.s0 = str;
        this.s1 = str2;
        this.j4 = str3;
        this.l2 = obj;
        this.l3 = map;
    }
}
