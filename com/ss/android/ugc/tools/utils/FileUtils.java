package com.ss.android.ugc.tools.utils;

import X.InterfaceC503160JhX;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes30.dex */
public class FileUtils {
    public static boolean LJIILL() {
        try {
            return "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "issdcwri", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LJIIL() {
        return String.format(Locale.getDefault(), "IMG_%s.png", new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()));
    }

    public static long LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return FileAdapterUtils.LJFF(str);
    }

    public static boolean LJIILJJIL(String str) {
        if (!LIZJ(str)) {
            return false;
        }
        return FileAdapterUtils.LJIJ(str, true);
    }

    public static boolean ensureDirExists(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.exists();
    }

    public static boolean LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (FileAdapterUtils.LJIJJLI(str)) {
            return FileAdapterUtils.LJIJJ(str, null);
        }
        return new File(str).exists();
    }

    public static void LIZLLL(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "cloqui1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static File LJIIJJI(Context context) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_isExternalStorageEmulated()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
            ensureDirExists(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir);
            return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
    }

    public static boolean LJIJI(String str) {
        if (TextUtils.isEmpty(str) || !LJIILL()) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length <= 0) {
            return false;
        }
        return true;
    }

    public static int LJIIIZ(File file) {
        if (!file.exists() || !file.isDirectory()) {
            return 0;
        }
        int iLJIIIZ = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                iLJIIIZ += LJIIIZ(file2);
            } else if (file2.isFile() && file2.exists()) {
                iLJIIIZ++;
            }
        }
        return iLJIIIZ;
    }

    public static String LJIILLIIL(String str) {
        try {
            return LJIILIIL(new FileInputStream(new File(str)), "utf-8");
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "readJsonFile", "java/io/FileNotFoundException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LJIIZILJ(File file) {
        File[] fileArrListFiles;
        if (file != null) {
            try {
                if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                    return;
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        LJIIZILJ(file2);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "remdir", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIJ(String str) {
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
                LJIIZILJ(file2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public static void LIZIZ(String str, InterfaceC503160JhX interfaceC503160JhX) {
        if (TextUtils.isEmpty(str)) {
            interfaceC503160JhX.result(Boolean.FALSE);
        } else if (FileAdapterUtils.LJIJJLI(str)) {
            FileAdapterUtils.LJIJJ(str, interfaceC503160JhX);
        } else {
            interfaceC503160JhX.result(Boolean.valueOf(new File(str).exists()));
        }
    }

    public static boolean LJFF(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || Objects.equals(str, str2) || !new File(str).exists()) {
            return false;
        }
        LJII(str2, true);
        return LJIIIIZZ(str, str2);
    }

    public static void LJI(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                try {
                    int i = inputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        outputStream.write(bArr, 0, i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "copstr1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } finally {
                LIZLLL(inputStream);
                LIZLLL(outputStream);
            }
        }
        outputStream.flush();
    }

    public static File LJII(String str, boolean z) {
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "cfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return file;
                    }
                }
            }
            return file;
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0064: MOVE (r9 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:33882212), block:B:32:0x0064 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: all -> 0x0049, Exception -> 0x004b, TryCatch #7 {Exception -> 0x004b, all -> 0x0049, blocks: (B:4:0x0010, B:6:0x001c, B:7:0x0022), top: B:48:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIILIIL(java.io.InputStream r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.io.StringWriter r8 = new java.io.StringWriter
            r8.<init>()
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "1"
            java.lang.String r4 = "inpstr9str"
            java.lang.String r3 = "c.s.a.u.t.ut.FileUtils"
            r9 = 0
            if (r11 == 0) goto L22
            java.lang.String r1 = ""
            java.lang.String r0 = r11.trim()     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            if (r0 != 0) goto L22
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r7.<init>(r10, r11)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            goto L27
        L22:
            java.io.InputStreamReader r7 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
            r7.<init>(r10)     // Catch: java.lang.Throwable -> L49 java.lang.Exception -> L4b
        L27:
            r0 = 8192(0x2000, float:1.14794E-41)
            char[] r2 = new char[r0]     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L63
        L2b:
            int r1 = r7.read(r2)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L63
            r0 = -1
            if (r0 == r1) goto L37
            r0 = 0
            r8.write(r2, r0, r1)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L63
            goto L2b
        L37:
            r7.close()     // Catch: java.io.IOException -> L3b
            goto L42
        L3b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L42:
            java.lang.String r0 = r8.toString()
            return r0
        L47:
            r1 = move-exception
            goto L4d
        L49:
            r1 = move-exception
            goto L65
        L4b:
            r1 = move-exception
            r7 = r9
        L4d:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)     // Catch: java.lang.Throwable -> L63
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> L63
            if (r7 == 0) goto L62
            r7.close()     // Catch: java.io.IOException -> L5b
            return r9
        L5b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L62:
            return r9
        L63:
            r1 = move-exception
            r9 = r7
        L65:
            if (r9 == 0) goto L72
            r9.close()     // Catch: java.io.IOException -> L6b
            throw r1
        L6b:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r6, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L72:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileUtils.LJIILIIL(java.io.InputStream, java.lang.String):java.lang.String");
    }

    public static void LJIJJ(File file, Function<File, Boolean> function) {
        File[] fileArrListFiles;
        try {
            if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    LJIJJ(file2, function);
                } else if (function.apply(file2).booleanValue()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "remfil3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJIJJLI(String str, Function<File, Boolean> function) {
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
                LJIJJ(file2, function);
            } else if (function.apply(file2).booleanValue()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }

    public static void LJ(String str, String str2) throws Throwable {
        File[] fileArrListFiles;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                File file2 = new File(str2);
                if (!file2.exists() || !file2.isDirectory()) {
                    file2.mkdirs();
                }
                for (File file3 : fileArrListFiles) {
                    if (file3.isDirectory()) {
                        String path = file3.getPath();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(file3.getName());
                        sb.append(File.separator);
                        LJ(path, StringBuilderCache.release(sb));
                    } else {
                        String path2 = file3.getPath();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        sb2.append(file3.getName());
                        LJIIIIZZ(path2, StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: IOException -> 0x0081, TryCatch #9 {IOException -> 0x0081, blocks: (B:37:0x006e, B:39:0x0073, B:41:0x0078, B:43:0x007d), top: B:91:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078 A[Catch: IOException -> 0x0081, TryCatch #9 {IOException -> 0x0081, blocks: (B:37:0x006e, B:39:0x0073, B:41:0x0078, B:43:0x007d), top: B:91:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007d A[Catch: IOException -> 0x0081, TryCatch #9 {IOException -> 0x0081, blocks: (B:37:0x006e, B:39:0x0073, B:41:0x0078, B:43:0x007d), top: B:91:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1 A[Catch: IOException -> 0x00af, TryCatch #3 {IOException -> 0x00af, blocks: (B:56:0x009c, B:58:0x00a1, B:60:0x00a6, B:62:0x00ab), top: B:88:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6 A[Catch: IOException -> 0x00af, TryCatch #3 {IOException -> 0x00af, blocks: (B:56:0x009c, B:58:0x00a1, B:60:0x00a6, B:62:0x00ab), top: B:88:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab A[Catch: IOException -> 0x00af, TryCatch #3 {IOException -> 0x00af, blocks: (B:56:0x009c, B:58:0x00a1, B:60:0x00a6, B:62:0x00ab), top: B:88:0x009c }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5 A[Catch: IOException -> 0x00d3, TryCatch #1 {IOException -> 0x00d3, blocks: (B:73:0x00c0, B:75:0x00c5, B:77:0x00ca, B:79:0x00cf), top: B:86:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca A[Catch: IOException -> 0x00d3, TryCatch #1 {IOException -> 0x00d3, blocks: (B:73:0x00c0, B:75:0x00c5, B:77:0x00ca, B:79:0x00cf), top: B:86:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cf A[Catch: IOException -> 0x00d3, TRY_LEAVE, TryCatch #1 {IOException -> 0x00d3, blocks: (B:73:0x00c0, B:75:0x00c5, B:77:0x00ca, B:79:0x00cf), top: B:86:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(java.lang.String r16, java.lang.String r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.utils.FileUtils.LJIIIIZZ(java.lang.String, java.lang.String):boolean");
    }

    public static String LJIL(Context context, String str, String str2, String str3, String str4, boolean z) {
        if (context != null && LIZJ(str2) && !TextUtils.isEmpty(str3)) {
            try {
                if (FileAdapterUtils.LJIL()) {
                    Uri uriLJJ = FileAdapterUtils.LJJ(context, str2, str3, str4, str, z);
                    if (uriLJJ != null) {
                        return uriLJJ.toString();
                    }
                } else {
                    String absolutePath = new File(str, str3).getAbsolutePath();
                    if (LJFF(str2, absolutePath)) {
                        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                        intent.setData(FileAdapterUtils.LJII(absolutePath));
                        context.sendBroadcast(intent);
                        return absolutePath;
                    }
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.ut.FileUtils", "saveFileToSystemAlbum", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
