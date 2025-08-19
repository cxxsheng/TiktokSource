package com.ss.android.ugc.aweme.video;

import X.C440190H7u;
import X.C840820Wrt;
import android.content.Context;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes32.dex */
public class FileHelper {
    public static Context LIZ;

    public static String LJI() {
        return LJIIL(LJ()).getPath();
    }

    public static String LJII() {
        return getCacheDir(LJ()).getPath();
    }

    public static Context LJ() {
        if (LIZ == null) {
            synchronized (FileHelper.class) {
                if (LIZ == null) {
                    LIZ = C840820Wrt.LIZJ();
                }
            }
        }
        Context context = LIZ;
        context.getClass();
        return context;
    }

    public static File LJIILIIL() {
        if (C440190H7u.LIZ != null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C440190H7u.LIZ), "picture");
            LIZLLL(file);
            return file;
        }
        return null;
    }

    public static long LJIILJJIL() {
        if (!LJIILL()) {
            return 0L;
        }
        long jLJII = BdFileSystem.LJII(C840820Wrt.LIZJ());
        if (jLJII == -1) {
            return 0L;
        }
        return jLJII;
    }

    public static boolean LJIILLIIL() {
        try {
            return "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static File LJIIJ() {
        if (LJIILL() && LJIILLIIL()) {
            File file = new File(getCacheDir(LJ()), "picture");
            LIZLLL(file);
            return file;
        }
        return null;
    }

    public static File LJIIJJI() {
        if (LJIILL() && LJIILLIIL()) {
            File file = new File(getCacheDir(LJ()), UGCMonitor.TYPE_VIDEO);
            LIZLLL(file);
            return file;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: Exception -> 0x00c1, TryCatch #4 {Exception -> 0x00c1, blocks: (B:22:0x0062, B:24:0x006c, B:26:0x006f, B:29:0x008f, B:31:0x0093, B:33:0x00a3, B:36:0x00ba), top: B:51:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILL() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            java.lang.String r14 = "mounted"
            r13 = 0
            r12 = 1
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState()     // Catch: java.lang.Exception -> L16
            boolean r0 = r14.equals(r1)     // Catch: java.lang.Exception -> L16
            if (r0 != 0) goto Lbf
            java.lang.String r0 = "mounted_ro"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L16
            goto Lbd
        L16:
            r1 = move-exception
            java.lang.String r0 = "issdcava"
            java.lang.String r11 = "c.s.a.u.aw.vi.fil2"
            java.lang.String r10 = "java/lang/Exception"
            java.lang.String r9 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r11, r0, r10, r9)
            android.content.Context r1 = LJ()
            java.lang.String r8 = "issdcrea4"
            r6 = 0
            if (r1 == 0) goto Lc8
            java.lang.String r0 = "storage"
            java.lang.Object r7 = r1.getSystemService(r0)     // Catch: java.lang.Exception -> L50
            java.lang.Class r2 = r7.getClass()     // Catch: java.lang.Exception -> L54
            java.lang.String r1 = "getVolumeList"
            java.lang.Class[] r0 = new java.lang.Class[r13]     // Catch: java.lang.Exception -> L54
            java.lang.reflect.Method r4 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> L54
            java.lang.Class r3 = r7.getClass()     // Catch: java.lang.Exception -> L4e
            java.lang.String r2 = "getVolumeState"
            java.lang.Class[] r1 = new java.lang.Class[r12]     // Catch: java.lang.Exception -> L4e
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r13] = r0     // Catch: java.lang.Exception -> L4e
            java.lang.reflect.Method r6 = r3.getMethod(r2, r1)     // Catch: java.lang.Exception -> L4e
            goto L5c
        L4e:
            r0 = move-exception
            goto L56
        L50:
            r0 = move-exception
            r7 = r6
            r4 = r6
            goto L56
        L54:
            r0 = move-exception
            r4 = r6
        L56:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r11, r8, r10, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5c:
            if (r7 == 0) goto Lc8
            if (r4 == 0) goto Lc8
            if (r6 == 0) goto Lc8
            java.lang.Object[] r0 = new java.lang.Object[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r4, r7, r0)     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r5 = (java.lang.Object[]) r5     // Catch: java.lang.Exception -> Lc1
            if (r5 == 0) goto Lc8
            int r0 = r5.length     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lc8
            r0 = r5[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.Class r2 = r0.getClass()     // Catch: java.lang.Exception -> Lc1
            java.lang.String r1 = "getPath"
            java.lang.Class[] r0 = new java.lang.Class[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.reflect.Method r4 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> Lc1
            r0 = r5[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.Class r2 = r0.getClass()     // Catch: java.lang.Exception -> Lc1
            java.lang.String r1 = "isEmulated"
            java.lang.Class[] r0 = new java.lang.Class[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.reflect.Method r3 = r2.getMethod(r1, r0)     // Catch: java.lang.Exception -> Lc1
            if (r4 == 0) goto Lc8
            if (r3 == 0) goto Lc8
            int r2 = r5.length     // Catch: java.lang.Exception -> Lc1
            r1 = 0
        L91:
            if (r1 >= r2) goto Lc8
            r15 = r5[r1]     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r0 = new java.lang.Object[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r3, r15, r0)     // Catch: java.lang.Exception -> Lc1
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lba
            java.lang.Object[] r0 = new java.lang.Object[r13]     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r15 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r4, r15, r0)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r15 = (java.lang.String) r15     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r0 = new java.lang.Object[r12]     // Catch: java.lang.Exception -> Lc1
            r0[r13] = r15     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r6, r7, r0)     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.equals(r14)     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lba
            goto Lbf
        Lba:
            int r1 = r1 + 1
            goto L91
        Lbd:
            if (r0 == 0) goto Lc8
        Lbf:
            r13 = 1
            return r13
        Lc1:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r11, r8, r10, r9)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        Lc8:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.FileHelper.LJIILL():boolean");
    }

    public static void LIZLLL(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static File getCacheDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
    }

    public static boolean LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    public static boolean LJIJJ(String str) {
        if (TextUtils.isEmpty(str) || !LJIILLIIL()) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return false;
        }
        return true;
    }

    public static File LJIIIIZZ(File file) {
        if (LJIILL() && LJIILLIIL() && !TextUtils.isEmpty("cache")) {
            if (file == null) {
                file = getCacheDir(LJ());
            }
            File file2 = new File(file, "cache");
            LIZLLL(file2);
            return file2;
        }
        return null;
    }

    public static File LJIIIZ(String str) {
        if (LJIILL() && LJIILLIIL() && !TextUtils.isEmpty(str)) {
            File file = new File(getCacheDir(LJ()), str);
            LIZLLL(file);
            return file;
        }
        return null;
    }

    public static File LJIIL(Context context) {
        boolean zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated;
        try {
            zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.fil2", "gfil3dir", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated = false;
        }
        if (zCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            LIZLLL(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
    }

    public static void LJIJ(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        LJIJ(file2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "remdir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIJI(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                LJIJ(file2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public static long LJFF(String str) {
        File[] fileArrListFiles;
        long jLJFF;
        long j = 0;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "gdirsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (LJIILLIIL() && !TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return 0L;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    jLJFF = file2.length();
                } else if (file2.isDirectory()) {
                    jLJFF = LJFF(file2.getAbsolutePath());
                }
                j += jLJFF;
            }
            return j;
        }
        return 0L;
    }

    public static String LJIIZILJ(String str) {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            fileReader = new FileReader(str);
            try {
                StringBuilder sb = new StringBuilder();
                char[] cArr = new char[1024];
                while (true) {
                    int i = fileReader.read(cArr);
                    if (i != -1) {
                        sb.append(cArr, 0, i);
                    } else {
                        String string = sb.toString();
                        try {
                            fileReader.close();
                            return string;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "reafi", "java/io/IOException", ProfileManager.VERSION);
                            return string;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "reafi", "java/lang/Exception", ProfileManager.VERSION);
                if (fileReader != null) {
                    try {
                        fileReader.close();
                        return null;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.vi.fil2", "reafi", "java/io/IOException", ProfileManager.VERSION);
                        return null;
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.vi.fil2", "reafi", "java/io/IOException", ProfileManager.VERSION);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static File LIZJ(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            File file = new File(str);
            if (!file.exists()) {
                if (!z) {
                    file.mkdirs();
                } else {
                    try {
                        File parentFile = file.getParentFile();
                        if (!parentFile.exists()) {
                            parentFile.mkdirs();
                        }
                        file.createNewFile();
                        return file;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "cfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return file;
                    }
                }
            }
            return file;
        }
        return null;
    }

    public static boolean LJIL(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        File file = new File(str);
        File file2 = new File(str2);
        if (!file.exists() || !file.renameTo(file2)) {
            return false;
        }
        return true;
    }

    public static void LJJ(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                FileWriter fileWriter = new FileWriter(str, false);
                fileWriter.write(str2);
                fileWriter.flush();
                fileWriter.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LJIJJLI(int i, File file) throws IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                long filePointer = randomAccessFile.getFilePointer();
                for (int i2 = 0; i2 <= i && !TextUtils.isEmpty(randomAccessFile.readLine()); i2++) {
                }
                long filePointer2 = randomAccessFile.getFilePointer();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = randomAccessFile.read(bArr);
                    if (-1 != i3) {
                        randomAccessFile.seek(filePointer);
                        randomAccessFile.write(bArr, 0, i3);
                        long j = i3;
                        filePointer2 += j;
                        filePointer += j;
                        randomAccessFile.seek(filePointer2);
                    } else {
                        randomAccessFile.setLength(filePointer);
                        randomAccessFile.close();
                        return;
                    }
                }
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.fil2", "removeFileLine", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00dd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8 A[Catch: IOException -> 0x0108, TRY_ENTER, TryCatch #6 {IOException -> 0x0108, blocks: (B:64:0x00c8, B:85:0x0104), top: B:123:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104 A[Catch: IOException -> 0x0108, TRY_ENTER, TRY_LEAVE, TryCatch #6 {IOException -> 0x0108, blocks: (B:64:0x00c8, B:85:0x0104), top: B:123:0x002e }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.FileOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.FileHelper.LIZIZ(java.lang.String, java.lang.String):boolean");
    }
}
