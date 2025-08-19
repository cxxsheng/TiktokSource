package com.ss.android.ugc.aweme.ad.container.business;

import X.C1512440pLr;
import X.C1548480qHz;
import X.C1549650qJs;
import X.C1550180qKj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.business.Business;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdWebStatRifleBusiness extends Business {
    public final C1549650qJs LIZIZ;
    public boolean LIZJ;

    static {
        new ConcurrentHashMap();
    }

    public final long LIZIZ() {
        C1512440pLr c1512440pLrLJ;
        Long value;
        C1548480qHz extraParams = this.LIZ.getExtraParams();
        if (extraParams != null && (c1512440pLrLJ = extraParams.LJ()) != null && (value = c1512440pLrLJ.getValue()) != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final String LIZLLL() {
        String value;
        ISchemaData schemaData = this.LIZ.getSchemaData();
        if (schemaData == null || (value = new StringParam(schemaData, "second_page_preload_channel_name", "").getValue()) == null) {
            return "";
        }
        return value;
    }

    public final JSONObject LIZJ() throws JSONException {
        String value;
        StringParam stringParamLJIIL;
        JSONObject jSONObject = new JSONObject();
        try {
            C1548480qHz extraParams = this.LIZ.getExtraParams();
            if (extraParams != null && (stringParamLJIIL = extraParams.LJIIL()) != null) {
                value = stringParamLJIIL.getValue();
            } else {
                value = null;
            }
            jSONObject.put("log_extra", value);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bu.adw2", "gjob", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZ() throws org.json.JSONException {
        /*
            r7 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r6 = "is_web_url"
            X.0qJr r0 = r7.LIZ     // Catch: org.json.JSONException -> L9f
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r0.getKitModel()     // Catch: org.json.JSONException -> L9f
            boolean r0 = r1 instanceof X.C1545410qD2     // Catch: org.json.JSONException -> L9f
            r3 = 0
            if (r0 == 0) goto L15
            X.0q9n r1 = (X.C1543400q9n) r1     // Catch: org.json.JSONException -> L9f
            goto L16
        L15:
            r1 = r3
        L16:
            java.lang.String r4 = "useWebUrl"
            r2 = 0
            if (r1 == 0) goto L1c
            goto L1e
        L1c:
            r0 = 0
            goto L31
        L1e:
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r0 = r1.LJJIII     // Catch: org.json.JSONException -> L9f
            if (r0 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: org.json.JSONException -> L9f
        L25:
            java.lang.Object r0 = r0.getValue()     // Catch: org.json.JSONException -> L9f
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: org.json.JSONException -> L9f
            if (r0 == 0) goto L1c
            int r0 = r0.intValue()     // Catch: org.json.JSONException -> L9f
        L31:
            r5.put(r6, r0)     // Catch: org.json.JSONException -> L9f
            java.lang.String r0 = r7.LIZLLL()     // Catch: org.json.JSONException -> L9f
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L9f
            if (r0 != 0) goto L8f
            X.0qJr r0 = r7.LIZ     // Catch: org.json.JSONException -> L9f
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r0.getKitModel()     // Catch: org.json.JSONException -> L9f
            boolean r0 = r1 instanceof X.C1545410qD2     // Catch: org.json.JSONException -> L9f
            if (r0 == 0) goto L4b
            X.0q9n r1 = (X.C1543400q9n) r1     // Catch: org.json.JSONException -> L9f
            goto L4c
        L4b:
            r1 = r3
        L4c:
            if (r1 == 0) goto L61
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r0 = r1.LJJIII     // Catch: org.json.JSONException -> L9f
            if (r0 != 0) goto L55
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)     // Catch: org.json.JSONException -> L9f
        L55:
            java.lang.Object r0 = r0.getValue()     // Catch: org.json.JSONException -> L9f
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: org.json.JSONException -> L9f
            if (r0 == 0) goto L61
            int r2 = r0.intValue()     // Catch: org.json.JSONException -> L9f
        L61:
            r0 = 1
            if (r2 != r0) goto L8f
            java.lang.String r1 = "channel_name"
            java.lang.String r0 = r7.LIZLLL()     // Catch: org.json.JSONException -> L9f
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L9f
            java.lang.String r2 = "landing_type"
            com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService r0 = com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider.LIZ()     // Catch: org.json.JSONException -> L9f
            if (r0 == 0) goto L9b
            X.0qDQ r0 = r0.getDepend()     // Catch: org.json.JSONException -> L9f
            if (r0 == 0) goto L9b
            X.0qDN r1 = new X.0qDN     // Catch: org.json.JSONException -> L9f
            r1.<init>()     // Catch: org.json.JSONException -> L9f
            java.lang.String r0 = r7.LIZLLL()     // Catch: org.json.JSONException -> L9f
            int r0 = r1.LIZJ(r0)     // Catch: org.json.JSONException -> L9f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: org.json.JSONException -> L9f
        L8c:
            r5.put(r2, r0)     // Catch: org.json.JSONException -> L9f
        L8f:
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: org.json.JSONException -> L9f
            if (r0 != 0) goto L9e
            java.lang.String r0 = "fail_reason"
            r5.put(r0, r3)     // Catch: org.json.JSONException -> L9f
            goto L9d
        L9b:
            r0 = r3
            goto L8c
        L9d:
            return r5
        L9e:
            return r5
        L9f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ad.con.bu.adw2"
            java.lang.String r2 = "gadex"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.business.AdWebStatRifleBusiness.LIZ():org.json.JSONObject");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdWebStatRifleBusiness(C1550180qKj rifleBusiness) {
        super(rifleBusiness);
        Intrinsics.checkNotNullParameter(rifleBusiness, "rifleBusiness");
        this.LIZIZ = new C1549650qJs();
    }
}
