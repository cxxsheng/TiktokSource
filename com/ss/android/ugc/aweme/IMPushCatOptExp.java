package com.ss.android.ugc.aweme;

import X.C709802j7;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_outside_push_cut_opt_exp")
/* loaded from: classes.dex */
public final class IMPushCatOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMPushCatOptExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.IMPushCatOptExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int i = 0;
            if (C709802j7.LIZIZ()) {
                try {
                    i = Keva.getRepo("ab_repo_cold_boot").getInt("im_outside_push_cut_opt_exp_cache_key", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.IMPushCatOptExp$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            return Integer.valueOf(i);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((IMPushCatOptExp$IS_OPEN$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.IMPushCatOptExp$IS_OPEN$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = IMPushCatOptExp.LIZ;
            boolean z = true;
            if (((Number) IMPushCatOptExp.LIZ.getValue()).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[Catch: Exception -> 0x0049, TryCatch #0 {Exception -> 0x0049, blocks: (B:15:0x0039, B:16:0x003d, B:14:0x002c, B:13:0x0027, B:5:0x000e, B:7:0x0016, B:9:0x001c), top: B:21:0x000e, inners: #1 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ() {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "c.s.a.u.aw.IMPushCatOptExp"
            boolean r0 = X.C709802j7.LIZIZ()
            if (r0 == 0) goto L53
            java.lang.String r7 = "im_outside_push_cut_opt_exp"
            X.02EM r0 = X.C02EM.LJ     // Catch: java.lang.Exception -> L26
            com.google.gson.JsonObject r0 = r0.LIZJ()     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L2c
            com.google.gson.JsonObject r1 = r0.getAsJsonObject(r7)     // Catch: java.lang.Exception -> L26
            if (r1 == 0) goto L2c
            java.lang.String r0 = "val"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L2c
            goto L39
        L26:
            r1 = move-exception
            java.lang.String r0 = "gpre10expva"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r5, r6)     // Catch: java.lang.Exception -> L49
        L2c:
            com.bytedance.ies.abmock.ABManager r3 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L49
            r2 = 0
            r1 = 1
            r0 = 31744(0x7c00, float:4.4483E-41)
            int r2 = r3.getIntValue(r1, r7, r0, r2)     // Catch: java.lang.Exception -> L49
            goto L3d
        L39:
            int r2 = r0.getAsInt()     // Catch: java.lang.Exception -> L49
        L3d:
            java.lang.String r0 = "ab_repo_cold_boot"
            com.bytedance.keva.Keva r1 = com.bytedance.keva.Keva.getRepo(r0)     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = "im_outside_push_cut_opt_exp_cache_key"
            r1.storeInt(r0, r2)     // Catch: java.lang.Exception -> L49
            return
        L49:
            r1 = move-exception
            java.lang.String r0 = "u"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.IMPushCatOptExp.LIZ():void");
    }
}
