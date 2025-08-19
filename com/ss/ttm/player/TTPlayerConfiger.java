package com.ss.ttm.player;

import X.C1780860wKn;
import X.C1780870wKo;
import X.C1780880wKp;
import X.C1780890wKq;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes30.dex */
public final class TTPlayerConfiger {
    public static String APP_EXTERNAL_DATA_PATH = null;
    public static String APP_PATH = null;
    public static String CRASH_FILE_NAME = "ttplayer_crash.log";
    public static String CRASH_FILE_PATH = null;
    public static boolean IS_PRINT_INFO = false;
    public static final ConcurrentHashMap<Integer, C1780890wKq> KEYS = new ConcurrentHashMap<>();
    public static final int KEY_IS_FORBID_CREATED_OS_PLAYER = 11;
    public static final int KEY_IS_IPTTPLAYER_ON = 2;
    public static final int KEY_IS_TTPLAYER_ON = 1;
    public static String LIBRARY_DIR = null;
    public static String PLAYER_LIBRARY_NAME = "libttmplayer.so";
    public static String TTPLAYER_FILE_CACHE_DIR = null;
    public static final int VERSION = 1;
    public static final String VERSION_NAME = "999.999.999.9";

    public static void checkDebugTTPlayerLib() {
    }

    public static final String getExternalStorageDirectoryCrashFilePath(Context context) {
        return null;
    }

    public static final int getVersion() {
        return 1;
    }

    public static final String getAppExternalDataPath() {
        return APP_EXTERNAL_DATA_PATH;
    }

    public static boolean isPrintInfo() {
        return IS_PRINT_INFO;
    }

    public static String getPlayerLibraryPath() {
        return getPlayerLibraryPath(null);
    }

    public static final boolean isOnTTPlayer() {
        if (getValue(6, 0) == 1) {
            return true;
        }
        if (getValue(1, 0) == 0) {
            return false;
        }
        if (getValue(11, 0) == 1) {
            return true;
        }
        if (getValue(7, 0) == 1 || getValue(8, 0) == 1 || getValue(10, 0) >= 3) {
            return false;
        }
        return true;
    }

    static {
        setValue(13, 1);
        setValue(14, VERSION_NAME);
        setValue(15, "version code:1,name:999.999.999.9default sdk info 2016-12-05");
        setValue(0, false);
        setValue(1, true);
        setValue(2, true);
        setValue(3, false);
        setValue(4, false);
        setValue(5, false);
        setValue(6, false);
        setValue(7, false);
        setValue(8, false);
        setValue(10, 0);
        setValue(11, false);
        setValue(18, 2);
        setValue(25, 32);
        setValue(34, 0);
        setValue(35, 5242880);
        setValue(36, 0);
        setValue(39, 0);
        setValue(40, 131072);
        setValue(41, 0);
        setValue(42, 2);
        setValue(47, 3);
        setValue(48, 0);
        setValue(50, 20);
        setValue(51, 0);
        setValue(74, 0);
    }

    public static final void setCrashFileName(String str) {
        CRASH_FILE_NAME = str;
    }

    public static final void setCrashFilePath(String str) {
        CRASH_FILE_PATH = str;
    }

    public static final void setLibraryName(String str) {
        PLAYER_LIBRARY_NAME = str;
    }

    public static final void setLibrarysDir(String str) {
        LIBRARY_DIR = str;
    }

    public static final String getAppFileCachePath(Context context) {
        if (context != null && APP_PATH == null) {
            APP_PATH = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
        }
        String str = TTPLAYER_FILE_CACHE_DIR;
        if (str != null) {
            return str;
        }
        String str2 = APP_PATH;
        if (str2 != null) {
            return str2;
        }
        if (context == null) {
            return null;
        }
        try {
            String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
            APP_PATH = absolutePath;
            return absolutePath;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerConfiger", "getAppFileCachePath", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String getAppFilesPath(Context context) {
        String str = APP_PATH;
        if (str != null) {
            return str;
        }
        if (context == null) {
            return null;
        }
        try {
            APP_PATH = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
            try {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context.getApplicationContext());
                Objects.requireNonNull(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
                APP_EXTERNAL_DATA_PATH = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerConfiger", "gappfil3pat", "java/lang/Exception", ProfileManager.VERSION);
            }
            return APP_PATH;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.TTPlayerConfiger", "gappfil3pat", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String getPlayerLibrarysDir(Context context) {
        String str = LIBRARY_DIR;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getAppFilesPath(context));
            sb.append(File.separatorChar);
            String strRelease = StringBuilderCache.release(sb);
            LIBRARY_DIR = strRelease;
            return strRelease;
        }
        if (str.endsWith(String.valueOf(File.separatorChar))) {
            return LIBRARY_DIR;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIBRARY_DIR);
        sb2.append(File.separatorChar);
        return StringBuilderCache.release(sb2);
    }

