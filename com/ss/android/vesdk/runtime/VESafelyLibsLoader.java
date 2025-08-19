package com.ss.android.vesdk.runtime;

import O.O;
import X.C1765550vw6;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEFileUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes3.dex */
public class VESafelyLibsLoader {
    public static List<String> sLoadedLibs = new ArrayList();

    public static String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter((Writer) stringWriter, true));
        return stringWriter.getBuffer().toString();
    }

    public static File getLibraryFolder(Context context) {
        if (context != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context) != null) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "libso");
            if (!file.exists()) {
                VEFileUtils.mkdir(file.getAbsolutePath());
            }
            return file;
        }
        return null;
    }

    public static File getLibraryFile(Context context, String str) {
        String strMapLibraryName = System.mapLibraryName(str);
        File libraryFolder = getLibraryFolder(context);
        if (libraryFolder != null) {
            return new File(libraryFolder, strMapLibraryName);
        }
        return null;
    }

    public static synchronized boolean loadLibrary(String str, Context context) {
        if (sLoadedLibs.contains(str)) {
            return true;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
            sLoadedLibs.add(str);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.ru.VESafelyLibsLoader", "lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            C1765550vw6.LIZ(4, O.C("loadLibrary ", str, " error.", getStackTrace(e)));
            File libraryFile = getLibraryFile(context, str);
            if (libraryFile == null) {
                return false;
            }
            if (libraryFile.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(libraryFile);
            }
            String strUnpackLibrary = unpackLibrary(context, str, libraryFile);
            if (strUnpackLibrary != null) {
                new StringBuilder();
                C1765550vw6.LIZ(4, O.C(e.getMessage(), "[", strUnpackLibrary, "]"));
                return false;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(libraryFile.getAbsolutePath());
                sLoadedLibs.add(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.ve.ru.VESafelyLibsLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.ve.ru.VESafelyLibsLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            C1765550vw6.LIZ(4, O.C("loadLibrary ", str, " error,", Log.getStackTraceString(th2)));
            return false;
        }
        return true;
    }

    public static String unpackLibrary(Context context, String str, File file) throws IOException {
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = new ZipFile(new File(context.getApplicationInfo().sourceDir), 1);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lib/");
                String str2 = Build.CPU_ABI;
                sb.append(str2);
                sb.append("/");
                sb.append(System.mapLibraryName(str));
                ZipEntry entry = zipFile2.getEntry(StringBuilderCache.release(sb));
                if (entry == null) {
                    int iIndexOf = str2.indexOf(45);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lib/");
                    if (iIndexOf <= 0) {
                        iIndexOf = str2.length();
                    }
                    sb2.append(str2.substring(0, iIndexOf));
                    sb2.append("/");
                    sb2.append(System.mapLibraryName(str));
                    String strRelease = StringBuilderCache.release(sb2);
                    entry = zipFile2.getEntry(strRelease);
                    if (entry == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Library entry not found:");
                        sb3.append(strRelease);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        VEFileUtils.close((Closeable) null);
                        VEFileUtils.close((Closeable) null);
                        VEFileUtils.close(zipFile2);
                        return strRelease2;
                    }
                }
                file.createNewFile();
                inputStream = zipFile2.getInputStream(entry);
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[16384];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i > 0) {
                                fileOutputStream.write(bArr, 0, i);
                            } else {
                                VEFileUtils.setPermissions(file.getAbsolutePath(), 493);
                                VEFileUtils.close(fileOutputStream);
                                VEFileUtils.close(inputStream);
                                VEFileUtils.close(zipFile2);
                                return null;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        try {
                            CatcherTrace.reportThrowable(th, "c.s.a.ve.ru.VESafelyLibsLoader", "unplib", "java/lang/Throwable", ProfileManager.VERSION);
                            return th.getMessage();
                        } finally {
                            VEFileUtils.close(fileOutputStream);
                            VEFileUtils.close(inputStream);
                            VEFileUtils.close(zipFile);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                    zipFile = zipFile2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStream = null;
                fileOutputStream = null;
                zipFile = zipFile2;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            fileOutputStream = null;
        }
    }
}
