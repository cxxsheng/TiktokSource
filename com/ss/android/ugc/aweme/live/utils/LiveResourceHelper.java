package com.ss.android.ugc.aweme.live.utils;

import X.C921750Zz8;
import com.bytedance.android.livesdkapi.service.ILiveResourceService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public final class LiveResourceHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(151));
    public static ILiveResourceService LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0021 A[PHI: r0
      0x0021: PHI (r0v13 com.bytedance.android.livesdkapi.service.ILiveResourceService) = 
      (r0v1 com.bytedance.android.livesdkapi.service.ILiveResourceService)
      (r0v5 com.bytedance.android.livesdkapi.service.ILiveResourceService)
     binds: [B:3:0x000a, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.bytedance.android.livesdkapi.util.LiveResourceModel r7) throws org.json.JSONException {
        /*
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.livesdkapi.service.ILiveResourceService r0 = com.ss.android.ugc.aweme.live.utils.LiveResourceHelper.LIZIZ
            java.lang.String r5 = "LiveResourceHelper"
            r6 = 0
            if (r0 != 0) goto L21
            java.lang.String r0 = "com.bytedance.android.livesdk.utils.LiveSdkResource"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L30
            java.lang.Class[] r0 = new java.lang.Class[r6]     // Catch: java.lang.Exception -> L30
            java.lang.reflect.Constructor r1 = r1.getConstructor(r0)     // Catch: java.lang.Exception -> L30
            java.lang.Object[] r0 = new java.lang.Object[r6]     // Catch: java.lang.Exception -> L30
            java.lang.Object r0 = r1.newInstance(r0)     // Catch: java.lang.Exception -> L30
            com.bytedance.android.livesdkapi.service.ILiveResourceService r0 = (com.bytedance.android.livesdkapi.service.ILiveResourceService) r0     // Catch: java.lang.Exception -> L30
            goto L45
        L21:
            int r2 = r0.getResourceId(r7)
            if (r2 == 0) goto L4a
            r1 = 1
            java.lang.String r0 = r7.name()
            LIZIZ(r1, r0)
            return r2
        L30:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.ut.liv488"
            java.lang.String r0 = "gser"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = r4.toString()
            r0 = 6
            X.C1EWD.LIZJ(r0, r5, r1)
            r0 = 0
        L45:
            com.ss.android.ugc.aweme.live.utils.LiveResourceHelper.LIZIZ = r0
            if (r0 != 0) goto L21
            r2 = 0
        L4a:
            java.lang.String r0 = r7.name()
            LIZIZ(r6, r0)
            r1 = 3
            java.lang.String r0 = "resId == 0"
            X.C1EWD.LIZJ(r1, r5, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.utils.LiveResourceHelper.LIZ(com.bytedance.android.livesdkapi.util.LiveResourceModel):int");
    }

    public static void LIZIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("name", str);
        C921750Zz8.LIZ("ttlive_live_resource_helper_monitor", jSONObject, null, null);
    }
}
