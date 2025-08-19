package com.bytedance.locallife.aweme.groupon.basic.utils.log;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(43));

    public static void LIZJ(GrouponTag moduleTag, String msg) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        String tag = moduleTag.getTag();
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            CrashlyticsWrapper.log(5, tag, msg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r6, java.util.Map r7) {
        /*
            r1 = 0
            if (r7 == 0) goto Ld
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Ld
            r0 = 0
        La:
            if (r0 == 0) goto Lf
            return r6
        Ld:
            r0 = 1
            goto La
        Lf:
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r5.<init>(r6)
            if (r7 == 0) goto L1c
            boolean r0 = r7.isEmpty()     // Catch: org.json.JSONException -> L31
            if (r0 == 0) goto L1d
        L1c:
            r1 = 1
        L1d:
            if (r1 != 0) goto L44
            java.lang.String r0 = "->"
            r5.append(r0)     // Catch: org.json.JSONException -> L31
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L31
            r0.<init>(r7)     // Catch: org.json.JSONException -> L31
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: org.json.JSONException -> L31
            r5.append(r0)     // Catch: org.json.JSONException -> L31
            goto L44
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.aw.groupon.bas1.ut.log.GrouponLog"
            java.lang.String r2 = "forme"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag r1 = com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag.ERROR
            java.lang.String r0 = "KotlinJavaInvokeExceptionRule"
            LIZ(r1, r0, r4)
        L44:
            java.lang.String r1 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog.LIZIZ(java.lang.String, java.util.Map):java.lang.String");
    }

    public static void LIZ(GrouponTag moduleTag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        String tag = moduleTag.getTag();
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(": ");
            sb.append(Log.getStackTraceString(t2));
            CrashlyticsWrapper.log(6, tag, StringBuilderCache.release(sb));
        }
    }
}
