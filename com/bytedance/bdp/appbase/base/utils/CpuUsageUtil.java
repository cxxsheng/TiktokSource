package com.bytedance.bdp.appbase.base.utils;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class CpuUsageUtil {
    public static int LIZ;

    public static class InstantCpuTimes {
        public long appUsageTime;
        public long totalUsageTime;
    }

    static {
        new HashMap(3);
        LIZ = 0;
    }

    public static boolean LIZ() {
        int i = LIZ;
        if (i == 0) {
            File file = new File("/proc/stat");
            if (file.exists() && file.canRead()) {
                LIZ = 1;
                return true;
            }
            LIZ = 2;
            return false;
        }
        if (i != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdp.appbase.base.utils.CpuUsageUtil.InstantCpuTimes getInstantCpuTimes() {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.appbase.base.utils.CpuUsageUtil.getInstantCpuTimes():com.bytedance.bdp.appbase.base.utils.CpuUsageUtil$InstantCpuTimes");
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
