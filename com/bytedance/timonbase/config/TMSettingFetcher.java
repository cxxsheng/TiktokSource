package com.bytedance.timonbase.config;

import X.C1243200iLb;
import X.C1243430iLy;
import X.C1243440iLz;
import X.C1243720iMR;
import X.InterfaceC832770Weu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.cache.TMCacheService;
import com.bytedance.timonbase.network.TMNetworkService;
import com.bytedance.timonbase.report.TMMetric;
import com.google.gson.JsonObject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* loaded from: classes21.dex */
public final class TMSettingFetcher implements Function1<String, JsonObject> {
    public static Lambda d = AFLambdaS325S0000000_27.get$arr$(356);
    public final AtomicBoolean a = new AtomicBoolean(false);
    public C1243440iLz b;
    public final Function0<Unit> c;

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(String str) {
        return LIZIZ(str, false);
    }

    public TMSettingFetcher(Function0<Unit> function0) {
        this.c = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(int i) throws JSONException, InterruptedException {
        boolean z;
        if (i >= 3) {
            C1243720iMR.LIZJ("TMSettingFetcher", "exceeded the max number of retry, exit");
            return false;
        }
        try {
            C1243200iLb c1243200iLbLIZ = TMNetworkService.LIZ();
            String strLIZIZ = null;
            C1243430iLy c1243430iLy = null;
            C1243430iLy c1243430iLy2 = null;
            if (c1243200iLbLIZ != null && c1243200iLbLIZ.LIZLLL()) {
                C1243440iLz c1243440iLzLIZ = (C1243440iLz) c1243200iLbLIZ.LIZ();
                if (c1243440iLzLIZ == null) {
                    c1243440iLzLIZ = new C1243440iLz(new C1243430iLy("", "", "", ""), null);
                }
                C1243440iLz c1243440iLzLIZ2 = TMCacheService.LIZ();
                if (c1243440iLzLIZ2 != null) {
                    if (c1243440iLzLIZ.LIZIZ().LJ().length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        c1243440iLzLIZ = C1243440iLz.LIZ(c1243440iLzLIZ, C1243430iLy.LIZ(c1243440iLzLIZ.LIZIZ(), c1243440iLzLIZ2.LIZIZ().LJ(), null, null, null, 14), 2);
                    }
                    if (c1243440iLzLIZ.LIZIZ().LIZJ().length() == 0) {
                        c1243430iLy = null;
                        c1243440iLzLIZ = C1243440iLz.LIZ(c1243440iLzLIZ, C1243430iLy.LIZ(c1243440iLzLIZ.LIZIZ(), null, c1243440iLzLIZ2.LIZIZ().LIZJ(), null, null, 13), 2);
                    }
                    C1243430iLy c1243430iLy3 = c1243430iLy;
                    if (c1243440iLzLIZ.LIZIZ().LIZLLL().length() == 0) {
                        String str = c1243430iLy;
                        String str2 = c1243430iLy;
                        c1243440iLzLIZ = C1243440iLz.LIZ(c1243440iLzLIZ, C1243430iLy.LIZ(c1243440iLzLIZ.LIZIZ(), str, str2, c1243440iLzLIZ2.LIZIZ().LIZLLL(), str2, 11), 2);
                        c1243430iLy3 = str2;
                    }
                    c1243430iLy2 = c1243430iLy3;
                    if (c1243440iLzLIZ.LIZIZ().LJFF().length() == 0) {
                        String str3 = c1243430iLy3;
                        String str4 = c1243430iLy3;
                        c1243440iLzLIZ = C1243440iLz.LIZ(c1243440iLzLIZ, C1243430iLy.LIZ(c1243440iLzLIZ.LIZIZ(), str3, str4, str4, c1243440iLzLIZ2.LIZIZ().LJFF(), 7), 2);
                        c1243430iLy2 = str4;
                    }
                }
                InterfaceC832770Weu interfaceC832770WeuLIZIZ = TMCacheService.LIZIZ();
                String json = GsonProtectorUtils.toJson(TMInjection.LIZ(), C1243440iLz.LIZ(c1243440iLzLIZ, c1243430iLy2, 1));
                Intrinsics.checkExpressionValueIsNotNull(json, "TMInjection.gson.toJson(…y(validMark = validMark))");
                interfaceC832770WeuLIZIZ.putString("item_config", json);
                TMMetric.LIZJ(i, "", true);
                return true;
            }
            if (c1243200iLbLIZ != null) {
                strLIZIZ = c1243200iLbLIZ.LIZIZ();
            }
            throw new IllegalStateException(strLIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.con1.TMSettingFetcher", "fetchConfig", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch config failed[");
            sb.append(i);
            sb.append(']');
            C1243720iMR.LIZLLL("TMSettingFetcher", StringBuilderCache.release(sb), e);
            TMMetric.LIZJ(i, e.getMessage(), false);
            Thread.sleep(5000L);
            return LIZ(i + 1);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0016 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x000d, B:9:0x0011, B:11:0x0016, B:13:0x001e, B:14:0x0033, B:16:0x003b, B:17:0x0050, B:19:0x0058, B:20:0x006d, B:22:0x0075), top: B:35:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x000d, B:9:0x0011, B:11:0x0016, B:13:0x001e, B:14:0x0033, B:16:0x003b, B:17:0x0050, B:19:0x0058, B:20:0x006d, B:22:0x0075), top: B:35:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050 A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x000d, B:9:0x0011, B:11:0x0016, B:13:0x001e, B:14:0x0033, B:16:0x003b, B:17:0x0050, B:19:0x0058, B:20:0x006d, B:22:0x0075), top: B:35:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d A[Catch: Exception -> 0x008b, TryCatch #0 {Exception -> 0x008b, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x000d, B:9:0x0011, B:11:0x0016, B:13:0x001e, B:14:0x0033, B:16:0x003b, B:17:0x0050, B:19:0x0058, B:20:0x006d, B:22:0x0075), top: B:35:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject LIZIZ(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            r5 = 0
            X.0iLz r1 = r6.b     // Catch: java.lang.Exception -> L8b
            if (r1 != 0) goto Ld
            X.0iLz r1 = com.bytedance.timonbase.cache.TMCacheService.LIZ()     // Catch: java.lang.Exception -> L8b
            if (r1 == 0) goto La4
            r6.b = r1     // Catch: java.lang.Exception -> L8b
        Ld:
            int r0 = r7.hashCode()     // Catch: java.lang.Exception -> L8b
            switch(r0) {
                case -2145585032: goto L6d;
                case -942791662: goto L50;
                case -827436022: goto L33;
                case 1459131507: goto L16;
                default: goto L14;
            }     // Catch: java.lang.Exception -> L8b
        L14:
            goto La4
        L16:
            java.lang.String r0 = "sensitive_path_config"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto La4
            com.google.gson.Gson r2 = com.bytedance.timonbase.TMInjection.LIZ()     // Catch: java.lang.Exception -> L8b
            X.0iLy r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = r0.LIZLLL()     // Catch: java.lang.Exception -> L8b
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L8b
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Exception -> L8b
            goto L89
        L33:
            java.lang.String r0 = "timon_config"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto La4
            com.google.gson.Gson r2 = com.bytedance.timonbase.TMInjection.LIZ()     // Catch: java.lang.Exception -> L8b
            X.0iLy r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = r0.LJ()     // Catch: java.lang.Exception -> L8b
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L8b
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Exception -> L8b
            goto L89
        L50:
            java.lang.String r0 = "timon_encryption_list"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto La4
            com.google.gson.Gson r2 = com.bytedance.timonbase.TMInjection.LIZ()     // Catch: java.lang.Exception -> L8b
            X.0iLy r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = r0.LJFF()     // Catch: java.lang.Exception -> L8b
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L8b
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Exception -> L8b
            goto L89
        L6d:
            java.lang.String r0 = "rule_engine_strategy_sets_v2"
            boolean r0 = r7.equals(r0)     // Catch: java.lang.Exception -> L8b
            if (r0 == 0) goto La4
            com.google.gson.Gson r2 = com.bytedance.timonbase.TMInjection.LIZ()     // Catch: java.lang.Exception -> L8b
            X.0iLy r0 = r1.LIZIZ()     // Catch: java.lang.Exception -> L8b
            java.lang.String r1 = r0.LIZJ()     // Catch: java.lang.Exception -> L8b
            java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L8b
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Exception -> L8b
        L89:
            r5 = r0
            goto La4
        L8b:
            r4 = move-exception
            java.lang.String r3 = "c.b.timonbase.con1.TMSettingFetcher"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.timon.foundation.interfaces.IExceptionMonitor r2 = X.C1243490iM4.LIZIZ()
            java.lang.String r1 = "Load localConfig FAILED"
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r2.monitorThrowable(r4, r1, r0)
        La4:
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.a
            boolean r0 = r0.get()
            if (r0 != 0) goto Lbb
            if (r8 == 0) goto Lbb
            kotlin.jvm.internal.ALambdaS858S0100000_27 r2 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r0 = 124(0x7c, float:1.74E-43)
            r2.<init>(r6, r0)
            boolean r0 = com.bytedance.timonbase.TMEnv.LJIJI
            if (r0 == 0) goto Lbc
            com.bytedance.timonbase.config.TMSettingFetcher.d = r2
        Lbb:
            return r5
        Lbc:
            kotlin.Lazy r0 = com.bytedance.timonbase.utils.TMThreadUtils.LIZ
            kotlin.jvm.internal.ALambdaS858S0100000_27 r1 = new kotlin.jvm.internal.ALambdaS858S0100000_27
            r0 = 122(0x7a, float:1.71E-43)
            r1.<init>(r2, r0)
            com.bytedance.timonbase.utils.TMThreadUtils.LIZ(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timonbase.config.TMSettingFetcher.LIZIZ(java.lang.String, boolean):com.google.gson.JsonObject");
    }
}
