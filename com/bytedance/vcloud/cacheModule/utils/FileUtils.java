package com.bytedance.vcloud.cacheModule.utils;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes3.dex */
public class FileUtils {
    public static boolean createFile(String str) {
        try {
            return new File(str).createNewFile();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.FileUtils", "cfi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean deleteFile(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.FileUtils", "delfi", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static long getFileSize(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.length();
        }
        return -1L;
    }

    public static boolean isDirExists(String str) {
        File file = new File(str);
        if (file.exists() && file.isDirectory()) {
            return true;
        }
        return false;
    }

    public static boolean isFileExists(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0062: MOVE (r10 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:17104994), block:B:29:0x0062 */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String readStringContent(java.lang.String r10) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "1"
            java.lang.String r5 = "readStringContent"
            java.lang.String r4 = "c.b.vcloud.cacheModule.ut.FileUtils"
            java.io.File r1 = new java.io.File
            r1.<init>(r10)
            boolean r0 = r1.exists()
            r10 = 0
            if (r0 == 0) goto L73
            boolean r0 = r1.isFile()
            if (r0 == 0) goto L73
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L64
            r8.<init>(r1)     // Catch: java.lang.Exception -> L4c java.lang.Throwable -> L64
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r3 = new byte[r0]     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L61
        L29:
            int r2 = r8.read(r3)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L61
            r0 = -1
            if (r2 == r0) goto L3a
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L61
            r0 = 0
            r1.<init>(r3, r0, r2)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L61
            r9.append(r1)     // Catch: java.lang.Exception -> L4a java.lang.Throwable -> L61
            goto L29
        L3a:
            r8.close()     // Catch: java.io.IOException -> L3e
            goto L45
        L3e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L45:
            java.lang.String r0 = r9.toString()
            return r0
        L4a:
            r1 = move-exception
            goto L4e
        L4c:
            r1 = move-exception
            r8 = r10
        L4e:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L60
            r8.close()     // Catch: java.io.IOException -> L59
            return r10
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L60:
            return r10
        L61:
            r1 = move-exception
            r10 = r8
            goto L65
        L64:
            r1 = move-exception
        L65:
            if (r10 == 0) goto L72
            r10.close()     // Catch: java.io.IOException -> L6b
            throw r1
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r7, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            throw r1
        L73:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.vcloud.cacheModule.utils.FileUtils.readStringContent(java.lang.String):java.lang.String");
    }

    public static boolean write(String str, String str2) throws Throwable {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(new File(str));
            } catch (Throwable th) {
                th = th;
                if (fileWriter2 != null) {
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileWriter.write(str2);
            try {
                fileWriter.close();
                return true;
            } catch (IOException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.vcloud.cacheModule.ut.FileUtils", "wr", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        } catch (IOException e3) {
            e = e3;
            fileWriter2 = fileWriter;
            CatcherTrace.reportThrowable(e, "c.b.vcloud.cacheModule.ut.FileUtils", "wr", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileWriter2 != null) {
                try {
                    fileWriter2.close();
                    return false;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.vcloud.cacheModule.ut.FileUtils", "wr", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            try {
                fileWriter2.close();
                throw th;
            } catch (IOException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.vcloud.cacheModule.ut.FileUtils", "wr", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }
}
