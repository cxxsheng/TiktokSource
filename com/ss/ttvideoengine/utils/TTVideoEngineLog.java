package com.ss.ttvideoengine.utils;

import X.C469380IMb;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* loaded from: classes4.dex */
public class TTVideoEngineLog {
    public static TTVideoEngineLogListener getListener() {
        return C469380IMb.LIZIZ;
    }

    public static int getLogNotifyLevel() {
        return C469380IMb.LIZJ;
    }

    public static int getLogTurnOn() {
        return C469380IMb.LIZ;
    }

    public static boolean disableStringBuilderOptimize() {
        if (PlayerSettingCenter.getOpenStringBuilderOptimize() && getListener() == null) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (((C469380IMb.LIZ >> 1) & 1) == 1 || ((C469380IMb.LIZJ >> 1) & 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean e() {
        if (((C469380IMb.LIZ >> 6) & 1) == 1 || ((C469380IMb.LIZJ >> 6) & 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean i() {
        if (((C469380IMb.LIZ >> 2) & 1) == 1 || ((C469380IMb.LIZJ >> 2) & 1) == 1) {
            return true;
        }
        return false;
    }

    public static void d(Throwable th) {
        C469380IMb.LIZIZ(th);
    }

    public static void setListener(TTVideoEngineLogListener tTVideoEngineLogListener) {
        C469380IMb.LIZIZ = tTVideoEngineLogListener;
    }

    public static void _notifyListener(String str, String str2) {
        C469380IMb.LIZ(str, str2);
    }

    public static void e(String str, String str2) {
        C469380IMb.LIZJ(str, str2);
    }

    public static void i(String str, String str2) {
        C469380IMb.LIZLLL(str, str2);
    }

    public static void d(String str, String str2) {
        if (((C469380IMb.LIZJ >> 1) & 1) == 1) {
            C469380IMb.LIZ(str, str2);
        }
    }

    public static void k(String str, String str2) {
        if (((C469380IMb.LIZJ >> 4) & 1) == 1) {
            C469380IMb.LIZ(str, str2);
        }
    }

    public static void setLogNotifyLevel(int i, int i2) {
        C469380IMb.LIZJ = (i2 << i) | ((~(1 << i)) & C469380IMb.LIZJ);
    }

    public static void t(String str, String str2) {
        if (((C469380IMb.LIZJ >> 3) & 1) == 1) {
            C469380IMb.LIZ(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (((C469380IMb.LIZJ >> 5) & 1) == 1) {
            C469380IMb.LIZ(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void turnOn(int r5, int r6) {
        /*
            r4 = 1
            int r0 = r4 << r5
            int r1 = ~r0
            int r0 = X.C469380IMb.LIZ
            r1 = r1 & r0
            int r0 = r6 << r5
            r1 = r1 | r0
            X.C469380IMb.LIZ = r1
            if (r5 != r4) goto L51
            if (r6 != r4) goto L53
            r0 = r1 & (-5)
            r0 = r0 | 4
            X.C469380IMb.LIZ = r0
        L16:
            com.bytedance.vcloud.abrmodule.ABRConfig.setLoglevel(r4)
            X.0IKX r1 = X.C0IKW.LIZ
            r0 = 33
            r1.LJIIL(r0, r4)
            X.C0IKW.LJIIJ(r1)
            X.19sD r0 = X.C0IN3.LIZ
            r0.LJ = r4
        L27:
            java.lang.Integer r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getConfigVCLogLevel()
            int r0 = r0.intValue()
            r3 = 10000(0x2710, float:1.4013E-41)
            if (r0 > 0) goto L6f
            r2 = 5
            if (r6 <= 0) goto L5c
            int r0 = com.ss.ttvideoengine.DataLoaderHelper.LJJLIL
            com.ss.ttvideoengine.DataLoaderHelper r0 = X.C0IQ1.LIZ
            r0.getClass()
            if (r5 != r4) goto L4d
            r5 = 1
        L40:
            r2 = r5
        L41:
            X.0IOS r1 = X.C0IOV.LIZ
            com.bytedance.vcloud.strategy.StrategyCenter r0 = r1.LJIIIZ()
            r0.setIntValue(r3, r2)
            r1.LJIIIIZZ = r2
            return
        L4d:
            r0 = 4
            if (r5 < r0) goto L40
            goto L41
        L51:
            if (r5 != r4) goto L56
        L53:
            if (r6 != r4) goto L56
            goto L16
        L56:
            X.19sD r1 = X.C0IN3.LIZ
            r0 = 0
            r1.LJ = r0
            goto L27
        L5c:
            int r0 = com.ss.ttvideoengine.DataLoaderHelper.LJJLIL
            com.ss.ttvideoengine.DataLoaderHelper r0 = X.C0IQ1.LIZ
            r0.getClass()
            X.0IOS r1 = X.C0IOV.LIZ
            com.bytedance.vcloud.strategy.StrategyCenter r0 = r1.LJIIIZ()
            r0.setIntValue(r3, r2)
            r1.LJIIIIZZ = r2
            return
        L6f:
            X.0IOS r2 = X.C0IOV.LIZ
            java.lang.Integer r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.getConfigVCLogLevel()
            int r1 = r0.intValue()
            com.bytedance.vcloud.strategy.StrategyCenter r0 = r2.LJIIIZ()
            r0.setIntValue(r3, r1)
            r2.LJIIIIZZ = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.utils.TTVideoEngineLog.turnOn(int, int):void");
    }
}
