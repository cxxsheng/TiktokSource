package com.tt.miniapp.monitor.performance.task;

import android.os.Process;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class CpuUsageHelper {
    public static Map<String, Integer> affectedCpuMap = new HashMap(3);
    public static int isSysProcCanRead = 0;

    public static class InstantCpuTimes {
        public long appUsageTime;
        public long totalUsageTime;
    }

    public static InstantCpuTimes getInstantCpuTimes() {
        return getInstantCpuTimes(Process.myPid());
    }

    public static long getTotalCPUTime() {
        if (isProcStatCanRead()) {
            return getTotalCPUTimeInternal();
        }
        return getTotalCPUTimeByPolicyTimeInState();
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

    public static long getTotalCPUTimeInternal() throws IOException {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/stat")), 1000);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                String[] strArrSplit = line.split(" ");
                long j = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[4]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
                IOUtils.close(bufferedReader);
                return j;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.tt.m.mon.pe.ta.cpu1", "gtotcputiint1", "java/lang/Throwable", ProfileManager.VERSION);
                IOUtils.close(bufferedReader);
                return -1L;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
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
            CatcherTrace.reportThrowable(th, "c.tt.m.mon.pe.ta.cpu1", "gtotcputibpoltiinsta1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("CpuUsageUtil", th);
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

    public static InstantCpuTimes getInstantCpuTimes(int i) {
        InstantCpuTimes instantCpuTimes = new InstantCpuTimes();
        instantCpuTimes.appUsageTime = getAppCPUTime(i);
        instantCpuTimes.totalUsageTime = getTotalCPUTime();
        return instantCpuTimes;
    }

    public static long getAppCPUTime(int i) throws IOException {
        BufferedReader bufferedReader = null;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/proc/");
            sb.append(i);
            sb.append("/stat");
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(StringBuilderCache.release(sb))), 1000);
            try {
                String line = bufferedReader2.readLine();
                bufferedReader2.close();
                String[] strArrSplit = line.split(" ");
                long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]) + Long.parseLong(strArrSplit[15]) + Long.parseLong(strArrSplit[16]);
                IOUtils.close(bufferedReader2);
                return j;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                CatcherTrace.reportThrowable(th, "c.tt.m.mon.pe.ta.cpu1", "gappcputi", "java/lang/Throwable", ProfileManager.VERSION);
                IOUtils.close(bufferedReader);
                return -1L;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static double getCpuRate(InstantCpuTimes instantCpuTimes, InstantCpuTimes instantCpuTimes2, boolean z) {
        double dDoubleValue = -1.0d;
        if (instantCpuTimes != null && instantCpuTimes2 != null) {
            double d = ((instantCpuTimes2.appUsageTime - instantCpuTimes.appUsageTime) * 1.0d) / (instantCpuTimes2.totalUsageTime - instantCpuTimes.totalUsageTime);
            if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                dDoubleValue = z ? new BigDecimal(d).setScale(2, RoundingMode.HALF_UP).doubleValue() : d;
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("CpuUsageUtil", "cpu rate: ", Double.valueOf(dDoubleValue));
            }
        }
        return dDoubleValue;
    }
}
