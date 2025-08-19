package com.ss.android.ugc.effectmanager.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class DeviceUtil {
    public static final Map<String, Object> cachedMap = new ConcurrentHashMap();

    public static class MemoryInfo {
        public long availableSize;
        public long totalSize;

        public long getAvailableSize() {
            return this.availableSize;
        }

        public long getTotalSize() {
            return this.totalSize;
        }
    }

    public static String getCpuModel() {
        Map<String, Object> map = cachedMap;
        Object obj = map.get("cache_key_cpu_model");
        if (obj != null) {
            return (String) obj;
        }
        String cpuModelInternal = getCpuModelInternal();
        map.put("cache_key_cpu_model", cpuModelInternal);
        return cpuModelInternal;
    }

    public static synchronized String getCpuModelInternal() {
        BufferedReader bufferedReader = null;
        try {
            try {
                if (new File("/proc/cpuinfo").exists()) {
                    BufferedReader bufferedReader2 = new BufferedReader(new FileReader("/proc/cpuinfo"));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line != null) {
                                if (line.contains(Constants.COLON_SEPARATOR)) {
                                    String[] strArrSplit = line.split(Constants.COLON_SEPARATOR);
                                    if (strArrSplit[0].contains("Hardware")) {
                                        String str = strArrSplit[1];
                                        closeSafety(bufferedReader2);
                                        return str;
                                    }
                                }
                            } else {
                                bufferedReader = bufferedReader2;
                                break;
                            }
                        } catch (Exception e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.dev1", "getCpuModelInternal", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            closeSafety(bufferedReader);
                            return Build.HARDWARE;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            closeSafety(bufferedReader);
                            throw th;
                        }
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
            closeSafety(bufferedReader);
            return Build.HARDWARE;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void closeSafety(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.dev1", "closeSafety", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static MemoryInfo getMemoryInfo(Context context) {
        Map<String, Object> map = cachedMap;
        Object obj = map.get("cache_key_memory_info");
        if (obj != null) {
            return (MemoryInfo) obj;
        }
        MemoryInfo memoryInfoInternal = getMemoryInfoInternal(context);
        map.put("cache_key_memory_info", memoryInfoInternal);
        return memoryInfoInternal;
    }

    public static MemoryInfo getMemoryInfoInternal(Context context) {
        MemoryInfo memoryInfo = new MemoryInfo();
        memoryInfo.totalSize = getTotalMemory(context);
        memoryInfo.availableSize = getAvailableMemory(context);
        return memoryInfo;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(2:32|3)|(3:5|(1:7)|21)(1:10)|11|28|12|30|13|19|20|21|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|32|3|(3:5|(1:7)|21)(1:10)|11|28|12|30|13|19|20|21|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.eff2.com.ut.dev1", "getAvailableMemory", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004b, code lost:
    
        r4 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long getAvailableMemory(android.content.Context r11) throws java.lang.Throwable {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Exception"
            java.lang.String r6 = "getAvailableMemory"
            java.lang.String r5 = "c.s.a.u.eff2.com.ut.dev1"
            r9 = -1
            android.app.ActivityManager$MemoryInfo r1 = new android.app.ActivityManager$MemoryInfo     // Catch: java.lang.Exception -> L23
            r1.<init>()     // Catch: java.lang.Exception -> L23
            java.lang.String r0 = "activity"
            java.lang.Object r0 = r11.getSystemService(r0)     // Catch: java.lang.Exception -> L23
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0     // Catch: java.lang.Exception -> L23
            if (r0 == 0) goto L27
            r0.getMemoryInfo(r1)     // Catch: java.lang.Exception -> L23
            long r2 = r1.availMem     // Catch: java.lang.Exception -> L23
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 != 0) goto L47
            goto L29
        L23:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
        L27:
            r2 = -1
        L29:
            r1 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4a
            java.lang.String r0 = "/proc/meminfo"
            r4.<init>(r0)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4a
            java.lang.String r0 = "MemAvailable"
            int r0 = parseFileForValue(r0, r4)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L48
            goto L40
        L38:
            r0 = move-exception
            goto L3c
        L3a:
            r0 = move-exception
            r4 = r1
        L3c:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L48
            goto L44
        L40:
            long r2 = (long) r0     // Catch: java.lang.Throwable -> L48
            r0 = 1024(0x400, double:5.06E-321)
            long r2 = r2 * r0
        L44:
            closeSafety(r4)
        L47:
            return r2
        L48:
            r0 = move-exception
            goto L4c
        L4a:
            r0 = move-exception
            r4 = r1
        L4c:
            closeSafety(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.utils.DeviceUtil.getAvailableMemory(android.content.Context):long");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.Closeable] */
    public static long getTotalMemory(Context context) throws Throwable {
        long fileForValue;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        ActivityManager.MemoryInfo memoryInfo;
        ActivityManager activityManager;
        ?? r4 = -1;
        try {
            memoryInfo = new ActivityManager.MemoryInfo();
            activityManager = (ActivityManager) context.getSystemService("activity");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.dev1", "gtotmem2", "java/lang/Exception", ProfileManager.VERSION);
        }
        try {
            try {
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                    fileForValue = memoryInfo.totalMem;
                    if (fileForValue == -1) {
                    }
                    return fileForValue;
                }
                fileForValue = -1;
                if (new File("/proc/meminfo").exists()) {
                    fileInputStream2 = new FileInputStream("/proc/meminfo");
                    try {
                        fileForValue = parseFileForValue("MemTotal", fileInputStream2) * 1024;
                        fileInputStream = fileInputStream2;
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.com.ut.dev1", "gtotmem2", "java/lang/Exception", ProfileManager.VERSION);
                        closeSafety(fileInputStream2);
                        return fileForValue;
                    }
                }
                closeSafety(fileInputStream);
                return fileForValue;
            } catch (Throwable th) {
                th = th;
                closeSafety(r4);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            r4 = 0;
            closeSafety(r4);
            throw th;
        }
        fileInputStream = null;
    }

    public static int extractValue(byte[] bArr, int i) {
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

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003b, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021 A[Catch: NumberFormatException -> 0x003e, IOException -> 0x0045, TryCatch #2 {IOException -> 0x0045, NumberFormatException -> 0x003e, blocks: (B:3:0x000b, B:5:0x0012, B:12:0x0021, B:14:0x002b, B:16:0x0033, B:18:0x0038, B:19:0x003b, B:9:0x001c), top: B:26:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[Catch: NumberFormatException -> 0x003e, IOException -> 0x0045, TryCatch #2 {IOException -> 0x0045, NumberFormatException -> 0x003e, blocks: (B:3:0x000b, B:5:0x0012, B:12:0x0021, B:14:0x002b, B:16:0x0033, B:18:0x0038, B:19:0x003b, B:9:0x001c), top: B:26:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int parseFileForValue(java.lang.String r10, java.io.FileInputStream r11) throws java.io.IOException {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "pafifova"
            java.lang.String r4 = "c.s.a.u.eff2.com.ut.dev1"
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r0]
            int r8 = r11.read(r9)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            r7 = 0
        L10:
            if (r7 >= r8) goto L4b
            r1 = r9[r7]     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            r0 = 10
            if (r1 == r0) goto L1c
            if (r7 != 0) goto L3b
            if (r1 != r0) goto L1e
        L1c:
            int r7 = r7 + 1
        L1e:
            r3 = r7
        L1f:
            if (r3 >= r8) goto L3b
            int r2 = r3 - r7
            r1 = r9[r3]     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            char r0 = r10.charAt(r2)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            if (r1 != r0) goto L3b
            int r0 = r10.length()     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            int r0 = r0 + (-1)
            if (r2 != r0) goto L38
            int r0 = extractValue(r9, r3)     // Catch: java.lang.NumberFormatException -> L3e java.io.IOException -> L45
            return r0
        L38:
            int r3 = r3 + 1
            goto L1f
        L3b:
            int r7 = r7 + 1
            goto L10
        L3e:
            r1 = move-exception
            java.lang.String r0 = "java/lang/NumberFormatException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            goto L4b
        L45:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
        L4b:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.common.utils.DeviceUtil.parseFileForValue(java.lang.String, java.io.FileInputStream):int");
    }
}
