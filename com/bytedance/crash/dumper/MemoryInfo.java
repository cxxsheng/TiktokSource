package com.bytedance.crash.dumper;

import X.C0HKA;
import X.C1264990iuk;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MemoryInfo {

    public static class DevMemoryInfo implements Serializable {
        public static final long serialVersionUID = 1;
        public final long mDalvikPrivateDirty;
        public final long mDalvikPss;
        public final long mDalvikSharedDirty;
        public final long mNativePrivateDirty;
        public final long mNativePss;
        public final long mNativeSharedDirty;
        public final long mOtherPrivateDirty;
        public final long mOtherPss;
        public final long mOtherSharedDirty;
        public final long mSummaryGraphics;
        public final long mTotalPrivateClean;
        public final long mTotalPrivateDirty;
        public final long mTotalPss;
        public final long mTotalSharedClean;
        public final long mTotalSharedDirty;
        public final long mTotalSwappablePss;

        public DevMemoryInfo() {
            Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo);
            this.mDalvikPss = memoryInfo.dalvikPss * 1024;
            this.mDalvikSharedDirty = memoryInfo.dalvikSharedDirty * 1024;
            this.mDalvikPrivateDirty = memoryInfo.dalvikPrivateDirty * 1024;
            this.mNativePss = memoryInfo.nativePss * 1024;
            this.mNativeSharedDirty = memoryInfo.nativeSharedDirty * 1024;
            this.mNativePrivateDirty = memoryInfo.nativePrivateDirty * 1024;
            this.mOtherPss = memoryInfo.otherPss * 1024;
            this.mOtherSharedDirty = memoryInfo.otherSharedDirty * 1024;
            this.mOtherPrivateDirty = memoryInfo.otherPrivateDirty * 1024;
            this.mTotalPss = memoryInfo.getTotalPss() * 1024;
            this.mTotalSharedClean = memoryInfo.getTotalSharedClean() * 1024;
            this.mTotalPrivateClean = memoryInfo.getTotalPrivateClean() * 1024;
            this.mTotalSwappablePss = memoryInfo.getTotalSwappablePss() * 1024;
            this.mTotalSharedDirty = memoryInfo.getTotalSharedDirty() * 1024;
            this.mTotalPrivateDirty = memoryInfo.getTotalPrivateDirty() * 1024;
            this.mSummaryGraphics = getSummaryGraphics(memoryInfo);
        }

        public static void dump(File file) {
            C0HKA.LIZIZ(new File(file, "dev_memory.inf"), new DevMemoryInfo());
        }

        public static DevMemoryInfo load(File file) {
            return (DevMemoryInfo) C0HKA.LIZ(new File(file, "dev_memory.inf"));
        }

        public static long getSummaryGraphics(Debug.MemoryInfo memoryInfo) {
            try {
                return Integer.parseInt(memoryInfo.getMemoryStat("summary.graphics")) * 1024;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.MemoryInfo$DevMemoryInfo", "getSummaryGraphics", "java/lang/Exception", ProfileManager.VERSION);
                return 0L;
            }
        }

        public void pushTo(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("dalvikPss", this.mDalvikPss);
                jSONObject2.put("dalvikSharedDirty", this.mDalvikSharedDirty);
                jSONObject2.put("dalvikPrivateDirty", this.mDalvikPrivateDirty);
                jSONObject2.put("nativePss", this.mNativePss);
                jSONObject2.put("nativeSharedDirty", this.mNativeSharedDirty);
                jSONObject2.put("nativePrivateDirty", this.mNativePrivateDirty);
                jSONObject2.put("otherPss", this.mOtherPss);
                jSONObject2.put("otherSharedDirty", this.mOtherSharedDirty);
                jSONObject2.put("otherPrivateDirty", this.mOtherPrivateDirty);
                jSONObject2.put("totalPss", this.mTotalPss);
                jSONObject2.put("totalPrivateClean", this.mTotalPrivateClean);
                jSONObject2.put("totalSharedClean", this.mTotalSharedClean);
                jSONObject2.put("totalSwappablePss", this.mTotalSwappablePss);
                jSONObject2.put("totalSharedDirty", this.mTotalSharedDirty);
                jSONObject2.put("totalPrivateDirty", this.mTotalPrivateDirty);
                jSONObject2.put("summary.graphics", this.mSummaryGraphics);
                jSONObject.put("memory_info", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.MemoryInfo$DevMemoryInfo", "pushTo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static class AppMemoryInfo implements Serializable {
        public static final long serialVersionUID = 1;
        public int mLargeMemoryClass;
        public int mMemoryClass;
        public final long mRuntimeFree;
        public final long mRuntimeMax;
        public final long mRuntimeTotal;
        public final long mNativeHeapSize = Debug.getNativeHeapSize();
        public final long mNativeHeapAllocSize = Debug.getNativeHeapAllocatedSize();
        public final long mNativeHeapFreeSize = Debug.getNativeHeapFreeSize();

        public static AppMemoryInfo load(File file) {
            return (AppMemoryInfo) C0HKA.LIZ(new File(file, "app_memory.inf"));
        }

        public AppMemoryInfo(ActivityManager activityManager) {
            Runtime runtime = Runtime.getRuntime();
            this.mRuntimeMax = runtime.maxMemory();
            this.mRuntimeFree = runtime.freeMemory();
            this.mRuntimeTotal = runtime.totalMemory();
            if (activityManager != null) {
                this.mMemoryClass = activityManager.getMemoryClass();
                this.mLargeMemoryClass = activityManager.getLargeMemoryClass();
            }
        }

        public void pushTo(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("native_heap_size", this.mNativeHeapSize);
                jSONObject2.put("native_heap_alloc_size", this.mNativeHeapAllocSize);
                jSONObject2.put("native_heap_free_size", this.mNativeHeapFreeSize);
                jSONObject2.put("max_memory", this.mRuntimeMax);
                jSONObject2.put("free_memory", this.mRuntimeFree);
                jSONObject2.put("total_memory", this.mRuntimeTotal);
                jSONObject2.put("memory_class", this.mMemoryClass);
                jSONObject2.put("large_memory_class", this.mLargeMemoryClass);
                jSONObject.put("app_memory_info", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.MemoryInfo$AppMemoryInfo", "pushTo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        public static void dump(File file, ActivityManager activityManager) {
            C0HKA.LIZIZ(new File(file, "app_memory.inf"), new AppMemoryInfo(activityManager));
        }
    }

    public static class SysMemoryInfo implements Serializable {
        public static final long serialVersionUID = 1;
        public final long mAvailMem;
        public final boolean mLowMemory;
        public final long mThreshold;
        public final long mTotalMem;

        public static SysMemoryInfo load(File file) {
            return (SysMemoryInfo) C0HKA.LIZ(new File(file, "sys_memory.inf"));
        }

        public SysMemoryInfo(ActivityManager activityManager) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            this.mLowMemory = memoryInfo.lowMemory;
            this.mThreshold = memoryInfo.threshold;
            this.mAvailMem = memoryInfo.availMem;
            this.mTotalMem = memoryInfo.totalMem;
        }

        public void pushTo(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("lowMemory", this.mLowMemory);
                jSONObject2.put("threshold", this.mThreshold);
                jSONObject2.put("availMemUnit", this.mAvailMem / 536870912);
                jSONObject2.put("totalMemUnit", this.mTotalMem / 536870912);
                jSONObject.put("sys_memory_info", jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.cr.dumper.MemoryInfo$SysMemoryInfo", "pushTo", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        public static void dump(File file, ActivityManager activityManager) {
            if (activityManager != null) {
                C0HKA.LIZIZ(new File(file, "sys_memory.inf"), new SysMemoryInfo(activityManager));
            }
        }
    }

    public static void LIZ(File file) {
        Context contextLJ = C1264990iuk.LJ();
        if (contextLJ != null) {
            ActivityManager activityManager = (ActivityManager) contextLJ.getSystemService("activity");
            DevMemoryInfo.dump(file);
            SysMemoryInfo.dump(file, activityManager);
            AppMemoryInfo.dump(file, activityManager);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(org.json.JSONObject r15, java.io.File r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.dumper.MemoryInfo.LIZIZ(org.json.JSONObject, java.io.File):void");
    }
}
