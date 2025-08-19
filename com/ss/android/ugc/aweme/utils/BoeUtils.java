package com.ss.android.ugc.aweme.utils;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayDepend;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayDependImpl;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class BoeUtils {
    public static BoeUtils LIZJ;
    public boolean LIZ;
    public JSONObject LIZIZ;

    public static BoeUtils inst() {
        if (LIZJ == null) {
            synchronized (BoeUtils.class) {
                if (LIZJ == null) {
                    LIZJ = new BoeUtils();
                }
            }
        }
        return LIZJ;
    }

    public boolean isEnableBoe() {
        GlobalGrayDepend globalGrayDependLIZJ;
        if (this.LIZIZ == null) {
            synchronized (this) {
                if (this.LIZIZ == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(GlobalGrayDepend.class, false);
                    if (serviceFromMap != null) {
                        globalGrayDependLIZJ = (GlobalGrayDepend) serviceFromMap;
                    } else {
                        globalGrayDependLIZJ = GlobalGrayDependImpl.LIZJ();
                    }
                    LIZ(globalGrayDependLIZJ.getApplicationContext());
                }
            }
        }
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r10) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r4 = "c.s.a.u.aw.ut.boe2"
            java.lang.String r3 = "1"
            if (r10 != 0) goto L7
            return
        L7:
            java.lang.String r1 = "ttnet_config.json"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "reaasstx"
            r7 = 0
            android.content.res.AssetManager r0 = r10.getAssets()     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L78
            java.io.InputStream r8 = r0.open(r1)     // Catch: java.lang.Exception -> L2f java.lang.Throwable -> L78
            int r0 = r8.available()     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            byte[] r2 = new byte[r0]     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            r8.read(r2)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            r8.close()     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            java.lang.String r0 = "utf-8"
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L6c
            r8.close()     // Catch: java.io.IOException -> L44
            goto L48
        L2d:
            r1 = move-exception
            goto L31
        L2f:
            r1 = move-exception
            r8 = r7
        L31:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r3)     // Catch: java.lang.Throwable -> L6c
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L6c
            if (r8 == 0) goto L49
            r8.close()     // Catch: java.io.IOException -> L3f
            goto L49
        L3f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r3)
            goto L49
        L44:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r3)
        L48:
            r7 = r1
        L49:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L6b
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L60
            r2.<init>(r7)     // Catch: org.json.JSONException -> L60
            r9.LIZIZ = r2     // Catch: org.json.JSONException -> L60
            java.lang.String r1 = "boe_proxy_enabled"
            r0 = 0
            boolean r0 = r2.optBoolean(r1, r0)     // Catch: org.json.JSONException -> L60
            r9.LIZ = r0     // Catch: org.json.JSONException -> L60
            return
        L60:
            r2 = move-exception
            java.lang.String r1 = "reaenaboe"
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r2)
        L6b:
            return
        L6c:
            r1 = move-exception
            if (r8 == 0) goto L79
            r8.close()     // Catch: java.io.IOException -> L73
            throw r1
        L73:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r3)
            throw r1
        L78:
            r1 = move-exception
        L79:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.BoeUtils.LIZ(android.content.Context):void");
    }
}
