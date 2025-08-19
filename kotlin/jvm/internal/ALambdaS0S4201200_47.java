package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.bdp.bdpbase.schema.SchemaChecker;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS0S4201200_47 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public long j7;
    public long j8;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4201200_47 aLambdaS0S4201200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S4201200_47.s1);
        if (preloadLineData == null) {
            String str = aLambdaS0S4201200_47.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#jscCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#jscCreatedSuc ");
            sb2.append(aLambdaS0S4201200_47.s2);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S4201200_47.s1);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_jsc_create_");
            sb3.append(aLambdaS0S4201200_47.s2);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S4201200_47.j8;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S4201200_47.i6);
            orCreateParams.put("jsc_duration", aLambdaS0S4201200_47.j7);
            orCreateParams.put("v8_version", aLambdaS0S4201200_47.s3);
            orCreateParams.put("lib_version", aLambdaS0S4201200_47.s0);
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS0S4201200_47.l4).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S4201200_47.l5, aLambdaS0S4201200_47.s1, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S4201200_47 aLambdaS0S4201200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S4201200_47.s1);
        if (preloadLineData == null) {
            String str = aLambdaS0S4201200_47.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#webCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#webCreatedSuc ");
            sb2.append(aLambdaS0S4201200_47.s2);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S4201200_47.s1);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_web_create_");
            sb3.append(aLambdaS0S4201200_47.s2);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S4201200_47.j7;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S4201200_47.i6);
            orCreateParams.put("web_duration", aLambdaS0S4201200_47.j8);
            orCreateParams.put("tt_webview_version", aLambdaS0S4201200_47.s3);
            orCreateParams.put("lib_version", aLambdaS0S4201200_47.s0);
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS0S4201200_47.l4).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S4201200_47.l5, aLambdaS0S4201200_47.s1, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS0S4201200_47 aLambdaS0S4201200_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S4201200_47.s1);
        if (preloadLineData == null) {
            String str = aLambdaS0S4201200_47.s1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#workerCreatedSuc no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#workerCreatedSuc ");
            sb2.append(aLambdaS0S4201200_47.s2);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S4201200_47.s1);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("res_worker_create_");
            sb3.append(aLambdaS0S4201200_47.s2);
            sb3.append("_suc");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.RESOURCE.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S4201200_47.j8;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S4201200_47.i6);
            orCreateParams.put("worker_duration", aLambdaS0S4201200_47.j7);
            orCreateParams.put("v8_version", aLambdaS0S4201200_47.s3);
            orCreateParams.put("lib_version", aLambdaS0S4201200_47.s0);
            preloadLineData.addItem(preloadLineItem);
            for (Map.Entry entry : ((Map) aLambdaS0S4201200_47.l4).entrySet()) {
                orCreateParams.put((String) entry.getKey(), ((Number) entry.getValue()).longValue());
            }
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S4201200_47.l5, aLambdaS0S4201200_47.s1, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4201200_47 aLambdaS0S4201200_47) throws JSONException {
        String strTechTypeToMpTypeString;
        PreloadEntryType preloadEntryTypeFrom = PreloadEntryType.Companion.from(aLambdaS0S4201200_47.s0);
        String appId = null;
        if (PreloadTimelineProviderImpl.mPointsMap.containsKey(aLambdaS0S4201200_47.s2)) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preStartApp preloadId:");
            sb.append(aLambdaS0S4201200_47.s2);
            sb.append(" appId:");
            SchemaInfo schemaInfo = (SchemaInfo) aLambdaS0S4201200_47.l4;
            if (schemaInfo != null) {
                appId = schemaInfo.getAppId();
            }
            sb.append(appId);
            sb.append(" exist!");
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("PreloadTimeLine", objArr);
        } else {
            try {
                strTechTypeToMpTypeString = SchemaChecker.techTypeToMpTypeString(Integer.parseInt(aLambdaS0S4201200_47.s3));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.tt.m.rep1.pre1.PreloadTimelineProviderImpl$preStart$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                strTechTypeToMpTypeString = "micro_app";
            }
            Object[] objArr2 = new Object[1];
            StringBuilder sb2 = new StringBuilder("#preStartApp preloadId:");
            sb2.append(aLambdaS0S4201200_47.s2);
            sb2.append(" entryType:");
            sb2.append(aLambdaS0S4201200_47.s0);
            sb2.append(" appId:");
            String appId2 = aLambdaS0S4201200_47.s1;
            if (appId2 == null) {
                SchemaInfo schemaInfo2 = (SchemaInfo) aLambdaS0S4201200_47.l4;
                if (schemaInfo2 != null) {
                    appId2 = schemaInfo2.getAppId();
                } else {
                    appId2 = null;
                }
            }
            sb2.append(appId2);
            sb2.append(" mpType:");
            sb2.append(strTechTypeToMpTypeString);
            sb2.append(" start");
            objArr2[0] = sb2.toString();
            BdpLogger.i("PreloadTimeLine", objArr2);
            PreloadLineData preloadLineData = new PreloadLineData(aLambdaS0S4201200_47.s2, preloadEntryTypeFrom, strTechTypeToMpTypeString);
            PreloadTimelineProviderImpl.mPointsMap.put(aLambdaS0S4201200_47.s2, preloadLineData);
            PreloadLineItem preloadLineItem = new PreloadLineItem("ev_preload_start", PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S4201200_47.j8;
            preloadLineItem.isLowValue = true;
            PreloadTimelineProviderImpl preloadTimelineProviderImpl = (PreloadTimelineProviderImpl) aLambdaS0S4201200_47.l5;
            SchemaInfo schemaInfo3 = (SchemaInfo) aLambdaS0S4201200_47.l4;
            String str = aLambdaS0S4201200_47.s1;
            if (str == null) {
                if (schemaInfo3 != null) {
                    appId = schemaInfo3.getAppId();
                }
            } else {
                appId = str;
            }
            preloadTimelineProviderImpl.addPreStartParams(preloadLineData, preloadLineItem, schemaInfo3, appId, aLambdaS0S4201200_47.s3, strTechTypeToMpTypeString);
            JSONObject orCreateCommon = preloadLineItem.getOrCreateCommon();
            orCreateCommon.put("host_boot_duration", System.currentTimeMillis() - aLambdaS0S4201200_47.j7);
            orCreateCommon.put("host_boot_count", aLambdaS0S4201200_47.i6);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S4201200_47.l5, aLambdaS0S4201200_47.s2, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S4201200_47(String str, String str2, SchemaInfo schemaInfo, String str3, String str4, long j, PreloadTimelineProviderImpl preloadTimelineProviderImpl, long j2, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.s2 = str2;
        this.l4 = schemaInfo;
        this.s3 = str3;
        this.s1 = str4;
        this.j8 = j;
        this.l5 = preloadTimelineProviderImpl;
        this.j7 = j2;
        this.i6 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0010: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S4201200_47) (LINE:168034320) kotlin.jvm.internal.ALambdaS0S4201200_47.s3 java.lang.String, block:B:4:0x0005 */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0028: IPUT (r10 I:java.lang.String), (r1 I:kotlin.jvm.internal.ALambdaS0S4201200_47) (LINE:168034344) kotlin.jvm.internal.ALambdaS0S4201200_47.s3 java.lang.String, block:B:7:0x001d */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x000c: IPUT (r7 I:int), (r1 I:kotlin.jvm.internal.ALambdaS0S4201200_47) (LINE:168034316) kotlin.jvm.internal.ALambdaS0S4201200_47.i6 int, block:B:4:0x0005 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0024: IPUT (r7 I:int), (r1 I:kotlin.jvm.internal.ALambdaS0S4201200_47) (LINE:168034340) kotlin.jvm.internal.ALambdaS0S4201200_47.i6 int, block:B:7:0x001d */
    public ALambdaS0S4201200_47(java.lang.String r3, java.lang.String r4, java.lang.String r5, long r6, int r8, long r9, java.lang.String r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.Long> r13, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl r14) {
        /*
            r2 = this;
            r2.$t = r14
            switch(r14) {
                case 0: goto L1d;
                case 1: goto L5;
                case 2: goto L5;
                case 3: goto L1d;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s1 = r3
            r1.s2 = r4
            r1.j7 = r5
            r1.i6 = r7
            r1.j8 = r8
            r1.s3 = r10
            r1.s0 = r11
            r1.l4 = r12
            r1.l5 = r13
            r0 = 0
        L19:
            r1.<init>(r0)
            return
        L1d:
            r1 = r2
            r1.s1 = r3
            r1.s2 = r4
            r1.j8 = r5
            r1.i6 = r7
            r1.j7 = r8
            r1.s3 = r10
            r1.s0 = r11
            r1.l4 = r12
            r1.l5 = r13
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S4201200_47.<init>(java.lang.String, java.lang.String, long, int, long, java.lang.String, java.lang.String, java.util.Map, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl, int):void");
    }
}
