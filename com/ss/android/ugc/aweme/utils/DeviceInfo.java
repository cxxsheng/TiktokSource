package com.ss.android.ugc.aweme.utils;

import X.C222900mm;
import X.C442980HIn;
import X.C468520IIt;
import X.C468530IIu;
import X.C468540IIv;
import X.InterfaceC222800ml;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes3.dex */
public class DeviceInfo {
    public static final C442980HIn LIZ = new FileFilter() { // from class: X.0HIn
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            String name = file.getName();
            if (!name.startsWith("cpu")) {
                return false;
            }
            for (int i = 3; i < name.length(); i++) {
                if (!Character.isDigit(name.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    };

    public static long LIZJ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1179564561);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static long LIZLLL(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104015, statFs)) {
            return statFs.getBlockCountLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104015, statFs, objArr)) {
            return statFs.getBlockCountLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1048317290);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long blockCountLong = statFs.getBlockCountLong();
        heliosApiHook.postInvoke(104015, "android/os/StatFs", "getBlockCountLong", statFs, objArr, Long.valueOf(blockCountLong), extraInfo, true);
        return blockCountLong;
    }

    public static long getAvailableInternalStorageSize() {
        if (Environment.getDataDirectory() != null) {
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                return statFs.getBlockSizeLong() * LIZJ(statFs);
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    public static long getTotalInternalStorageSize() {
        if (Environment.getDataDirectory() != null) {
            try {
                StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
                return statFs.getBlockSizeLong() * LIZLLL(statFs);
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    public static int LJIIJJI() throws Throwable {
        FileInputStream fileInputStream;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/limits");
            fileInputStream = new FileInputStream(StringBuilderCache.release(sb));
            try {
                try {
                    int iLJJ = LJJ("Max open files", fileInputStream);
                    LIZIZ(fileInputStream);
                    return iLJJ;
                } catch (Exception e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LIZIZ(fileInputStream);
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                LIZIZ(fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    public static int LJIILIIL() {
        int length = -1;
        try {
            int iLJIIIIZZ = LJIIIIZZ("/sys/devices/system/cpu/possible");
            if (iLJIIIIZZ == -1) {
                iLJIIIIZZ = LJIIIIZZ("/sys/devices/system/cpu/present");
            }
            if (iLJIIIIZZ == -1) {
                length = new File("/sys/devices/system/cpu/").listFiles(LIZ).length;
                return length;
            }
            return iLJIIIIZZ;
        } catch (NullPointerException | SecurityException unused) {
            return length;
        }
    }

    public static int LJIILL() throws Throwable {
        FileInputStream fileInputStream;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/status");
            fileInputStream = new FileInputStream(StringBuilderCache.release(sb));
            try {
                try {
                    int iLJJ = LJJ("Threads", fileInputStream);
                    LIZIZ(fileInputStream);
                    return iLJJ;
                } catch (Exception e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LIZIZ(fileInputStream);
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                LIZIZ(fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    public static int LJIJJ() throws Throwable {
        FileInputStream fileInputStream;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/status");
            fileInputStream = new FileInputStream(StringBuilderCache.release(sb));
            try {
                try {
                    int iLJJ = LJJ("VmPeak", fileInputStream);
                    LIZIZ(fileInputStream);
                    return iLJJ;
                } catch (Exception e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LIZIZ(fileInputStream);
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                LIZIZ(fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    public static int LJIJJLI() throws Throwable {
        FileInputStream fileInputStream;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/status");
            fileInputStream = new FileInputStream(StringBuilderCache.release(sb));
            try {
                try {
                    int iLJJ = LJJ("VmSize", fileInputStream);
                    LIZIZ(fileInputStream);
                    return iLJJ;
                } catch (Exception e) {
                    e = e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    LIZIZ(fileInputStream);
                    return -1;
                }
            } catch (Throwable th) {
                th = th;
                LIZIZ(fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.String[]] */
    public static String LJIIIZ() throws Throwable {
        BufferedReader bufferedReader = null;
        ?? Split = 0;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new FileReader("/proc/cpuinfo"));
                while (true) {
                    try {
                        String line = bufferedReader3.readLine();
                        if (line != null) {
                            if (line.contains(Constants.COLON_SEPARATOR)) {
                                Split = line.split(Constants.COLON_SEPARATOR);
                                if (Split[0].contains("Hardware")) {
                                    ?? r0 = Split[1];
                                    LIZIZ(bufferedReader3);
                                    return r0;
                                }
                            }
                        } else {
                            LIZIZ(bufferedReader3);
                            bufferedReader = Split;
                            break;
                        }
                    } catch (IOException e) {
                        e = e;
                        bufferedReader2 = bufferedReader3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        LIZIZ(bufferedReader2);
                        bufferedReader = bufferedReader2;
                        return Build.HARDWARE;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader3;
                        LIZIZ(bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    public static C468530IIu LJIILLIIL() {
        int length;
        File[] fileArrListFiles;
        C468530IIu c468530IIu = new C468530IIu();
        try {
            c468530IIu.LIZ = LJIJJ();
            c468530IIu.LIZIZ = LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(Process.myPid());
            sb.append("/fd");
            File file = new File(StringBuilderCache.release(sb));
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                length = fileArrListFiles.length;
            } else {
                length = -1;
            }
            c468530IIu.LIZLLL = length;
            c468530IIu.LJ = LJIILL();
            c468530IIu.LIZJ = LJIIJJI();
            return c468530IIu;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void LIZIZ(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static C468540IIv LJIIL(Context context) {
        C468540IIv c468540IIv = new C468540IIv();
        c468540IIv.LIZ = LJIJ(context);
        c468540IIv.LIZIZ = LJII(context);
        return c468540IIv;
    }

    public static int LJIJI(Context context) {
        try {
            return ((ActivityManager) context.getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPss();
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int LJIL(Context context) {
        try {
            if ((context.getApplicationInfo().flags & 262144) != 262144) {
                return 0;
            }
            return 1;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        }
    }

    public static boolean LIZ(String str) {
        boolean z = false;
        Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = null;
        try {
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), str);
            if (new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream())).readLine() != null) {
                z = true;
            }
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            return z;
        } catch (Exception unused) {
            if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            }
            return false;
        } catch (Throwable th) {
            if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec != null) {
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            }
            throw th;
        }
    }

    public static long LJI(Context context) {
        if (Environment.getDataDirectory() != null) {
            try {
                StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
                long blockSizeLong = statFs.getBlockSizeLong() * LIZJ(statFs);
                if (blockSizeLong != -1) {
                    return blockSizeLong;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    public static long LJIIJ(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = LJIIJ(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static long LJIIZILJ(Context context) {
        if (Environment.getDataDirectory() != null) {
            try {
                StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
                long blockSizeLong = statFs.getBlockSizeLong() * LIZLLL(statFs);
                if (blockSizeLong != -1) {
                    return blockSizeLong;
                }
            } catch (IllegalArgumentException unused) {
            }
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [long] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static long LJII(Context context) throws Throwable {
        ?? LJJ;
        FileInputStream fileInputStream;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.availMem;
            LJJ = j;
            if (j != -1) {
                return j;
            }
        } else {
            LJJ = -1;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/meminfo");
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            LJJ = LJJ("MemAvailable", fileInputStream);
            long j2 = 1024 * ((long) LJJ);
            LIZIZ(fileInputStream);
            return j2;
        } catch (Exception unused2) {
            fileInputStream2 = fileInputStream;
            LIZIZ(fileInputStream2);
            return LJJ;
        } catch (Throwable th2) {
            th = th2;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    public static int LJIIIIZZ(String str) throws IOException {
        FileInputStream fileInputStream;
        int iIntValue = -1;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (IOException unused) {
            if (0 != 0) {
            }
            return -1;
        }
        try {
            String line = new BufferedReader(new InputStreamReader(fileInputStream)).readLine();
            if (line != null && line.matches("0-[\\d]+$")) {
                iIntValue = Integer.valueOf(line.substring(2)).intValue() + 1;
            }
            try {
                fileInputStream.close();
                return iIntValue;
            } catch (IOException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iIntValue;
            }
        } catch (IOException unused2) {
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                return -1;
            } catch (IOException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return -1;
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
                throw th;
            } catch (IOException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7, types: [long] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public static long LJIJ(Context context) throws Throwable {
        ?? LJJ;
        FileInputStream fileInputStream;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            LJJ = j;
            if (j != -1) {
                return j;
            }
        } else {
            LJJ = -1;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/meminfo");
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
            fileInputStream = null;
        }
        try {
            LJJ = LJJ("MemTotal", fileInputStream);
            long j2 = 1024 * ((long) LJJ);
            LIZIZ(fileInputStream);
            return j2;
        } catch (Exception unused2) {
            fileInputStream2 = fileInputStream;
            LIZIZ(fileInputStream2);
            return LJJ;
        } catch (Throwable th2) {
            th = th2;
            LIZIZ(fileInputStream);
            throw th;
        }
    }

    public static long LJFF(Context context) {
        if (context == null) {
            return -1L;
        }
        int i = C222900mm.LIZ;
        int i2 = InterfaceC222800ml.LIZ;
        long jLJIIJ = 0;
        if (i2 != -1) {
            if ((System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(context, "device_info_sp", 0).getLong("last_save_app_storage_size_time", 0L)) / 86400000 <= i2) {
                long j = KevaSpAopHook.getSharedPreferences(context, "device_info_sp", 0).getLong("last_app_storage_size", -1L);
                if (j != -1) {
                    return j;
                }
            }
        }
        try {
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                LJJI(-1L, context);
                return -1L;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/data/data/");
            sb.append(packageName);
            File file = new File(StringBuilderCache.release(sb));
            if (!file.exists()) {
                LJJI(-1L, context);
                return -1L;
            }
            long jLJIIJ2 = LJIIJ(file);
            File file2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).getParent());
            if (file2.exists()) {
                jLJIIJ = LJIIJ(file2);
            }
            long j2 = jLJIIJ2 + jLJIIJ;
            LJJI(j2, context);
            return j2;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LJJI(-1L, context);
            return -1L;
        }
    }

    public static C468520IIt LJIILJJIL(Context context) {
        File[] fileArrListFiles;
        C468520IIt c468520IIt = new C468520IIt();
        c468520IIt.LJ = LJFF(context);
        c468520IIt.LIZ = LJI(context);
        c468520IIt.LIZJ = getAvailableInternalStorageSize();
        c468520IIt.LIZIZ = LJIIZILJ(context);
        c468520IIt.LIZLLL = getTotalInternalStorageSize();
        c468520IIt.LJFF = LJIL(context);
        long jLJIIJ = -1;
        if (context != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
                sb.append("/shortvideo");
                File file = new File(StringBuilderCache.release(sb));
                if (file.exists()) {
                    jLJIIJ = LJIIJ(file);
                }
            } catch (Throwable unused) {
            }
        }
        c468520IIt.LJI = jLJIIJ;
        int length = -1;
        if (context != null) {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).getAbsolutePath());
                sb2.append("/g-house");
                File file2 = new File(StringBuilderCache.release(sb2));
                if (file2.exists() && (fileArrListFiles = file2.listFiles()) != null) {
                    length = fileArrListFiles.length;
                }
            } catch (Throwable unused2) {
            }
        }
        c468520IIt.LJII = length;
        return c468520IIt;
    }

    public static void LJJI(long j, Context context) {
        if (context == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "device_info_sp", 0).edit();
        editorEdit.putLong("last_app_storage_size", j);
        editorEdit.putLong("last_save_app_storage_size_time", System.currentTimeMillis());
        editorEdit.commit();
    }

    public static int LJ(byte[] bArr, int i) {
        byte b;
        while (i < bArr.length && (b = bArr[i]) != 10) {
            if (Character.isDigit(b)) {
                int i2 = i + 1;
                while (i2 < bArr.length && Character.isDigit(bArr[i2])) {
                    i2++;
                }
                return Integer.parseInt(new String(bArr, 0, i, i2 - i));
            }
            i++;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0035, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001b A[Catch: IOException | NumberFormatException -> 0x0038, TryCatch #0 {IOException | NumberFormatException -> 0x0038, blocks: (B:3:0x0005, B:5:0x000c, B:12:0x001b, B:14:0x0025, B:16:0x002d, B:18:0x0032, B:19:0x0035, B:9:0x0016), top: B:22:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016 A[Catch: IOException | NumberFormatException -> 0x0038, TryCatch #0 {IOException | NumberFormatException -> 0x0038, blocks: (B:3:0x0005, B:5:0x000c, B:12:0x001b, B:14:0x0025, B:16:0x002d, B:18:0x0032, B:19:0x0035, B:9:0x0016), top: B:22:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LJJ(java.lang.String r8, java.io.FileInputStream r9) throws java.io.IOException {
        /*
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r0]
            r6 = -1
            int r5 = r9.read(r7)     // Catch: java.lang.Throwable -> L38
            r4 = 0
        La:
            if (r4 >= r5) goto L38
            r1 = r7[r4]     // Catch: java.lang.Throwable -> L38
            r0 = 10
            if (r1 == r0) goto L16
            if (r4 != 0) goto L35
            if (r1 != r0) goto L18
        L16:
            int r4 = r4 + 1
        L18:
            r3 = r4
        L19:
            if (r3 >= r5) goto L35
            int r2 = r3 - r4
            r1 = r7[r3]     // Catch: java.lang.Throwable -> L38
            char r0 = r8.charAt(r2)     // Catch: java.lang.Throwable -> L38
            if (r1 != r0) goto L35
            int r0 = r8.length()     // Catch: java.lang.Throwable -> L38
            int r0 = r0 + (-1)
            if (r2 != r0) goto L32
            int r0 = LJ(r7, r3)     // Catch: java.lang.Throwable -> L38
            return r0
        L32:
            int r3 = r3 + 1
            goto L19
        L35:
            int r4 = r4 + 1
            goto La
        L38:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.utils.DeviceInfo.LJJ(java.lang.String, java.io.FileInputStream):int");
    }
}
