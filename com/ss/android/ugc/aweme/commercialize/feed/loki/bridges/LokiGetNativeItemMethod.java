package com.ss.android.ugc.aweme.commercialize.feed.loki.bridges;

import X.AbstractC1569050qpA;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public final class LokiGetNativeItemMethod extends AbstractC1569050qpA {
    public static final Lazy<Keva> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(421));
    public final String LIZIZ = "getNativeItem";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    public static Object LJ(Object obj, String str, String str2) {
        String str3;
        String str4 = "";
        if (str2 == null) {
            return "";
        }
        Keva repo = Keva.getRepo(str);
        if (obj instanceof Long) {
            return Long.valueOf(repo.getLong(str2, ((Number) obj).longValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(repo.getInt(str2, ((Number) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(repo.getBoolean(str2, ((Boolean) obj).booleanValue()));
        }
        if ((obj instanceof String) && (str3 = (String) obj) != null) {
            str4 = str3;
        }
        return repo.getString(str2, str4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
    
        if (r1 != null) goto L9;
     */
    @Override // X.InterfaceC1519340pWz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC21510018zv r7, org.json.JSONObject r8, X.InterfaceC1565110qio r9) {
        /*
            r6 = this;
            java.lang.String r0 = "component"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = -1
            java.lang.String r0 = "repo_name"
            java.lang.String r3 = r8.optString(r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "default_value"
            java.lang.Object r1 = r8.opt(r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "key"
            java.lang.String r2 = r8.optString(r0)     // Catch: java.lang.Exception -> L55
            if (r3 == 0) goto L34
            int r0 = r3.length()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L34
            java.lang.Object r1 = LJ(r1, r3, r2)     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L4f
        L30:
            r9.onSuccess(r1)     // Catch: java.lang.Exception -> L55
            goto L4e
        L34:
            kotlin.Lazy<com.bytedance.keva.Keva> r0 = com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiGetNativeItemMethod.LIZJ     // Catch: java.lang.Exception -> L55
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L55
            com.bytedance.keva.Keva r1 = (com.bytedance.keva.Keva) r1     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = ""
            java.lang.String r1 = r1.getString(r2, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L55
            int r0 = r1.length()     // Catch: java.lang.Exception -> L55
            if (r0 <= 0) goto L4f
            goto L30
        L4e:
            return
        L4f:
            java.lang.String r0 = "value is null"
            r9.onFailed(r5, r0)     // Catch: java.lang.Exception -> L55
            return
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.f.lok.bri.lok15"
            java.lang.String r2 = "h"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            r9.onFailed(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiGetNativeItemMethod.LIZIZ(X.18zv, org.json.JSONObject, X.0qio):void");
    }
}
