package com.bytedance.apm.util;

import X.C0HPT;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.system.Os;
import android.system.OsConstants;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class CommonMonitorUtil {
    public static int sCpuCoreNum;
    public static Map<String, Integer> affectedCpuMap = new HashMap(3);
    public static long sClkTck = -1;
    public static int isSysProcCanRead = 0;
    public static long sMaxMemory = -1;

    public static int com_bytedance_apm_util_CommonMonitorUtil_1465872410_android_os_StatFs_getBlockCount(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104014, statFs)) {
            return statFs.getBlockCount();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104014, statFs, objArr)) {
            return statFs.getBlockCount();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1465872410);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int blockCount = statFs.getBlockCount();
        heliosApiHook.postInvoke(104014, "android/os/StatFs", "getBlockCount", statFs, objArr, Integer.valueOf(blockCount), extraInfo, true);
        return blockCount;
    }

    public static long com_bytedance_apm_util_CommonMonitorUtil_1465872410_android_os_StatFs_getTotalBytes(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104021, statFs)) {
            return statFs.getTotalBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
            return statFs.getTotalBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(1465872410);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long totalBytes = statFs.getTotalBytes();
        heliosApiHook.postInvoke(104021, "android/os/StatFs", "getTotalBytes", statFs, objArr, Long.valueOf(totalBytes), extraInfo, true);
        return totalBytes;
    }

    public static int getMyPid() {
        return Process.myPid();
    }

    public static long getDiskTotalSize() {
        return getExternalStorageSize() + getFileTotalSize(Environment.getRootDirectory());
    }

    public static long getExternalStorageSize() {
        try {
            if ("mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
                return getFileTotalSize(FileUtils.getExternalRootDir(ApmContext.getContext()));
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getExternalStorageSize", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static long getRuntimeMaxMemory() {
        if (sMaxMemory == -1) {
            try {
                sMaxMemory = Runtime.getRuntime().maxMemory();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getRuntimeMaxMemory", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return sMaxMemory;
    }

    public static boolean isProcStatCanRead() {
        int i = isSysProcCanRead;
        if (i == 0) {
            File file = new File("/proc/stat");
            if (file.exists() && file.canRead()) {
                isSysProcCanRead = 1;
                return true;
            }
            isSysProcCanRead = 2;
            return false;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    public static long getAppCPUTime() {
        BufferedReader bufferedReader;
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader2 = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
        } catch (Throwable th) {
            th = th;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            String[] strArrSplit = line.split(" ");
            long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
            C0HPT.LIZ(bufferedReader);
            return j;
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "gappcputi", "java/lang/Throwable", ProfileManager.VERSION);
            C0HPT.LIZ(bufferedReader2);
            return -1L;
        }
    }

    public static long getAppCpuActiveTime() throws Throwable {
        int iMyPid = Process.myPid();
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(iMyPid);
            sb.append("/stat");
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
            try {
                String line = bufferedReader2.readLine();
                bufferedReader2.close();
                String[] strArrSplit = line.split(" ");
                long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]);
                C0HPT.LIZ(bufferedReader2);
                return j;
            } catch (Exception e) {
                e = e;
                bufferedReader = bufferedReader2;
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getAppCpuActiveTime", "java/lang/Exception", ProfileManager.VERSION);
                C0HPT.LIZ(bufferedReader);
                return -1L;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                C0HPT.LIZ(bufferedReader);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static synchronized int getCpuCoreNum() {
        int i = sCpuCoreNum;
        if (i != 0) {
            return i;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"), 50);
            int i2 = 0;
            while (true) {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.startsWith("processor")) {
                            i2++;
                        }
                    } catch (Throwable th) {
                        bufferedReader.close();
                        throw th;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.apm.uti.com39", "getCpuCoreNum", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            bufferedReader.close();
            sCpuCoreNum = i2;
            return sCpuCoreNum;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static long getIdleCPUTime() throws Throwable {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
        } catch (Exception e) {
            e = e;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            bufferedReader = null;
        }
        try {
            String line = bufferedReader.readLine();
            bufferedReader.close();
            long j = Long.parseLong(line.split(" ")[5]);
            C0HPT.LIZ(bufferedReader);
            return j;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getIdleCPUTime", "java/lang/Exception", ProfileManager.VERSION);
            C0HPT.LIZ(bufferedReader);
            return -1L;
        } catch (Throwable th2) {
            th = th2;
            C0HPT.LIZ(bufferedReader);
            throw th;
        }
    }

    public static long getTotalCPUTime() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                String[] strArrSplit = line.split(" ");
                long j = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
                C0HPT.LIZ(bufferedReader);
                return j;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "gtotcputi", "java/lang/Throwable", ProfileManager.VERSION);
                C0HPT.LIZ(bufferedReader);
                return -1L;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public static long getTotalCPUTimeByTimeInStat() {
        BufferedReader bufferedReader;
        int i = sCpuCoreNum;
        if (i == 0) {
            i = 128;
        }
        long j = -1;
        for (int i2 = 0; i2 < i; i2++) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/sys/devices/system/cpu/cpu");
                    sb.append(i2);
                    sb.append("/cpufreq/stats/time_in_state");
                    bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)), 50);
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null || line.isEmpty()) {
                                    break;
                                }
                                String[] strArrSplit = line.split("\\s+");
                                if (strArrSplit.length == 2) {
                                    j += Long.parseLong(strArrSplit[1]);
                                }
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                IOUtils.LIZ(bufferedReader2);
                                throw th;
                            }
                        } catch (FileNotFoundException e) {
                            e = e;
                            bufferedReader2 = bufferedReader;
                            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getTotalCPUTimeByTimeInStat", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            sCpuCoreNum = i2;
                            IOUtils.LIZ(bufferedReader2);
                            return j;
                        } catch (IOException e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getTotalCPUTimeByTimeInStat", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            IOUtils.LIZ(bufferedReader);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
            } catch (IOException e4) {
                e = e4;
                bufferedReader = null;
            }
            IOUtils.LIZ(bufferedReader);
        }
        return j;
    }

    public static long getVmSize() {
        try {
            String[] strArrSplit = getStringFromFile(String.format("/proc/%s/status", Integer.valueOf(getMyPid()))).trim().split("\n");
            for (String str : strArrSplit) {
                if (str.startsWith("VmSize")) {
                    Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+").matcher(str);
                    if (matcher.find()) {
                        return Long.parseLong(matcher.group());
                    }
                }
            }
            if (strArrSplit.length > 12) {
                Matcher matcher2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\d+").matcher(strArrSplit[12]);
                if (matcher2.find()) {
                    return Long.parseLong(matcher2.group());
                }
            }
            return -1L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "gvmsi", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static long getTotalCPUTimeByPolicyTimeInState() {
        File file;
        File[] fileArrListFiles;
        int iIntValue;
        long j = -1;
        try {
            file = new File("/sys/devices/system/cpu/cpufreq");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "gtotcputibpoltiinsta1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (!file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return -1L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2 != null) {
                if (affectedCpuMap.get(file2.getName()) == null) {
                    File file3 = new File(file2, "/affected_cpus");
                    if (file3.exists()) {
                        String line = new BufferedReader(new FileReader(file3), 50).readLine();
                        if (line != null) {
                            iIntValue = line.split(" ").length;
                            if (iIntValue != 0) {
                                affectedCpuMap.put(file2.getName(), Integer.valueOf(iIntValue));
                            }
                        } else {
                            iIntValue = 0;
                        }
                    }
                } else {
                    iIntValue = affectedCpuMap.get(file2.getName()).intValue();
                }
                File file4 = new File(file2, "/stats/time_in_state");
                if (file4.exists()) {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file4), 50);
                    while (true) {
                        String line2 = bufferedReader.readLine();
                        if (line2 == null || line2.isEmpty()) {
                            break;
                        }
                        String[] strArrSplit = line2.split("\\s+");
                        if (strArrSplit.length == 2) {
                            j += Long.parseLong(strArrSplit[1]) * iIntValue;
                        }
                    }
                }
            }
        }
        return j;
    }

    public static int getAPPMemLimit(Context context) {
        ActivityManager activityManager;
        if (context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return -1;
        }
        return activityManager.getMemoryClass();
    }

    public static long getFileTotalSize(File file) {
        try {
            return com_bytedance_apm_util_CommonMonitorUtil_1465872410_android_os_StatFs_getTotalBytes(new StatFs(file.getPath()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "getFileTotalSize", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static long getFreeMemory(Context context) {
        if (context == null) {
            return -1L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return -1L;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem / 1024;
    }

    public static long getScClkTck(long j) {
        if (sClkTck == -1) {
            long jSysconf = Os.sysconf(OsConstants._SC_CLK_TCK);
            if (jSysconf > 0) {
                j = jSysconf;
            }
            sClkTck = j;
        }
        return sClkTck;
    }

    public static String getStringFromFile(String str) throws Throwable {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(new File(str));
            try {
                String strConvertStreamToString = convertStreamToString(fileInputStream);
                fileInputStream.close();
                return strConvertStreamToString;
            } catch (Throwable th) {
                th = th;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
    }

    public static long getTotalMemory(Context context) {
        if (context == null) {
            return -1L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return -1L;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem / 1024;
    }

    public static String convertStreamToString(InputStream inputStream) throws Throwable {
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                try {
                    String line = bufferedReader2.readLine();
                    if (line != null) {
                        sb.append(line);
                        sb.append('\n');
                    } else {
                        bufferedReader2.close();
                        return sb.toString();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static long getFileDirSize(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = getFileDirSize(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static long fromLibcore(long j) throws IllegalAccessException, IllegalArgumentException {
        try {
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.io.OsConstants").getField("_SC_CLK_TCK").getInt(null);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.io.Libcore");
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("libcore.io.Os");
            return ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod("sysconf", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("os").get(null), new Object[]{Integer.valueOf(i)})).longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "flib2", "java/lang/Exception", ProfileManager.VERSION);
            return j;
        }
    }

    public static long getUsedCacheSize(Context context) {
        long fileDirSize;
        if (context == null) {
            return -1L;
        }
        try {
            if (TextUtils.isEmpty(context.getPackageName())) {
                return -1L;
            }
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            long fileDirSize2 = 0;
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
                fileDirSize = getFileDirSize(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir);
            } else {
                fileDirSize = 0;
            }
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(ApmContext.getContext());
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.exists()) {
                fileDirSize2 = getFileDirSize(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
            }
            return fileDirSize + fileDirSize2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "getUsedCacheSize", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static long getUsedStorageSize(Context context) {
        long fileDirSize;
        if (context == null) {
            return -1L;
        }
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
            if (!file.exists()) {
                return -1L;
            }
            long fileDirSize2 = getFileDirSize(file);
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                return -1L;
            }
            File parentFile = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getParentFile();
            if (parentFile.exists()) {
                fileDirSize = getFileDirSize(parentFile);
            } else {
                fileDirSize = 0;
            }
            return fileDirSize2 + fileDirSize;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm.uti.com39", "getUsedStorageSize", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public static Pair<Long, Long> getTrafficBytes(Context context) throws NumberFormatException {
        int iMyUid = Process.myUid();
        Iterator<String> it = TrafficUtils.readFile2List(new File("/proc/net/xt_qtaguid/stats"), "utf-8").iterator();
        long j = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split(" ");
            try {
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getTrafficBytes", "java/lang/NumberFormatException", ProfileManager.VERSION);
            }
            if (strArrSplit.length > 7) {
                if (iMyUid == Integer.parseInt(strArrSplit[3])) {
                    long j6 = Long.parseLong(strArrSplit[5]);
                    long j7 = Long.parseLong(strArrSplit[7]);
                    if (Long.valueOf(strArrSplit[4]).longValue() == j) {
                        j4 += j6;
                        j5 += j7;
                    } else {
                        j2 += j6;
                        j3 += j7;
                    }
                }
                j = 0;
            }
        }
        long j8 = j2 + j3;
        long j9 = j4 + j5;
        if (j8 < j) {
            j8 = 0;
        }
        if (j9 >= j) {
            j = j9;
        }
        return new Pair<>(Long.valueOf(j8), Long.valueOf(j));
    }

    public static Debug.MemoryInfo getPidMemoryInfo(int i, Context context) {
        if (context == null) {
            return null;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return null;
            }
            return activityManager.getProcessMemoryInfo(new int[]{i})[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getPidMemoryInfo", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static int getPidMemorySize(int i, Context context) {
        if (context == null) {
            return -1;
        }
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager == null) {
                return -1;
            }
            return activityManager.getProcessMemoryInfo(new int[]{i})[0].dalvikPss;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "getPidMemorySize", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static void getMemMonitorInfo(JSONObject jSONObject, Context context, int i) throws JSONException {
        ActivityManager activityManager;
        if (jSONObject == null || context == null || (activityManager = (ActivityManager) context.getSystemService("activity")) == null) {
            return;
        }
        Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{i});
        try {
            jSONObject.put("total_mem", getTotalMemory(context));
            jSONObject.put("mem_class", getAPPMemLimit(context));
            jSONObject.put("dalvik_used_mem", processMemoryInfo[0].dalvikPss / 1024);
            jSONObject.put("native_heap_size", processMemoryInfo[0].nativePss / 1024);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.com39", "gmem3moi", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
