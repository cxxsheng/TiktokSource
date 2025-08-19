package com.bytedance.framwork.core.sdklib.apm6;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* loaded from: classes21.dex */
public class DiskEnvironmentHelper {
    public static File sFlushDirectory;
    public static File sHeaderDirectory;
    public static File sLogDirectory;
    public static File sPersistentDirectory;
    public static File sPersistentFile;
    public static File sWorkingDirectory;

    public static File getLockFile() {
        return new File(getWorkingDirectory(), "file.lock");
    }

    public static synchronized File getHeaderDirectory() {
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdklib.apm6.DiskEnvironmentHelper", "getHeaderDirectory", "java/lang/Exception", ProfileManager.VERSION);
            Logger.e("APM-SDK", "header", e);
        }
        if (sHeaderDirectory == null) {
            File file = new File(getWorkingDirectory(), "header");
            if (!file.exists()) {
                file.mkdirs();
            }
            sHeaderDirectory = file;
        }
        return sHeaderDirectory;
    }

    public static synchronized File getLogDirectory() {
        if (sLogDirectory == null) {
            File file = new File(getWorkingDirectory(), "log");
            if (!file.exists()) {
                file.mkdirs();
            }
            sLogDirectory = file;
        }
        return sLogDirectory;
    }

    public static synchronized File getWorkingDirectory() {
        if (sWorkingDirectory == null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(SDKContext.getContext()), "apm6_sdk");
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
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare FlushDirectory success. name=");
                sb.append(sFlushDirectory);
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
            }
        }
        return sFlushDirectory;
    }

    public static synchronized File getPersistentDirectory() {
        if (sPersistentDirectory == null) {
            File file = new File(getWorkingDirectory(), "persistent");
            if (!file.exists()) {
                file.mkdirs();
            }
            sPersistentDirectory = file;
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare PersistentDirectory success. name=");
                sb.append(sPersistentDirectory);
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
            }
        }
        return sPersistentDirectory;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0073 A[Catch: all -> 0x0077, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x0041, B:9:0x0044, B:11:0x004c, B:14:0x0073, B:13:0x0061), top: B:22:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.io.File getPersistentFile() {
        /*
            java.lang.String r4 = "prepare PersistentFile success. fileName="
            java.lang.Class<com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper> r5 = com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.class
            monitor-enter(r5)
            java.io.File r0 = com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L73
            android.content.Context r0 = com.bytedance.framwork.core.sdklib.apm6.SDKContext.getContext()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r2 = com.ss.android.common.util.ToolUtils.getCurProcessName(r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            r3.<init>()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r1 = "."
            java.lang.String r0 = "_"
            java.lang.String r2 = r2.replace(r1, r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r1 = ":"
            java.lang.String r0 = "-"
            java.lang.String r0 = r2.replace(r1, r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            r3.append(r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r0 = ".bin"
            r3.append(r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.io.File r0 = getPersistentDirectory()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            r1.<init>(r0, r2)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            boolean r0 = r1.exists()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            if (r0 != 0) goto L44
            r1.createNewFile()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
        L44:
            com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.sPersistentFile = r1     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            boolean r0 = com.bytedance.framwork.core.sdklib.apm6.SDKContext.isDebugMode()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            if (r0 == 0) goto L73
            java.lang.String r2 = "APM-SDK"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            r1.<init>(r4)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.io.File r0 = com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            r1.append(r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            com.bytedance.framwork.core.sdklib.apm6.safety.Logger.d(r2, r0)     // Catch: java.lang.Exception -> L60 java.lang.Throwable -> L77
            goto L73
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.b.framwork.co.sdklib.apm6.DiskEnvironmentHelper"
            java.lang.String r2 = "getPersistentFile"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = "APM-SDK"
            java.lang.String r0 = "prepare PersistentFile fail."
            com.bytedance.framwork.core.sdklib.apm6.safety.Logger.e(r1, r0, r4)     // Catch: java.lang.Throwable -> L77
        L73:
            java.io.File r0 = com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.sPersistentFile     // Catch: java.lang.Throwable -> L77
            monitor-exit(r5)
            return r0
        L77:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.sdklib.apm6.DiskEnvironmentHelper.getPersistentFile():java.io.File");
    }
}
