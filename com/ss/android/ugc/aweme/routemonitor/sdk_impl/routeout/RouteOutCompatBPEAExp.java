package com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("route_out_control_compat_bpea_ab")
/* loaded from: classes.dex */
public final class RouteOutCompatBPEAExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((RouteOutCompatBPEAExp$startThirdActivityHookImplByBpea$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutCompatBPEAExp$startThirdActivityHookImplByBpea$2
        /* JADX WARN: Removed duplicated region for block: B:11:0x004b  */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r8 = this;
                int r1 = android.os.Build.VERSION.SDK_INT
                r0 = 28
                r7 = 1
                if (r1 != r0) goto L4d
                r2 = 1
            L8:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "open() called, isAndroidP = "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r0 = r1.toString()
                r6 = 4
                java.lang.String r5 = "RouteOutCompatBPEAExp"
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r6, r5, r0)
                if (r2 != 0) goto L4b
                java.lang.String r0 = "ab_repo_cold_boot"
                X.01Uv r4 = X.C385001Uv.LJ(r0)
                int r3 = com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutCompatBPEAExp.LIZIZ
                java.lang.String r2 = "ExpGroup1"
                java.lang.String r1 = "route_out_control_compat_bpea_ab"
                java.lang.String r0 = "com/ss/android/ugc/aweme/routemonitor/sdk_impl/routeout/RouteOutCompatBPEAExp"
                int r2 = r4.LIZJ(r3, r1, r0, r2)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "open() called, RouteOutCompatBPEAExp value = "
                r1.<init>(r0)
                r1.append(r2)
                java.lang.String r0 = r1.toString()
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r6, r5, r0)
                if (r2 != r3) goto L4b
            L46:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                return r0
            L4b:
                r7 = 0
                goto L46
            L4d:
                r2 = 0
                goto L8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.routemonitor.sdk_impl.routeout.RouteOutCompatBPEAExp$startThirdActivityHookImplByBpea$2.invoke():java.lang.Object");
        }
    });

    @Group(isDefault = true, value = "兼容，使用 bpea 实现 hook")
    public static final int LIZIZ = 1;
}
