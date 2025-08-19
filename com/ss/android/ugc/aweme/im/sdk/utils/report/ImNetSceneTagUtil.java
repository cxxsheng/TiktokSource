package com.ss.android.ugc.aweme.im.sdk.utils.report;

import X.C1740710vI2;
import X.C1865790yXm;
import X.C1866040yYB;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorPageReportSettings;

/* loaded from: classes31.dex */
public final class ImNetSceneTagUtil {
    public static int LIZ = -1;

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0021, code lost:
    
        if (r2 > 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZIZ() {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorPageReportSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = -1
            if (r0 == 0) goto L23
            long r1 = X.C1866040yYB.LIZIZ
            r4 = 0
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 <= 0) goto L24
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = X.C1866040yYB.LIZIZ
            long r2 = r2 - r0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L24
        L23:
            return r2
        L24:
            long r2 = java.lang.System.currentTimeMillis()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vHn r0 = r0.getBootLog()
            long r0 = r0.LIZIZ()
            long r2 = r2 - r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetSceneTagUtil.LIZIZ():long");
    }

    public static String LIZ() {
        if (((Boolean) ImNetMonitorPageReportSettings.LIZ.getValue()).booleanValue()) {
            String str = C1866040yYB.LIZ;
            if (!TextUtils.isEmpty(str)) {
                if (str == null) {
                    return "";
                }
                return str;
            }
            if (C1865790yXm.LJIILIIL(C1740710vI2.LJ())) {
                return "main";
            }
            return "other";
        }
        int i = LIZ;
        if (i == 2) {
            return "half_room";
        }
        if (i == 1) {
            return "chat_room";
        }
        if (NotificationManager.LIZ().LJII(C1740710vI2.LJ())) {
            return "msg_tab";
        }
        if (C1865790yXm.LJIILIIL(C1740710vI2.LJ())) {
            return "main";
        }
        return "other";
    }

    public static void LIZJ(int i, boolean z) {
        if (!z) {
            i = -1;
        }
        LIZ = i;
    }
}
