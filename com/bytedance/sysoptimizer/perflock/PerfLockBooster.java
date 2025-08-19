package com.bytedance.sysoptimizer.perflock;

import android.content.Context;
import android.os.Handler;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.bytedance.sysoptimizer.perflock.FrameworkPerfLock;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes49.dex */
public class PerfLockBooster {
    public static Handler sExecuteHandler = null;
    public static boolean sFixQualUnTrustedAppAccessIssue = false;
    public static float sGlobalBoostControlLevel = 1.0f;
    public static int sGlobalExtendBoostEnableLevel;
    public static FrameworkPerfLock.PerfLockImpl sPerfLockImpl;

    public static native int boos_mtk_with_params_by_perfservice(int[] iArr, int i);

    public static native int boost_dev_with_params(int[] iArr, int i);

    public static native int boost_mtk_dev_with_params(int[] iArr, int i);

    public static native boolean do_cpu_schedule_opt(int i, int i2, int i3);

    public static native boolean do_task_schedule_optimize(String[] strArr, int i, int i2);

    public static native boolean is_mtk_perfd_valid();

    public static native boolean is_mtk_perfservice_valid();

    public static native boolean is_qti_perfd_valid();

    public static native void release_perflock_handle(int i);

    public static boolean isExtendBoostEnable() {
        if (sGlobalExtendBoostEnableLevel > 0) {
            return true;
        }
        return false;
    }

    public static class FrameworkBoostRunable implements Runnable {
        public CallbackRunnable _d_p;
        public Context mContext;
        public String mParaString;
        public int mTimeout;
        public int mType;

        public FrameworkBoostRunable() {
            this.mType = -1;
            this.mTimeout = -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] stringToIntArrayByRadix;
            if (this.mContext == null) {
                return;
            }
            int i = (int) (this.mTimeout * PerfLockBooster.sGlobalBoostControlLevel);
            String str = this.mParaString;
            if (str != null) {
                stringToIntArrayByRadix = PerfLockBooster.parseStringToIntArrayByRadix(str, 16);
            } else {
                stringToIntArrayByRadix = null;
            }
            FrameworkPerfLock.PerfLockImpl perfLockImpl = PerfLockBooster.sPerfLockImpl;
            if (perfLockImpl != null) {
                perfLockImpl.invokePerfBoost(stringToIntArrayByRadix, i);
                return;
            }
            FrameworkPerfLock.PerfLockImpl perfLockImplByType = FrameworkPerfLock.getPerfLockImplByType(this.mType);
            PerfLockBooster.sPerfLockImpl = perfLockImplByType;
            if (perfLockImplByType == null || !perfLockImplByType.preparePerfParas(this.mContext)) {
                return;
            }
            PerfLockBooster.sPerfLockImpl.setExtendBoostEnable(PerfLockBooster.sGlobalExtendBoostEnableLevel);
            PerfLockBooster.sPerfLockImpl.invokePerfBoost(stringToIntArrayByRadix, i);
        }

