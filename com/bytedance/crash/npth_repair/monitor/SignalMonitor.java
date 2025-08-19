package com.bytedance.crash.npth_repair.monitor;

import X.C1251850iZY;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class SignalMonitor {
    public static SignalMonitor LIZIZ;
    public int LIZ = 1110;

    private native int nDumpSignalMonitor(String str);

    private native int nStartSignalMonitorWithSigType(int[] iArr);

    private native void nStopSignalMonitor();

    public static SignalMonitor LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SignalMonitor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SignalMonitor();
                }
            }
        }
        return LIZIZ;
    }

    public final synchronized int LIZ(String str) {
        int i = this.LIZ;
        if (i != 1111 && i != 1113) {
            return -1;
        }
        this.LIZ = 1114;
        return nDumpSignalMonitor(str);
    }

    public static int[] LIZJ(C1251850iZY c1251850iZY) {
        JSONArray jSONArray;
        if (c1251850iZY == null) {
            return null;
        }
        if (c1251850iZY.LIZJ != null) {
            try {
                jSONArray = new JSONArray(c1251850iZY.LIZJ.optString("sigTypes"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.npth_repair.ut.RepairPortrait", "getCustomConfigArray", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONArray = null;
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.optInt(i);
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0039 A[Catch: all -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000e, B:13:0x0014, B:15:0x0022, B:24:0x004b, B:21:0x0039, B:23:0x003f, B:19:0x002f), top: B:33:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[Catch: all -> 0x0054, PHI: r1
      0x004b: PHI (r1v5 int) = (r1v2 int), (r1v3 int), (r1v7 int) binds: [B:23:0x003f, B:20:0x0037, B:18:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:10:0x000e, B:13:0x0014, B:15:0x0022, B:24:0x004b, B:21:0x0039, B:23:0x003f, B:19:0x002f), top: B:33:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int LIZLLL(X.C1251850iZY r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            int r1 = r5.LIZ     // Catch: java.lang.Throwable -> L54
            r0 = 1110(0x456, float:1.555E-42)
            if (r1 == r0) goto Le
            r0 = 1113(0x459, float:1.56E-42)
            if (r1 == r0) goto Le
            monitor-exit(r5)
            r0 = -2
            return r0
        Le:
            int r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZJ     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L51
            if (r6 == 0) goto L2f
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L54
            java.lang.String[] r1 = r6.LIZ     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L54
            boolean r0 = X.C1251850iZY.LIZ(r0, r1)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L2d
            java.lang.String r1 = android.os.Build.BRAND     // Catch: java.lang.Throwable -> L54
            java.lang.String[] r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L54
            boolean r0 = X.C1251850iZY.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            r1 = -6
            goto L4b
        L2f:
            int[] r0 = LIZJ(r6)     // Catch: java.lang.Throwable -> L3e
            int r1 = r5.nStartSignalMonitorWithSigType(r0)     // Catch: java.lang.Throwable -> L3e
            if (r1 != 0) goto L4b
            r0 = 1111(0x457, float:1.557E-42)
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L54
            goto L4f
        L3e:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.npth_repair.mon.SignalMonitor"
            java.lang.String r2 = "startMonitor"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L54
            r1 = -4
        L4b:
            r0 = 1112(0x458, float:1.558E-42)
            r5.LIZ = r0     // Catch: java.lang.Throwable -> L54
        L4f:
            monitor-exit(r5)
            return r1
        L51:
            monitor-exit(r5)
            r0 = -1
            return r0
        L54:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.npth_repair.monitor.SignalMonitor.LIZLLL(X.0iZY):int");
    }
}
