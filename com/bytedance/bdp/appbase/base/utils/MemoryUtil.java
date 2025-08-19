package com.bytedance.bdp.appbase.base.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.xiaomi.clientreport.data.Config;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class MemoryUtil {
    static {
        new MemoryUtil();
    }

    @JvmStatic
    public static final long getDeviceMemorySizeMb() {
        Object systemService = BdpBaseApp.getApplication().getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem / Config.DEFAULT_MAX_FILE_LENGTH;
        }
        return 0L;
    }

    @JvmStatic
    public static final PerformanceEntity.MemoryInfo getMemoryInfo(Context context) {
        Object systemService;
        Debug.MemoryInfo[] processMemoryInfo;
        if (context == null || (systemService = context.getSystemService("activity")) == null || (processMemoryInfo = ((ActivityManager) systemService).getProcessMemoryInfo(new int[]{Process.myPid()})) == null || processMemoryInfo.length == 0) {
            return null;
        }
        Debug.MemoryInfo memoryInfo = processMemoryInfo[0];
        Runtime runtime = Runtime.getRuntime();
        PerformanceEntity.MemoryInfo memoryInfo2 = new PerformanceEntity.MemoryInfo();
        memoryInfo2.javaHeapMaxSize = runtime.maxMemory() / 1024;
        memoryInfo2.javaHeapUsedSize = (runtime.totalMemory() - runtime.freeMemory()) / 1024;
        memoryInfo2.totalPss = memoryInfo.getTotalPss();
        memoryInfo2.nativePss = memoryInfo.nativePss;
        memoryInfo2.dalvikPss = memoryInfo.dalvikPss;
        memoryInfo2.otherPss = memoryInfo.otherPss;
        memoryInfo2.timeStamp = System.currentTimeMillis();
        return memoryInfo2;
    }
}
