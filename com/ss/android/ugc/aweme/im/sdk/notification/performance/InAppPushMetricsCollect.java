package com.ss.android.ugc.aweme.im.sdk.notification.performance;

import X.C1257210iiC;
import X.C1355370lGW;
import Y.AConsumerS131S0100000_44;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InAppPushMetricsCollect {
    public static final C1355370lGW LIZ;
    public static final C1355370lGW LIZIZ;

    static {
        C1355370lGW c1355370lGW = new C1355370lGW();
        LIZ = c1355370lGW;
        C1355370lGW c1355370lGW2 = new C1355370lGW();
        LIZIZ = c1355370lGW2;
        long j = C1257210iiC.LIZIZ;
        c1355370lGW.LIZ(j, "duration_total_time");
        c1355370lGW.LIZ(j, "duration_module_load");
        c1355370lGW2.LIZ(j, "duration_total_time");
        c1355370lGW2.LIZ(j, "duration_module_load");
    }

    public static void LIZIZ(Exception error) {
        Intrinsics.checkNotNullParameter(error, "error");
        Observable.just(error).observeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS385S0000000_27.get$arr$(73), 54), new AConsumerS131S0100000_44((Function1) AFLambdaS356S0000000_4.get$arr$(388), 54));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r10) {
        /*
            r0 = 5
            if (r10 != r0) goto L8
            X.0lGW r4 = com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect.LIZ
        L5:
            if (r4 != 0) goto Lb
            return
        L8:
            X.0lGW r4 = com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect.LIZIZ
            goto L5
        Lb:
            java.lang.String r0 = "duration_total_time"
            X.C1355370lGW.LIZJ(r4, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r0 = 1
            if (r10 == r0) goto L46
            switch(r10) {
                case 5: goto L46;
                case 6: goto L43;
                case 7: goto L43;
                case 8: goto L43;
                case 9: goto L43;
                case 10: goto L43;
                default: goto L1b;
            }
        L1b:
            java.lang.String r1 = java.lang.String.valueOf(r10)
        L1f:
            java.lang.String r0 = "sub_module"
            r3.put(r0, r1)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.util.Iterator r2 = r3.keys()
            if (r2 == 0) goto L49
        L2f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r3.opt(r1)
            r5.putOpt(r1, r0)
            goto L2f
        L43:
            java.lang.String r1 = "notice"
            goto L1f
        L46:
            java.lang.String r1 = "msg"
            goto L1f
        L49:
            java.util.Map<java.lang.String, java.lang.Long> r0 = r4.LIZLLL
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L55:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            r5.put(r2, r0)
            goto L55
        L75:
            java.lang.String r4 = r4.LIZ
            java.lang.String r6 = "com.ss.android.ugc.aweme.im.sdk.notification.performance.CommonMetricReport"
            java.lang.String r7 = "com.ss.android.ugc.aweme.im.sdk.notification.performance.CommonMetricReport"
            java.lang.String r8 = "report"
            java.lang.String r9 = "(Lorg/json/JSONObject;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.performance.InAppPushMetricsCollect.LIZ(int):void");
    }
}