    public static final String getAppCrashFilePath(Context context) {
        if (CRASH_FILE_PATH == null && !new File(getAppCrashFileStorePath(context)).exists()) {
            return APP_PATH + File.separatorChar + "plugins" + File.separatorChar + "com.ss.ttm" + File.separatorChar + "data" + File.separatorChar + "files" + File.separatorChar + CRASH_FILE_NAME;
        }
        isPrintInfo();
        return CRASH_FILE_PATH;
    }

    public static final String getAppCrashFilePath2(Context context) {
        if (context != null && APP_PATH == null) {
            APP_PATH = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
        }
        if (CRASH_FILE_PATH == null) {
            if (APP_PATH == null) {
                APP_PATH = getAppFilesPath(context);
            }
            isPrintInfo();
            if (APP_PATH != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(APP_PATH);
                sb.append(File.separatorChar);
                sb.append(CRASH_FILE_NAME);
                return StringBuilderCache.release(sb);
            }
            return null;
        }
        isPrintInfo();
        return CRASH_FILE_PATH;
    }

    public static final String getAppCrashFileStorePath(Context context) {
        if (context != null && APP_PATH == null) {
            APP_PATH = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context.getApplicationContext()).getAbsolutePath();
        }
        if (CRASH_FILE_PATH == null) {
            if (APP_PATH == null) {
                APP_PATH = getAppFilesPath(context);
            }
            isPrintInfo();
            if (APP_PATH != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(APP_PATH);
                sb.append(File.separatorChar);
                sb.append(CRASH_FILE_NAME);
                return StringBuilderCache.release(sb);
            }
            return null;
        }
        isPrintInfo();
        return CRASH_FILE_PATH;
    }

    public static String getPlayerLibraryPath(Context context) {
        if (APP_PATH == null || context != null) {
            APP_PATH = getAppFilesPath(context);
        }
        if (APP_PATH == null && LIBRARY_DIR == null) {
            return null;
        }
        String str = LIBRARY_DIR;
        if (str != null) {
            if (str.endsWith(String.valueOf(File.separatorChar))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIBRARY_DIR);
                sb.append(PLAYER_LIBRARY_NAME);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIBRARY_DIR);
            sb2.append(File.separatorChar);
            sb2.append(PLAYER_LIBRARY_NAME);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(APP_PATH);
        sb3.append(File.separatorChar);
        sb3.append(PLAYER_LIBRARY_NAME);
        return StringBuilderCache.release(sb3);
    }

    public static final String getPlugerCrashFilePath(Context context) {
        return APP_PATH + File.separatorChar + "plugins" + File.separatorChar + "com.ss.ttm" + File.separatorChar + "data" + File.separatorChar + "files" + File.separatorChar + CRASH_FILE_NAME;
    }

    public static final void setValue(int i, boolean z) {
        setValue(i, z ? 1 : 0);
    }

    public static final long getValue(int i, long j) {
        C1780890wKq c1780890wKq = KEYS.get(Integer.valueOf(i));
        if (c1780890wKq != null && (c1780890wKq instanceof C1780870wKo)) {
            return ((C1780870wKo) c1780890wKq).LIZ;
        }
        return j;
    }

    public static final boolean getValue(int i, boolean z) {
        C1780890wKq c1780890wKq = KEYS.get(Integer.valueOf(i));
        if (c1780890wKq != null && (c1780890wKq instanceof C1780860wKn)) {
            if (((C1780860wKn) c1780890wKq).LIZ == 1) {
                return true;
            }
            return false;
        }
        return z;
    }

    public static final void setValue(int i, long j) {
        ConcurrentHashMap<Integer, C1780890wKq> concurrentHashMap = KEYS;
        C1780890wKq c1780890wKq = concurrentHashMap.get(Integer.valueOf(i));
        if (c1780890wKq != null) {
            if (c1780890wKq instanceof C1780870wKo) {
                ((C1780870wKo) c1780890wKq).LIZ = j;
                return;
            }
            concurrentHashMap.remove(Integer.valueOf(i));
        }
        concurrentHashMap.put(Integer.valueOf(i), new C1780870wKo(i, j));
    }

    public static final int getValue(int i, int i2) {
        C1780890wKq c1780890wKq = KEYS.get(Integer.valueOf(i));
        if (c1780890wKq != null && (c1780890wKq instanceof C1780860wKn)) {
            return ((C1780860wKn) c1780890wKq).LIZ;
        }
        return i2;
    }

    public static final void setValue(int i, String str) {
        ConcurrentHashMap<Integer, C1780890wKq> concurrentHashMap = KEYS;
        C1780890wKq c1780890wKq = concurrentHashMap.get(Integer.valueOf(i));
        if (c1780890wKq != null) {
            if (c1780890wKq instanceof C1780880wKp) {
                ((C1780880wKp) c1780890wKq).LIZ = str;
                return;
            }
            concurrentHashMap.remove(Integer.valueOf(i));
        }
        concurrentHashMap.put(Integer.valueOf(i), new C1780880wKp(i, str));
    }

    public static final String getValue(int i, String str) {
        if (i == 17) {
            return CRASH_FILE_NAME;
        }
        C1780890wKq c1780890wKq = KEYS.get(Integer.valueOf(i));
        if (c1780890wKq != null && (c1780890wKq instanceof C1780880wKp)) {
            return ((C1780880wKp) c1780890wKq).LIZ;
        }
        return str;
    }

    public static final void setValue(int i, int i2) {
        ConcurrentHashMap<Integer, C1780890wKq> concurrentHashMap = KEYS;
        C1780890wKq c1780890wKq = concurrentHashMap.get(Integer.valueOf(i));
        if (c1780890wKq != null) {
            if (c1780890wKq instanceof C1780860wKn) {
                if (i == 2 && getValue(6, false)) {
                    return;
                }
                ((C1780860wKn) c1780890wKq).LIZ = i2;
                return;
            }
            concurrentHashMap.remove(Integer.valueOf(i));
        }
        concurrentHashMap.put(Integer.valueOf(i), new C1780860wKn(i, i2));
    }

    public static final boolean moveFile(String str, String str2, boolean z) {
        return copyFile(str, str2, z, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00bd: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:69:0x00c5 (LINE:67502269), block:B:65:0x00bd */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public static final boolean copyFile(String str, String str2, boolean z, boolean z2) throws IOException {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        File file = new File(str2);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        ?? th = new File(str);
        if (th.exists()) {
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(str));
            }
        } else if (!th.getParentFile().exists() && !th.getParentFile().mkdirs()) {
            return false;
        }
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                e = e2;
                fileInputStream = null;
                fileOutputStream2 = null;
            } catch (IOException e3) {
                e = e3;
                fileInputStream = null;
                fileOutputStream2 = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
        try {
            fileOutputStream2 = new FileOutputStream((File) th);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream2.write(bArr, 0, i);
                }
                fileOutputStream2.close();
                fileInputStream.close();
                if (z2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
                try {
                    fileOutputStream2.close();
                    fileInputStream.close();
                    return true;
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return true;
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                        return false;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                    return false;
                }
                return false;
            } catch (IOException e7) {
                e = e7;
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/IOException", ProfileManager.VERSION);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e8) {
                        CatcherTrace.reportThrowable(e8, "c.s.ttm2.pl.TTPlayerConfiger", "copfi", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                        return false;
                    }
                }
                if (fileInputStream != null) {
                    fileInputStream.close();
                    return false;
                }
                return false;
            }
        } catch (FileNotFoundException e9) {
            e = e9;
            fileOutputStream2 = null;
        } catch (IOException e10) {
            e = e10;
            fileOutputStream2 = null;
        } catch (Throwable th4) {
            th = th4;
            if (fileInputStream != null) {
                fileInputStream.close();
                throw th;
            }
            throw th;
        }
    }
}
