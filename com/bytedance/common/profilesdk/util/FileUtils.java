package com.bytedance.common.profilesdk.util;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import dalvik.system.BaseDexClassLoader;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.attribute.BasicFileAttributes;

/* loaded from: classes3.dex */
public class FileUtils {
    public static byte[] ZIP_HEADER_1 = {80, 75, 3, 4};
    public static byte[] ZIP_HEADER_2 = {80, 75, 5, 6};

    public static String readFile(File file) {
        return readFile(file, "\n");
    }

    public static boolean isFileValid(String str) {
        if (str == null) {
            return false;
        }
        return isFileValid(new File(str));
    }

    public static boolean deleteFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return deleteFile(new File(str));
    }

    public static boolean fileExists(String str) {
        if (str != null && new File(str).exists()) {
            return true;
        }
        return false;
    }

    public static boolean isFileValid(File file) {
        if (file == null || !file.exists() || file.length() == 0) {
            return false;
        }
        return true;
    }

    public static String readFile(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return readFile(new File(str));
    }

    public static boolean createIfNotExist(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            file.getParentFile().mkdirs();
            return file.createNewFile();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.FileUtils", "createIfNotExist", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static long getCreationTime(String str) {
        File file = new File(str);
        long millis = 0;
        if (!file.exists()) {
            return 0L;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                millis = Files.readAttributes(file.toPath(), BasicFileAttributes.class, new LinkOption[0]).creationTime().toMillis();
                return millis;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.FileUtils", "getCreationTime", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return millis;
    }

    public static File getSo(String str) {
        String strMapLibraryName = System.mapLibraryName(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContext.getContext().getApplicationInfo().nativeLibraryDir);
        sb.append(File.separator);
        sb.append(strMapLibraryName);
        return new File(StringBuilderCache.release(sb));
    }

    public static boolean deleteFile(File file) {
        boolean zDeleteFile;
        boolean z = true;
        if (!file.exists()) {
            return true;
        }
        if (!file.canWrite()) {
            return false;
        }
        if (file.isFile()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        if (!file.isDirectory()) {
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile()) {
                    if (fileArrListFiles[i].canWrite()) {
                        zDeleteFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileArrListFiles[i]);
                    } else {
                        z = false;
                    }
                } else {
                    zDeleteFile = deleteFile(fileArrListFiles[i]);
                }
                z &= zDeleteFile;
            }
        }
        return z & GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isArchiveFile(java.io.File r9) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "isArchiveFile"
            java.lang.String r3 = "c.b.com.pro41.uti.FileUtils"
            r8 = 0
            if (r9 != 0) goto Lc
            return r8
        Lc:
            boolean r0 = r9.isDirectory()
            if (r0 == 0) goto L13
            return r8
        L13:
            r2 = 0
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L4f
            r7.<init>(r9)     // Catch: java.io.IOException -> L3d java.lang.Throwable -> L4f
            r2 = 4
            byte[] r1 = new byte[r2]     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            int r0 = r7.read(r1, r8, r2)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            if (r0 != r2) goto L33
            byte[] r0 = com.bytedance.common.profilesdk.util.FileUtils.ZIP_HEADER_1     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            boolean r0 = java.util.Arrays.equals(r0, r1)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            if (r0 != 0) goto L32
            byte[] r0 = com.bytedance.common.profilesdk.util.FileUtils.ZIP_HEADER_2     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            boolean r0 = java.util.Arrays.equals(r0, r1)     // Catch: java.lang.Throwable -> L37 java.io.IOException -> L3a
            if (r0 == 0) goto L33
        L32:
            r8 = 1
        L33:
            r7.close()     // Catch: java.io.IOException -> L4a
            return r8
        L37:
            r1 = move-exception
            r2 = r7
            goto L52
        L3a:
            r0 = move-exception
            r2 = r7
            goto L3e
        L3d:
            r0 = move-exception
        L3e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4f
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L4f
            if (r2 == 0) goto L4e
            r2.close()     // Catch: java.io.IOException -> L4a
            return r8
        L4a:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L4e:
            return r8
        L4f:
            r1 = move-exception
            if (r2 == 0) goto L5a
        L52:
            r2.close()     // Catch: java.io.IOException -> L56
            throw r1
        L56:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
        L5a:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.profilesdk.util.FileUtils.isArchiveFile(java.io.File):boolean");
    }

    public static byte[] readAllBytes(File file) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            byte[] bArr = new byte[512];
            while (true) {
                int i = bufferedInputStream.read(bArr, 0, 512);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    bufferedInputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.FileUtils", "reaalbyt1", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    if (th != null) {
                        try {
                            bufferedInputStream.close();
                            throw th;
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.com.pro41.uti.FileUtils", "reaalbyt1", "java/lang/Throwable", ProfileManager.VERSION);
                            th.addSuppressed(th3);
                            throw th;
                        }
                    }
                    bufferedInputStream.close();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = null;
            }
        }
    }

    public static boolean pathEquals(String str, String str2) {
        if (str != null && str2 != null) {
            return pathEquals(new File(str), new File(str2));
        }
        return false;
    }

    public static boolean pathEquals(File file, File file2) {
        if (file != null && file2 != null) {
            return file.getCanonicalPath().equals(file2.getCanonicalPath());
        }
        return false;
    }

    public static String readFile(File file, String str) throws Throwable {
        if (file != null && file.exists()) {
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            if (sb.length() != 0 && str != null) {
                                sb.append(str);
                            }
                            sb.append(line);
                        } else {
                            IoUtil.close(bufferedReader2);
                            return sb.toString();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        IoUtil.close(bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return "";
        }
    }

    public static boolean extractAssetsFile(String str, File file) throws IOException {
        try {
            InputStream inputStreamOpen = AppContext.getContext().getAssets().open(str);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i > 0) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.close();
                            inputStreamOpen.close();
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.com.pro41.uti.FileUtils", "extractAssetsFile", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                fileOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.b.com.pro41.uti.FileUtils", "extractAssetsFile", "java/lang/Throwable", ProfileManager.VERSION);
                                th.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        fileOutputStream.close();
                        throw th4;
                    }
                }
            } finally {
                th = th;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.FileUtils", "extractAssetsFile", "java/io/IOException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static void writeFile(File file, String str, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file, z);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
            IoUtil.close(fileOutputStream);
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            IoUtil.close(fileOutputStream2);
            throw th;
        }
    }

    public static boolean loadDex(String str, String str2, ClassLoader classLoader) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = BaseDexClassLoader.class.getDeclaredField("pathList");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(classLoader);
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.DexPathList").getDeclaredMethod("addDexPath", String.class, File.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj, new Object[]{str, new File(str2)});
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.pro41.uti.FileUtils", "loadDex", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return true;
        }
    }
}
