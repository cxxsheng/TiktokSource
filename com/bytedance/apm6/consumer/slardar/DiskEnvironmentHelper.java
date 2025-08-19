package com.bytedance.apm6.consumer.slardar;

import X.C1284320jPv;
import X.C1284350jPy;
import com.GlobalProxyLancet;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.UUID;

/* loaded from: classes21.dex */
public class DiskEnvironmentHelper {
    public static File sFlushDirectory;
    public static File sPersistentDirectory;
    public static File sPersistentFile;
    public static File sWorkingDirectory;

    public static File getSubProcessPersistentDirectory() {
        return new File(getWorkingDirectory(), "child_process_persistent");
    }

    public static String generateFlushFileName() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append("_");
        sb.append(UUID.randomUUID().toString());
        sb.append(".log");
        return StringBuilderCache.release(sb);
    }

    public static synchronized File getWorkingDirectory() {
        if (sWorkingDirectory == null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1284350jPy.LIZIZ), "apm6");
            sWorkingDirectory = file;
            if (!file.exists()) {
                sWorkingDirectory.mkdirs();
            }
        }
        return sWorkingDirectory;
    }

    public static synchronized File getFlushDirectory() {
        if (sFlushDirectory == null) {
            File file = new File(getWorkingDirectory(), "flush");
            if (!file.exists()) {
                file.mkdirs();
            }
            sFlushDirectory = file;
            if (C1284350jPy.LIZ()) {
                String str = Constants.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare FlushDirectory success. name=");
                sb.append(sFlushDirectory);
                C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
            }
        }
        return sFlushDirectory;
    }

    public static synchronized File getPersistentDirectory() {
        File file;
        if (sPersistentDirectory == null) {
            if (ApmContext.LJIIIIZZ()) {
                file = new File(getWorkingDirectory(), "persistent");
            } else {
                file = new File(getWorkingDirectory(), "child_process_persistent");
            }
            if (!file.exists()) {
                file.mkdirs();
            }
            sPersistentDirectory = file;
            if (C1284350jPy.LIZ()) {
                String str = Constants.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare PersistentDirectory success. name=");
                sb.append(sPersistentDirectory);
                C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
            }
        }
        return sPersistentDirectory;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008d A[Catch: all -> 0x0091, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0034, B:9:0x004c, B:11:0x005b, B:12:0x005e, B:14:0x0066, B:17:0x008d, B:16:0x007b), top: B:23:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.io.File getPersistentFile() {
        /*
            java.lang.String r4 = "prepare PersistentFile success. fileName="
            java.lang.Class<com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper> r5 = com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.class
            monitor-enter(r5)
            java.io.File r0 = com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Throwable -> L91
            if (r0 != 0) goto L8d
            java.lang.String r2 = com.bytedance.apm6.foundation.context.ApmContext.getCurrentProcessName()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r3.<init>()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r1 = "."
            java.lang.String r0 = "_"
            java.lang.String r2 = r2.replace(r1, r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r1 = ":"
            java.lang.String r0 = "-"
            java.lang.String r0 = r2.replace(r1, r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r3.append(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r0 = ".bin"
            r3.append(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            boolean r0 = com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            if (r0 != 0) goto L4c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r2.<init>()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            long r0 = com.bytedance.apm6.foundation.context.ApmContext.LIZIZ()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r2.append(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r0 = "_"
            r2.append(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r2.append(r3)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
        L4c:
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.io.File r0 = getPersistentDirectory()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r1.<init>(r0, r3)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            if (r0 != 0) goto L5e
            r1.createNewFile()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
        L5e:
            com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.sPersistentFile = r1     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            boolean r0 = X.C1284350jPy.LIZ()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            if (r0 == 0) goto L8d
            java.lang.String r2 = com.bytedance.apm6.consumer.slardar.Constants.TAG     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r1.<init>(r4)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.io.File r0 = com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            r1.append(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            X.C1284320jPv.LIZ(r2, r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L91
            goto L8d
        L7a:
            r4 = move-exception
            java.lang.String r3 = "c.b.apm6.con37.slardar.DiskEnvironmentHelper"
            java.lang.String r2 = "getPersistentFile"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L91
            java.lang.String r1 = com.bytedance.apm6.consumer.slardar.Constants.TAG     // Catch: java.lang.Throwable -> L91
            java.lang.String r0 = "prepare PersistentFile fail."
            X.C1284320jPv.LIZJ(r1, r0, r4)     // Catch: java.lang.Throwable -> L91
        L8d:
            java.io.File r0 = com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Throwable -> L91
            monitor-exit(r5)
            return r0
        L91:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm6.consumer.slardar.DiskEnvironmentHelper.getPersistentFile():java.io.File");
    }
}