        public FrameworkBoostRunable(Context context, int i, String str, int i2) {
            this.mContext = context;
            this.mType = i;
            this.mParaString = str;
            this.mTimeout = i2;
        }
    }

    /* loaded from: classes21.dex */
    public static class DevBoostRunable implements Runnable {
        public CallbackRunnable _d_p;
        public Context mContext;
        public String mParaString;
        public int[] mParas;
        public int mRadix;
        public int mTimeout;

        public DevBoostRunable() {
            this.mTimeout = -1;
            this.mRadix = -1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            if (this.mContext == null) {
                return;
            }
            String str = this.mParaString;
            if (str != null && (i2 = this.mRadix) != -1) {
                this.mParas = PerfLockBooster.parseStringToIntArrayByRadix(str, i2);
            }
            int[] iArr = this.mParas;
            if (iArr != null && iArr.length > 0 && (i = this.mTimeout) != -1) {
                int i3 = (int) (i * PerfLockBooster.sGlobalBoostControlLevel);
                if (SysOptimizer.loadOptimizerLibrary(this.mContext)) {
                    ByteHook.init();
                    try {
                        PerfLockBooster.boost_dev_with_params(this.mParas, i3);
                    } catch (NoSuchMethodError e) {
                        CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster$DevBoostRunable", "ru", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                    } catch (UnsatisfiedLinkError e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster$DevBoostRunable", "ru", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    }
                }
            }
        }

        public DevBoostRunable(Context context, int[] iArr, int i) {
            this.mRadix = -1;
            this.mContext = context;
            this.mParas = iArr;
            this.mTimeout = i;
        }

        public DevBoostRunable(Context context, String str, int i, int i2) {
            this.mContext = context;
            this.mParaString = str;
            this.mRadix = i;
            this.mTimeout = i2;
        }
    }

    public static void setGlobalExtendBoostLevel(int i) {
        sGlobalExtendBoostEnableLevel = i;
    }

    public static void setPerlockExecuteHandler(Handler handler) {
        sExecuteHandler = handler;
    }

    public static void setsFixQualUnTrustedAppAccessIssue(boolean z) {
        sFixQualUnTrustedAppAccessIssue = z;
    }

    public static void setsGlobalBoostControlLevel(float f) {
        sGlobalBoostControlLevel = f;
    }

    public static boolean isMTKPerdValid(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return is_mtk_perfd_valid();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "isMTKPerdValid", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "isMTKPerdValid", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean isMTKPerfServiceValid(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return is_mtk_perfservice_valid();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "isMTKPerfServiceValid", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "isMTKPerfServiceValid", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static boolean isQtiPerdValid(Context context) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return is_qti_perfd_valid();
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "isQtiPerdValid", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "isQtiPerdValid", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    public static int[] parseStringToIntArrayByRadix(String str, int i) {
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        int[] iArr = new int[strArrSplit.length];
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            try {
                iArr[i2] = Integer.parseInt(strArrSplit[i2], i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "pastrtint3arbrad4", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return iArr;
    }

    public static void releasePerflockHandle(Context context, int i) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                release_perflock_handle(i);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "releasePerflockHandle", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "releasePerflockHandle", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
    }

    public static boolean awareEvent(Context context, int i, int i2) {
        if (sGlobalBoostControlLevel == 0.0f) {
            return false;
        }
        int[] iArr = {i};
        FrameworkPerfLock.PerfLockImpl perfLockImpl = sPerfLockImpl;
        if (perfLockImpl != null) {
            return perfLockImpl.invokePerfBoost(iArr, i2);
        }
        FrameworkPerfLock.PerfLockImpl perfLockImplByType = FrameworkPerfLock.getPerfLockImplByType(4);
        sPerfLockImpl = perfLockImplByType;
        if (perfLockImplByType == null || !perfLockImplByType.preparePerfParas(context)) {
            return false;
        }
        return sPerfLockImpl.invokePerfBoost(iArr, i2);
    }

    public static int boostDevWithParams(Context context, int[] iArr, int i) {
        float f = sGlobalBoostControlLevel;
        if (f == 0.0f) {
            return -1;
        }
        Handler handler = sExecuteHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new DevBoostRunable(context, iArr, i));
            return 0;
        }
        int i2 = (int) (i * f);
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return boost_dev_with_params(iArr, i2);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "boostDevWithParams", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "boostDevWithParams", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static int boostMTKByPerfservice(Context context, int[] iArr, int i) {
        float f = sGlobalBoostControlLevel;
        if (f == 0.0f) {
            return -1;
        }
        int i2 = (int) (i * f);
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return boos_mtk_with_params_by_perfservice(iArr, i2);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "boostMTKByPerfservice", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return 0;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "boostMTKByPerfservice", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static int boostMTKDEVWithParams(Context context, int[] iArr, int i) {
        float f = sGlobalBoostControlLevel;
        if (f == 0.0f) {
            return -1;
        }
        int i2 = (int) (i * f);
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return boost_mtk_dev_with_params(iArr, i2);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "boostMTKDEVWithParams", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return 0;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "boostMTKDEVWithParams", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static boolean doCPUScheduleOptimize(Context context, int i, int i2, int i3) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                return do_cpu_schedule_opt(i, i2, i3);
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "doCPUScheduleOptimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                return false;
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "doCPUScheduleOptimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    public static boolean doTaskScheduleOptimize(Context context, String str, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            ByteHook.init();
            if (strArrSplit != null) {
                try {
                    return do_task_schedule_optimize(strArrSplit, i, i2);
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "doTaskScheduleOptimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                    return false;
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "doTaskScheduleOptimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean boostByFrameworkPerfLock(Context context, int i, String str, int i2) {
        int[] stringToIntArrayByRadix;
        float f = sGlobalBoostControlLevel;
        if (f == 0.0f) {
            return false;
        }
        Handler handler = sExecuteHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new FrameworkBoostRunable(context, i, str, i2));
            return true;
        }
        int i3 = (int) (i2 * f);
        if (str != null) {
            stringToIntArrayByRadix = parseStringToIntArrayByRadix(str, 16);
        } else {
            stringToIntArrayByRadix = null;
        }
        FrameworkPerfLock.PerfLockImpl perfLockImpl = sPerfLockImpl;
        if (perfLockImpl != null) {
            return perfLockImpl.invokePerfBoost(stringToIntArrayByRadix, i3);
        }
        FrameworkPerfLock.PerfLockImpl perfLockImplByType = FrameworkPerfLock.getPerfLockImplByType(i);
        sPerfLockImpl = perfLockImplByType;
        if (perfLockImplByType == null || !perfLockImplByType.preparePerfParas(context)) {
            return false;
        }
        sPerfLockImpl.setExtendBoostEnable(sGlobalExtendBoostEnableLevel);
        return sPerfLockImpl.invokePerfBoost(stringToIntArrayByRadix, i3);
    }

    public static int boostDevWithParamsString(Context context, String str, int i, int i2) {
        float f = sGlobalBoostControlLevel;
        if (f == 0.0f) {
            return -1;
        }
        Handler handler = sExecuteHandler;
        if (handler != null) {
            AsyncStackHandler.postAtFrontOfQueue(handler, new DevBoostRunable(context, str, i, i2));
            return 0;
        }
        int i3 = (int) (i2 * f);
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            try {
                int[] stringToIntArrayByRadix = parseStringToIntArrayByRadix(str, i);
                if (stringToIntArrayByRadix != null && stringToIntArrayByRadix.length > 0) {
                    return boost_dev_with_params(stringToIntArrayByRadix, i3);
                }
            } catch (NoSuchMethodError e) {
                CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "boostDevWithParamsString", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
            } catch (UnsatisfiedLinkError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "boostDevWithParamsString", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                return 0;
            }
        }
        return 0;
    }

    public static boolean doTaskScheduleOptimize(Context context, String[] strArr, int i, int i2) {
        if (SysOptimizer.loadOptimizerLibrary(context)) {
            ByteHook.init();
            if (strArr != null) {
                try {
                    return do_task_schedule_optimize(strArr, i, i2);
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.perflock.PerfLockBooster", "doTaskScheduleOptimize", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                    return false;
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.perflock.PerfLockBooster", "doTaskScheduleOptimize", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
