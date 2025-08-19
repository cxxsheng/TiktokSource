package com.bytedance.sdk.account.monitor;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public final class MonitorProcessor {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final MonitorProcessor LIZLLL;

    public static IAccountSdkMonitorService LIZ() {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (IAccountSdkMonitorService) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonitorProcessor.class), "commonParamsService", "getCommonParamsService()Lcom/bytedance/sdk/account/monitor/IAccountSdkMonitorService;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonitorProcessor.class), "debugMode", "getDebugMode()Z");
        Reflection.property1(propertyReference1Impl2);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        LIZLLL = new MonitorProcessor();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(74));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(75));
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01cc A[PHI: r16
      0x01cc: PHI (r16v4 boolean) = (r16v0 boolean), (r16v0 boolean), (r16v6 boolean) binds: [B:28:0x00b0, B:50:0x018b, B:62:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0206 A[PHI: r16
      0x0206: PHI (r16v5 boolean) = (r16v0 boolean), (r16v6 boolean) binds: [B:50:0x018b, B:62:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r23, com.bytedance.sdk.account.monitor.IAccountSdkMonitorService r24, kotlin.jvm.functions.Function0 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1075
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.account.monitor.MonitorProcessor.LIZIZ(java.lang.String, com.bytedance.sdk.account.monitor.IAccountSdkMonitorService, kotlin.jvm.functions.Function0):boolean");
    }
}
