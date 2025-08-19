package com.ttnet.org.chromium.base;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;

/* loaded from: classes3.dex */
public class SysUtils {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static Integer sAmountOfPhysicalMemoryKB;
    public static Boolean sHighEndDiskDevice;
    public static Boolean sLowEndDevice;

    public interface Natives {
        void logPageFaultCountToTracing();
    }

    /* renamed from: com_ttnet_org_chromium_base_SysUtils_-1747938954_android_os_StatFs_getTotalBytes, reason: not valid java name */
    public static long m1077x28c88580(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104021, statFs)) {
            return statFs.getTotalBytes();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104021, statFs, objArr)) {
            return statFs.getTotalBytes();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1747938954);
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

    public static void logPageFaultCountToTracing() {
        SysUtilsJni.get().logPageFaultCountToTracing();
    }

    public static void resetForTesting() {
        sLowEndDevice = null;
        sAmountOfPhysicalMemoryKB = null;
    }

    public static boolean isAndroidGo() {
        if (isLowEndDevice() && Build.VERSION.SDK_INT >= 26) {
            return true;
        }
        return false;
    }

    public static int amountOfPhysicalMemoryKB() {
        if (sAmountOfPhysicalMemoryKB == null) {
            sAmountOfPhysicalMemoryKB = Integer.valueOf(detectAmountOfPhysicalMemoryKB());
        }
        return sAmountOfPhysicalMemoryKB.intValue();
    }

    public static boolean isCurrentlyLowMemory() {
        ActivityManager activityManager = (ActivityManager) ContextUtils.getApplicationContext().getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.lowMemory;
    }

    public static boolean isHighEndDiskDevice() {
        if (sHighEndDiskDevice == null) {
            sHighEndDiskDevice = Boolean.valueOf(detectHighEndDiskDevice());
        }
        return sHighEndDiskDevice.booleanValue();
    }

    public static boolean isLowEndDevice() {
        if (sLowEndDevice == null) {
            sLowEndDevice = Boolean.valueOf(detectLowEndDevice());
        }
        return sLowEndDevice.booleanValue();
    }

    public static boolean detectHighEndDiskDevice() {
        boolean z;
        try {
            StrictModeContext strictModeContextAllowDiskReads = StrictModeContext.allowDiskReads();
            try {
                if (m1077x28c88580(new StatFs(Environment.getDataDirectory().getAbsolutePath())) / 1073741824 < 24) {
                    z = false;
                } else {
                    z = true;
                }
                if (strictModeContextAllowDiskReads != null) {
                    strictModeContextAllowDiskReads.close();
                }
                return z;
            } finally {
            }
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (r1 <= 1024) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        android.os.StrictMode.setThreadPolicy(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        r1 = java.lang.Integer.parseInt(r1.group(1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int detectAmountOfPhysicalMemoryKB() {
        /*
            java.lang.String r0 = "^MemTotal:\\s+([0-9]+) kB$"
            java.util.regex.Pattern r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)
            android.os.StrictMode$ThreadPolicy r4 = android.os.StrictMode.allowThreadDiskReads()
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            java.lang.String r0 = "/proc/meminfo"
            r3.<init>(r0)     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L49
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L49
        L16:
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L3d
            java.util.regex.Matcher r1 = r5.matcher(r0)     // Catch: java.lang.Throwable -> L44
            boolean r0 = r1.find()     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L16
            r0 = 1
            java.lang.String r0 = r1.group(r0)     // Catch: java.lang.Throwable -> L44
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L44
            r0 = 1024(0x400, float:1.435E-42)
            if (r1 <= r0) goto L3d
            r2.close()     // Catch: java.lang.Throwable -> L49
            r3.close()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            android.os.StrictMode.setThreadPolicy(r4)
            return r1
        L3d:
            r2.close()     // Catch: java.lang.Throwable -> L49
            r3.close()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            goto L4e
        L44:
            r0 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L49
            throw r0     // Catch: java.lang.Throwable -> L49
        L49:
            r0 = move-exception
            r3.close()     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
            throw r0     // Catch: java.lang.Exception -> L4e java.lang.Throwable -> L53
        L4e:
            android.os.StrictMode.setThreadPolicy(r4)
            r0 = 0
            return r0
        L53:
            r0 = move-exception
            android.os.StrictMode.setThreadPolicy(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ttnet.org.chromium.base.SysUtils.detectAmountOfPhysicalMemoryKB():int");
    }

    public static boolean detectLowEndDevice() {
        boolean z;
        boolean zIsLowRamDevice;
        boolean z2 = true;
        if (CommandLine.getInstance().hasSwitch("enable-low-end-device-mode")) {
            return true;
        }
        if (CommandLine.getInstance().hasSwitch("disable-low-end-device-mode")) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(detectAmountOfPhysicalMemoryKB());
        sAmountOfPhysicalMemoryKB = numValueOf;
        if (numValueOf.intValue() > 0 && (Build.VERSION.SDK_INT < 26 ? sAmountOfPhysicalMemoryKB.intValue() / 1024 <= 512 : sAmountOfPhysicalMemoryKB.intValue() / 1024 <= 1024)) {
            z = true;
        } else {
            z = false;
        }
        if (ContextUtils.getApplicationContext() != null) {
            zIsLowRamDevice = ((ActivityManager) ContextUtils.getApplicationContext().getSystemService("activity")).isLowRamDevice();
        } else {
            zIsLowRamDevice = false;
        }
        if (z != zIsLowRamDevice) {
            z2 = false;
        }
        RecordHistogram.recordBooleanHistogram("Android.SysUtilsLowEndMatches", z2);
        return z;
    }

    public static void setAmountOfPhysicalMemoryKBForTesting(int i) {
        sAmountOfPhysicalMemoryKB = Integer.valueOf(i);
    }

    public static boolean hasCamera(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature("android.hardware.camera") && !packageManager.hasSystemFeature("android.hardware.camera.any")) {
            return false;
        }
        return true;
    }
}
