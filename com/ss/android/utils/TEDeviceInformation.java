package com.ss.android.utils;

import X.C1765120vvP;
import android.app.ActivityManager;
import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEContentProviderUtils;
import com.ss.android.vesdk.VEConfigCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public class TEDeviceInformation {
    public static AtomicReference<String> sCPUModel = new AtomicReference<>();

    public static long availMemMemory() {
        ActivityManager activityManager = (ActivityManager) TEContentProviderUtils.getApplicationContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static Integer gpuUsed() {
        return Integer.valueOf(new Debug.MemoryInfo().getMemoryStat("summary.graphics"));
    }

    public static Integer memNative() {
        return Integer.valueOf(new Debug.MemoryInfo().getMemoryStat("summary.native-heap"));
    }

    public static long memThreshold() {
        ActivityManager activityManager = (ActivityManager) TEContentProviderUtils.getApplicationContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.threshold;
    }

    public static long memTotal() {
        ActivityManager activityManager = (ActivityManager) TEContentProviderUtils.getApplicationContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static String getCPUModel() {
        if (Build.VERSION.SDK_INT >= 31) {
            return Build.SOC_MODEL;
        }
        if (VEConfigCenter.getInstance().getValue("ve_enable_cache_cpumodel", false).booleanValue()) {
            AtomicReference<String> atomicReference = sCPUModel;
            if (atomicReference == null || atomicReference.get() == null || TextUtils.isEmpty(sCPUModel.get())) {
                sCPUModel.set(readCPUInfo());
            }
            return sCPUModel.get();
        }
        return readCPUInfo();
    }

    public static String readCPUInfo() throws IOException {
        String strTrim;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    String[] strArrSplit = line.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit.length > 1) {
                        String strReplace = strArrSplit[0].trim().replace(" ", "_");
                        strTrim = strArrSplit[1].trim();
                        if (strReplace.equals("Processor") || strTrim.contains("ARMv")) {
                            break;
                        }
                    }
                } else {
                    bufferedReader.close();
                    return null;
                }
            }
            return strTrim;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ut.TEDeviceInformation", "readCPUInfo", "java/lang/Exception", ProfileManager.VERSION);
            C1765120vvP.LIZLLL("TEUtil", e.getLocalizedMessage(), e);
            return null;
        }
    }
}
