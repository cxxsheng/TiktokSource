package com.ss.android.ugc.aweme.commercialize.ab;

import X.C20034613Kj;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("feed_ad_component_show_direct_ab")
/* loaded from: classes36.dex */
public final class AdComponentDirectShowExperiment {

    @Group(isDefault = true, value = "不立即显示")
    public static final C20034613Kj LIZ = new C20034613Kj();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(419));

    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(X.C146D r16, boolean r17) {
        /*
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment.LIZIZ
            java.lang.Object r0 = r1.getValue()
            X.13Kj r0 = (X.C20034613Kj) r0
            r5 = 1
            r15 = 0
            if (r0 == 0) goto Ld5
            boolean r0 = r0.LIZJ()
            if (r0 != r5) goto Ld5
            java.lang.Object r0 = r1.getValue()
            X.13Kj r0 = (X.C20034613Kj) r0
            if (r0 == 0) goto Ld4
            double r13 = r0.LIZ()
            java.lang.Object r0 = r1.getValue()
            X.13Kj r0 = (X.C20034613Kj) r0
            if (r0 == 0) goto Ld4
            double r11 = r0.LIZIZ()
            r9 = 0
            int r0 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r0 > 0) goto L35
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 > 0) goto L35
            return r15
        L35:
            r0 = r17
            r1 = r16
            boolean r0 = X.C951820ald.LIZ(r1, r0)
            if (r0 == 0) goto L40
            return r15
        L40:
            r0 = 0
            if (r1 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAweme()
        L47:
            double r7 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJIJJLI(r0)
            if (r1 == 0) goto L99
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r1.getAweme()
            if (r6 == 0) goto L99
            org.json.JSONObject r0 = r6.itemPitayaParamJson     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = "cvr"
            if (r0 == 0) goto L5e
            double r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getDouble(r0, r3)     // Catch: java.lang.Exception -> L9c
            goto Lbf
        L5e:
            com.google.gson.JsonParser r2 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L9c
            r2.<init>()     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = r6.itemPitayaParam     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L69
            java.lang.String r0 = ""
        L69:
            com.google.gson.JsonElement r1 = r2.parse(r0)     // Catch: java.lang.Exception -> L9c
            if (r1 == 0) goto Lbd
            boolean r0 = r1.isJsonObject()     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L88
            boolean r0 = r1.isJsonNull()     // Catch: java.lang.Exception -> L9c
            if (r0 != 0) goto L88
            java.lang.String r0 = r1.getAsString()     // Catch: java.lang.Exception -> L9c
            com.google.gson.JsonElement r1 = r2.parse(r0)     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L9c
        L88:
            com.google.gson.JsonObject r0 = r1.getAsJsonObject()     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto Lbd
            com.google.gson.JsonElement r0 = r0.get(r3)     // Catch: java.lang.Exception -> L9c
            if (r0 == 0) goto Lbd
            double r1 = r0.getAsDouble()     // Catch: java.lang.Exception -> L9c
            goto Lbf
        L99:
            r1 = -4611686018427387904(0xc000000000000000, double:-2.0)
            goto Lbf
        L9c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.com1.ut.com18"
            java.lang.String r0 = "getECVR"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = r6.itemPitayaParam
            java.lang.String r1 = "item_pitaya_param"
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "null"
            r2.put(r1, r0)
        Lb8:
            java.lang.String r0 = "getAdEcvrError"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r4, r0, r2)
        Lbd:
            r1 = -4616189618054758400(0xbff0000000000000, double:-1.0)
        Lbf:
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 < 0) goto Ld4
            int r0 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r0 < 0) goto Ld4
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r0 < 0) goto Ld4
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 < 0) goto Ld4
            return r5
        Ld0:
            r2.put(r1, r0)
            goto Lb8
        Ld4:
            return r15
        Ld5:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment.LIZ(X.146D, boolean):boolean");
    }
}
