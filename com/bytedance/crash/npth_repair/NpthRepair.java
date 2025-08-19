package com.bytedance.crash.npth_repair;

/* loaded from: classes14.dex */
public class NpthRepair {
    public static boolean LIZ = false;
    public static boolean LIZIZ = false;
    public static int LIZJ = -1;

    public static native boolean nGetDebuggable();

    public static native int nInit(int i, boolean z);

    public static native void nSetDebuggable(boolean z);

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: all -> 0x004d, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:10:0x000c, B:15:0x0026, B:21:0x0049, B:20:0x0046, B:19:0x0037, B:14:0x001b, B:17:0x002a, B:12:0x0012), top: B:31:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized int LIZ(android.content.Context r6, boolean r7) {
        /*
            java.lang.Class<com.bytedance.crash.npth_repair.NpthRepair> r5 = com.bytedance.crash.npth_repair.NpthRepair.class
            monitor-enter(r5)
            boolean r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZIZ     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto Lb
            int r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZJ     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r5)
            return r0
        Lb:
            r1 = 1
            com.bytedance.crash.npth_repair.NpthRepair.LIZIZ = r1     // Catch: java.lang.Throwable -> L4d
            boolean r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZ     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L26
            java.lang.String r0 = "npth_repair"
            com.bytedance.librarian.Librarian.LJFF(r0, r1, r6)     // Catch: java.lang.Throwable -> L1a
            com.bytedance.crash.npth_repair.NpthRepair.LIZ = r1     // Catch: java.lang.Throwable -> L1a
            goto L26
        L1a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.cr.npth_repair.NpthRepair"
            java.lang.String r0 = "lolib"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L4d
        L26:
            boolean r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZ     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L46
            nSetDebuggable(r7)     // Catch: java.lang.Throwable -> L36
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L36
            int r0 = nInit(r0, r7)     // Catch: java.lang.Throwable -> L36
            com.bytedance.crash.npth_repair.NpthRepair.LIZJ = r0     // Catch: java.lang.Throwable -> L36
            goto L49
        L36:
            r4 = move-exception
            java.lang.String r3 = "c.b.cr.npth_repair.NpthRepair"
            java.lang.String r2 = "in"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4d
            r0 = -3
            com.bytedance.crash.npth_repair.NpthRepair.LIZJ = r0     // Catch: java.lang.Throwable -> L4d
            goto L49
        L46:
            r0 = -5
            com.bytedance.crash.npth_repair.NpthRepair.LIZJ = r0     // Catch: java.lang.Throwable -> L4d
        L49:
            int r0 = com.bytedance.crash.npth_repair.NpthRepair.LIZJ     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r5)
            return r0
        L4d:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.npth_repair.NpthRepair.LIZ(android.content.Context, boolean):int");
    }
}
