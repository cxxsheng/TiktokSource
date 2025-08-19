package kotlin.jvm.internal;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.event.PreloadItemType;
import com.bytedance.bdp.bdpbase.event.PreloadLineData;
import com.bytedance.bdp.bdpbase.event.PreloadLineItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.preload.PreloadTimelineProvider;
import com.tt.miniapp.report.preload.PreloadTimelineProviderImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS0S5101100_47 extends Lambda implements Function0 {
    public final int $t;
    public int i6;
    public long j7;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S5101100_47 aLambdaS0S5101100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S5101100_47.s2);
        if (preloadLineData == null) {
            String str = aLambdaS0S5101100_47.s2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#jscCreatedFailed no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#jscCreatedFailed ");
            sb2.append(aLambdaS0S5101100_47.s3);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S5101100_47.s2);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_jsc_create_");
            sb3.append(aLambdaS0S5101100_47.s3);
            sb3.append("_failed");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S5101100_47.j7;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S5101100_47.i6);
            orCreateParams.put("err_msg", aLambdaS0S5101100_47.s1);
            orCreateParams.put("v8_version", aLambdaS0S5101100_47.s4);
            orCreateParams.put("lib_version", aLambdaS0S5101100_47.s0);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S5101100_47.l5, aLambdaS0S5101100_47.s2, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S5101100_47 aLambdaS0S5101100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S5101100_47.s2);
        if (preloadLineData == null) {
            String str = aLambdaS0S5101100_47.s2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#webCreatedFailed no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#webCreatedFailed ");
            sb2.append(aLambdaS0S5101100_47.s3);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S5101100_47.s2);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_web_create_");
            sb3.append(aLambdaS0S5101100_47.s3);
            sb3.append("_failed");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S5101100_47.j7;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S5101100_47.i6);
            orCreateParams.put("tt_webview_version", aLambdaS0S5101100_47.s4);
            orCreateParams.put("lib_version", aLambdaS0S5101100_47.s0);
            orCreateParams.put("err_msg", aLambdaS0S5101100_47.s1);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S5101100_47.l5, aLambdaS0S5101100_47.s2, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S5101100_47 aLambdaS0S5101100_47) throws JSONException {
        PreloadLineData preloadLineData = PreloadTimelineProviderImpl.mPointsMap.get(aLambdaS0S5101100_47.s2);
        if (preloadLineData == null) {
            String str = aLambdaS0S5101100_47.s2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#workerCreatedFailed no preloadId:");
            sb.append(str);
            sb.append(" exist");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#workerCreatedFailed ");
            sb2.append(aLambdaS0S5101100_47.s3);
            sb2.append(" preloadId:");
            sb2.append(aLambdaS0S5101100_47.s2);
            sb2.append(" start");
            BdpLogger.i("PreloadTimeLine", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ev_worker_create_");
            sb3.append(aLambdaS0S5101100_47.s3);
            sb3.append("_failed");
            PreloadLineItem preloadLineItem = new PreloadLineItem(StringBuilderCache.release(sb3), PreloadItemType.EVENT.INSTANCE);
            preloadLineItem.timestamp = aLambdaS0S5101100_47.j7;
            JSONObject orCreateParams = preloadLineItem.getOrCreateParams();
            orCreateParams.put("create_order", aLambdaS0S5101100_47.i6);
            orCreateParams.put("err_msg", aLambdaS0S5101100_47.s1);
            orCreateParams.put("v8_version", aLambdaS0S5101100_47.s4);
            orCreateParams.put("lib_version", aLambdaS0S5101100_47.s0);
            preloadLineData.addItem(preloadLineItem);
            PreloadTimelineProvider.DefaultImpls.delayFinish$default((PreloadTimelineProviderImpl) aLambdaS0S5101100_47.l5, aLambdaS0S5101100_47.s2, 0L, false, 6, null);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S5101100_47(java.lang.String r3, java.lang.String r4, long r5, int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl r11, int r12) {
        /*
            r2 = this;
            r2.$t = r12
            switch(r12) {
                case 0: goto L1b;
                case 1: goto L5;
                case 2: goto L1b;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s2 = r3
            r1.s3 = r4
            r1.j7 = r5
            r1.i6 = r7
            r1.s4 = r8
            r1.s0 = r9
            r1.s1 = r10
            r1.l5 = r11
            r0 = 0
        L17:
            r1.<init>(r0)
            return
        L1b:
            r1 = r2
            r1.s2 = r3
            r1.s3 = r4
            r1.j7 = r5
            r1.i6 = r7
            r1.s1 = r8
            r1.s4 = r9
            r1.s0 = r10
            r1.l5 = r11
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S5101100_47.<init>(java.lang.String, java.lang.String, long, int, java.lang.String, java.lang.String, java.lang.String, com.tt.miniapp.report.preload.PreloadTimelineProviderImpl, int):void");
    }
}
