package com.bytedance.helios.sdk.appops;

import X.C025Z;
import X.C1246840iRT;
import X.C1247110iRu;
import X.C1247580iSf;
import X.C1247720iSt;
import X.C1247770iSy;
import X.C1247950iTG;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class AppOpsHandler {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(int i, int i2, String str, Throwable th) {
        String name;
        if (i != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appOps apiType=");
            sb.append(i2);
            sb.append(" async -> ");
            sb.append(str);
            sb.append(" calledTime=");
            sb.append(System.currentTimeMillis());
            C1247770iSy.LJFF("Helios-Log-AppOps", StringBuilderCache.release(sb), null);
            return;
        }
        String strRelease = "unknown-api";
        if (th != null) {
            Package r0 = HeliosEnvImpl.class.getPackage();
            if (r0 == null || (name = r0.getName()) == null) {
                name = "com.bytedance.helios.sdk";
            }
            StackTraceElement[] stackTrace = th.getStackTrace();
            Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
            for (StackTraceElement it : ArraysKt___ArraysKt.toMutableList(stackTrace)) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                String className = it.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className, "it.className");
                if (!StringsKt__StringsKt.isBlank(className)) {
                    String className2 = it.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className2, "it.className");
                    if (StringsKt__StringsJVMKt.startsWith$default(className2, name, false, 2, null)) {
                        continue;
                    } else {
                        String className3 = it.getClassName();
                        Intrinsics.checkExpressionValueIsNotNull(className3, "it.className");
                        if (StringsKt__StringsJVMKt.startsWith$default(className3, "java.", false, 2, null)) {
                            continue;
                        } else {
                            String className4 = it.getClassName();
                            Intrinsics.checkExpressionValueIsNotNull(className4, "it.className");
                            if (StringsKt__StringsJVMKt.startsWith$default(className4, "kotlin.", false, 2, null)) {
                                continue;
                            } else {
                                String className5 = it.getClassName();
                                Intrinsics.checkExpressionValueIsNotNull(className5, "it.className");
                                if (!StringsKt__StringsJVMKt.startsWith$default(className5, "android.", false, 2, null)) {
                                    String className6 = it.getClassName();
                                    Intrinsics.checkExpressionValueIsNotNull(className6, "it.className");
                                    if (!StringsKt__StringsJVMKt.startsWith$default(className6, "com.android.", false, 2, null)) {
                                        break;
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(it.getClassName());
                                sb2.append(".");
                                sb2.append(it.getMethodName());
                                strRelease = StringBuilderCache.release(sb2);
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("appOps api=");
        sb3.append(strRelease);
        sb3.append(" apiType=");
        sb3.append(i2);
        sb3.append(" op=");
        sb3.append(str);
        sb3.append(" calledTime=");
        sb3.append(System.currentTimeMillis());
        C1247770iSy.LJFF("Helios-Log-AppOps", StringBuilderCache.release(sb3), null);
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        if (!heliosEnvImpl.LJIIL.LJIJI().contains(str)) {
            return;
        }
        HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
        if (heliosEnvImpl2.LJIIL.LJIIIIZZ()) {
            C1246840iRT.LJ.getClass();
            if (C1246840iRT.LIZ.containsKey(strRelease)) {
                return;
            }
        }
        if (LIZ.add(strRelease)) {
            C1247720iSt c1247720iStLIZLLL = C1247720iSt.LIZLLL("helios_appops_api_count");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb4.append(str);
            c1247720iStLIZLLL.LIZ(StringBuilderCache.release(sb4), "appops_api_name");
            C1247580iSf.LIZIZ(c1247720iStLIZLLL);
        }
        PrivacyEventLegacy privacyEventLegacyLIZ = C1247110iRu.LIZ("appops");
        C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
        Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
        boolean zLJFF = c1247950iTG.LJFF();
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("AppOpsException_");
        sb5.append("OnNoted");
        privacyEventLegacyLIZ.f7556X = StringBuilderCache.release(sb5);
        privacyEventLegacyLIZ.M = str;
        privacyEventLegacyLIZ.Q = !zLJFF;
        privacyEventLegacyLIZ.N = th;
        privacyEventLegacyLIZ.L = strRelease;
        privacyEventLegacyLIZ.U = System.currentTimeMillis();
        privacyEventLegacyLIZ.L0 = 7;
        privacyEventLegacyLIZ.f7555O = C025Z.LIZ(privacyEventLegacyLIZ.L, th);
        C1247580iSf.LIZIZ(privacyEventLegacyLIZ);
    }
}
