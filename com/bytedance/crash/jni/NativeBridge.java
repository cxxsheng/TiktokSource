package com.bytedance.crash.jni;

import X.C1252560iah;
import X.C1252580iaj;
import X.C1263980it7;
import X.C1264180itR;
import X.C1264470itu;
import X.C1264590iu6;
import X.C1264740iuL;
import X.C1264990iuk;
import X.C1265000iul;
import X.C1265010ium;
import X.C1265070ius;
import X.C1265110iuw;
import X.C1265510iva;
import X.C1265600ivj;
import X.InterfaceC1264830iuU;
import X.InterfaceC1266760ixb;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.crash.NativeCrashSummary;
import com.bytedance.crash.jni.NativeBridge;
import com.bytedance.crash.monitor.MonitorManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes21.dex */
public class NativeBridge {
    public static long LIZ = 100;
    public static volatile boolean isSoLoaded;

    public static native void doRegister(String str, String str2);

    public static native void doSetDropDataState(int i);

    public static native void nAnrDumpNativeInfo(long j);

    public static native long nAnrDumpNativeInit(String str);

    public static native void nAnrDumpNativeRelease(long j);

    public static native void nAnrDumpTrace(String str);

    public static native void nAnrEnterMonitorLooper();

    public static native void nAnrInitOnMainThread();

    public static native void nAnrNativeProfilerDump(long j, String str, long j2);

    public static native void nAnrNativeProfilerExit(long j);

    public static native void nAnrNativeProfilerFormat(String str, long[] jArr);

    public static native int nAnrNativeProfilerJvmStart(long j);

    public static native String nAnrNativeProfilerRunTest(String str);

    public static native long nAnrNativeProfilerStart();

    public static native void nAnrNativeProfilerStop(long j);

    public static native void nCheckSigHandler();

    public static native void nCoredumpNativeInit(String str);

    public static native long nCrashDumpNativeInfo(long j);

    public static native void nDumpLogcat(String str, int i);

    public static native void nDumpOsMemory(String str);

    public static native void nDumperLateInit();

    public static native void nEnablePrioriryParams(boolean z, boolean z2, int i);

    public static native int nFlock(String str);

    public static native int nGetApexVersion();

    public static native String nGetBuildID(String str);

    public static native int nGetFdCount(String str);

    public static native String nGetFdLeakReason(String str);

    public static native int nGetJvmMonitorState();

    public static native String nGetNativePthreadKeyLeakLibrary(String str);

    public static native String[] nGetOOMReason(String str);

    public static native String nGetStackTrace(boolean z);

    public static native int nGetThreadCount(String str);

    public static native long nGetThreadCpuTimeMills(int i);

    public static native String nGetThreadLeakLibrary(String str);

    public static native String nGetThreadLeakName(String str);

    public static native long nGetVmRss(String str);

    public static native long nGetVmSize(String str, int i);

    public static native int nGetVmaCount(String str);

    public static native boolean nIncreaseFdLimit();

    public static native boolean nIs64BitRuntime();

    public static native String nLoadNativeCrashAbortReason(String str);

    public static native String nLoadNativeCrashBacktrace(String str);

    public static native NativeCrashSummary nLoadNativeCrashSummary(String str);

    public static native int nNativePthreadKeyCount(String str);

    public static native void nNotifyUploadDone();

    public static native void nParseSmaps(String str);

    public static native void nPriorityMonitorInit(String str);

    public static native void nRecoverSignalHandler();

    public static native void nResetNativeInfoLatches();

    public static native void nSet64Bit(boolean z);

    public static native void nSetAlogFlushAddr(long j);

    public static native void nSetAnrDumpAsync(boolean z);

    public static native void nSetAnrResendSigquit(boolean z);

    public static native void nSetAppVersion(String str);

    public static native void nSetDumpTraceTryCatch(boolean z);

    public static native boolean nSignalToProcess(int i, int i2);

    public static native void nStartDumperThread();

    public static native int nStartNativeCrashMonitor(int i, String str, String str2, String str3, String str4, long j, long j2, String str5);

    public static native void nStartProfilerJavaLockMonitor();

    public static native long nStringDumperCreate(String str, int i);

    public static native void nStringDumperDumpByteArray(long j, byte[] bArr, int i);

    public static native void nStringDumperDumpCharArray(long j, char[] cArr, int i);

    public static native void nStringDumperDumpString(long j, String str, int i);

    public static native void nStringDumperFlushBuffer(long j);

    public static native void nStringDumperRelease(long j);

    public static native void nUnFlock(int i);

    public static native int nativeDumpHprof(int i, String str);

    public static native void nativeDumpTags(String str);

    public static native String[] nativeGetFdListForAPM();

    public static native String[] nativeGetTags();

    public static native void unRegister(String str);

    public static boolean LJJIJIIJIL() {
        return isSoLoaded;
    }

    public static void LJI() {
        if (isSoLoaded) {
            nAnrEnterMonitorLooper();
        }
    }

    public static void LJII() {
        if (isSoLoaded) {
            nAnrInitOnMainThread();
        }
    }

    public static void LJIIIIZZ() {
        if (isSoLoaded) {
            nCheckSigHandler();
        }
    }

    public static void LJIILLIIL() {
        if (isSoLoaded) {
            nDumperLateInit();
        }
    }

    public static void LJJIZ() {
        if (isSoLoaded) {
            nNotifyUploadDone();
        }
    }

    public static void LJJJJZI() {
        if (isSoLoaded) {
            nStartDumperThread();
        }
    }

    public static void LJJJLL() {
        if (isSoLoaded) {
            nStartProfilerJavaLockMonitor();
        }
    }

    public static boolean LJJIJIIJI() {
        if (isSoLoaded) {
            return nIs64BitRuntime();
        }
        return false;
    }

    public static void LJJJJLL() {
        if (!isSoLoaded) {
            return;
        }
        nSetDumpTraceTryCatch(false);
    }

    public static void LJIIJ() {
        if (isSoLoaded) {
            C1252560iah c1252560iahLIZ = C1252580iaj.LIZ();
            Runnable runnable = new Runnable() { // from class: X.0iam
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    NativeBridge.LIZ = (long) (NativeBridge.LIZ * 1.4d);
                    NativeBridge.LJIIIIZZ();
                    if (NativeBridge.LIZ > 3600000) {
                        return;
                    }
                    C1252560iah c1252560iahLIZ2 = C1252580iaj.LIZ();
                    c1252560iahLIZ2.LIZ(Message.obtain(c1252560iahLIZ2.LIZLLL, this), NativeBridge.LIZ);
                }
            };
            c1252560iahLIZ.LIZ(Message.obtain(c1252560iahLIZ.LIZLLL, runnable), LIZ);
        }
    }

    public static int LJIJ() {
        if (isSoLoaded) {
            try {
                return nGetApexVersion();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "getApexVersion", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static int LJIL() {
        if (isSoLoaded) {
            try {
                return nGetJvmMonitorState();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "getJvmMonitorState", "java/lang/Throwable", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static String LJJIFFI() {
        if (!isSoLoaded) {
            return null;
        }
        try {
            return nGetStackTrace(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "gsta4tra1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LJJIJIL() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("npth");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.uti.SoUtils", "lolib1", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                Librarian.LJ(C1264990iuk.LJ(), "npth");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.uti.SoUtils", "lolib1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static List<String> LJIJJLI() {
        if (isSoLoaded) {
            try {
                ArrayList arrayList = new ArrayList();
                String[] strArrNativeGetFdListForAPM = nativeGetFdListForAPM();
                if (strArrNativeGetFdListForAPM != null) {
                    arrayList.addAll(Arrays.asList(strArrNativeGetFdListForAPM));
                }
                return arrayList;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "getFdListForAPM", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static HashMap<String, String> LJJII() {
        String[] strArrNativeGetTags = nativeGetTags();
        HashMap<String, String> map = new HashMap<>();
        if (strArrNativeGetTags == null) {
            return map;
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "getTags", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strArrNativeGetTags.length < 1) {
            return map;
        }
        for (int i = 0; i < strArrNativeGetTags.length; i += 2) {
            map.put(strArrNativeGetTags[i], strArrNativeGetTags[i + 1]);
        }
        return map;
    }

    public static void LIZJ(long j) {
        if (isSoLoaded) {
            nAnrDumpNativeInfo(j);
        }
    }

    public static void LIZLLL(long j) {
        if (isSoLoaded) {
            nAnrDumpNativeRelease(j);
        }
    }

    public static void LJ(String str) {
        if (isSoLoaded) {
            nAnrDumpTrace(str);
        }
    }

    public static void LJIIIZ(String str) {
        if (isSoLoaded) {
            nCoredumpNativeInit(str);
        }
    }

    public static void LJJJ(String str) {
        if (isSoLoaded) {
            nParseSmaps(str);
        }
    }

    public static void LJJJJIZL(long j) {
        if (isSoLoaded) {
            nSetAlogFlushAddr(j);
        }
    }

    public static void LJJJJL(String str) {
        if (isSoLoaded) {
            nSetAppVersion(str);
        }
    }

    public static void LJJLI(long j) {
        if (isSoLoaded) {
            nStringDumperFlushBuffer(j);
        }
    }

    public static void LJJLIIIIJ(long j) {
        if (isSoLoaded) {
            nStringDumperRelease(j);
        }
    }

    public static void LJJLIIIJ(int i) {
        if (isSoLoaded) {
            nUnFlock(i);
        }
    }

    public static String LIZ(String str) {
        if (isSoLoaded) {
            return nGetBuildID(str);
        }
        return null;
    }

    public static int LIZIZ(String str) {
        if (!isSoLoaded) {
            return 0;
        }
        return nNativePthreadKeyCount(str);
    }

    public static long LJFF(String str) {
        if (isSoLoaded) {
            return nAnrDumpNativeInit(str);
        }
        return 0L;
    }

    public static long LJIIJJI(long j) {
        if (isSoLoaded) {
            return nCrashDumpNativeInfo(j);
        }
        return 0L;
    }

    public static void LJIILJJIL(String str) {
        if (isSoLoaded) {
            nDumpOsMemory(str);
            SystemClock.sleep(1000L);
        }
    }

    public static int LJIIZILJ(String str) {
        if (isSoLoaded) {
            return nFlock(str);
        }
        return -1;
    }

    public static int LJIJI(String str) {
        if (isSoLoaded) {
            return nGetFdCount(str);
        }
        return 0;
    }

    public static String[] LJJ(String str) {
        if (!isSoLoaded) {
            return null;
        }
        return nGetOOMReason(str);
    }

    public static int LJJIII(String str) {
        if (isSoLoaded) {
            return nGetThreadCount(str);
        }
        return 0;
    }

    public static long LJJIIZ(String str) {
        if (isSoLoaded) {
            return nGetVmRss(str);
        }
        return 0L;
    }

    public static int LJJIJ(String str) {
        if (!isSoLoaded) {
            return 0;
        }
        return nGetVmaCount(str);
    }

    public static String LJJIJL(String str) {
        if (isSoLoaded) {
            return nLoadNativeCrashAbortReason(str);
        }
        return null;
    }

    public static String LJJIJLIJ(String str) {
        if (isSoLoaded) {
            return nLoadNativeCrashBacktrace(str);
        }
        return null;
    }

    public static NativeCrashSummary LJJIL(String str) {
        if (isSoLoaded) {
            return nLoadNativeCrashSummary(str);
        }
        return null;
    }

    public static void LJJJI(String str) {
        if (isSoLoaded && str.length() > 0) {
            nPriorityMonitorInit(str);
        }
    }

    public static void LJJJJ(String str) {
        if (!isSoLoaded || TextUtils.isEmpty(str)) {
            return;
        }
        unRegister(str);
    }

    public static void LJJJJI(boolean z) {
        if (!isSoLoaded) {
            return;
        }
        nSet64Bit(z);
    }

    public static void LJJJJJ(boolean z) {
        if (!isSoLoaded) {
            return;
        }
        nSetAnrDumpAsync(z);
    }

    public static void LJJJJJL(boolean z) {
        if (!isSoLoaded) {
            return;
        }
        nSetAnrResendSigquit(z);
    }

    public static void LJJJJLI(int i) {
        if (!isSoLoaded) {
            return;
        }
        doSetDropDataState(i);
    }

    public static void LJIIL(String str) {
        if (!isSoLoaded) {
            return;
        }
        try {
            nativeDumpHprof(Build.VERSION.SDK_INT, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "dumhp", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJIILL(String str) {
        if (!isSoLoaded) {
            return;
        }
        try {
            nativeDumpTags(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "dumpTags", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LJIJJ(File file) {
        String strNGetFdLeakReason;
        if (isSoLoaded) {
            strNGetFdLeakReason = nGetFdLeakReason(file.getAbsolutePath());
        } else {
            strNGetFdLeakReason = null;
        }
        if (TextUtils.isEmpty(strNGetFdLeakReason)) {
            return "unknown";
        }
        return strNGetFdLeakReason;
    }

    public static String LJJI(File file) {
        String strNGetNativePthreadKeyLeakLibrary;
        if (isSoLoaded) {
            strNGetNativePthreadKeyLeakLibrary = nGetNativePthreadKeyLeakLibrary(file.getAbsolutePath());
        } else {
            strNGetNativePthreadKeyLeakLibrary = null;
        }
        if (TextUtils.isEmpty(strNGetNativePthreadKeyLeakLibrary)) {
            return "unknown";
        }
        return strNGetNativePthreadKeyLeakLibrary;
    }

    public static String LJJIIJ(File file) {
        String strNGetThreadLeakLibrary;
        if (isSoLoaded) {
            strNGetThreadLeakLibrary = nGetThreadLeakLibrary(file.getAbsolutePath());
        } else {
            strNGetThreadLeakLibrary = null;
        }
        if (TextUtils.isEmpty(strNGetThreadLeakLibrary)) {
            return "unknown";
        }
        return strNGetThreadLeakLibrary;
    }

    public static String LJJIIJZLJL(File file) {
        String strNGetThreadLeakName;
        if (isSoLoaded) {
            strNGetThreadLeakName = nGetThreadLeakName(file.getAbsolutePath());
        } else {
            strNGetThreadLeakName = null;
        }
        if (TextUtils.isEmpty(strNGetThreadLeakName)) {
            return "unknown";
        }
        return strNGetThreadLeakName;
    }

    public static void reportAnrEventFromNative(int i) {
        C1265070ius c1265070ius = C1265070ius.LJII;
        if (c1265070ius != null && c1265070ius.LJ) {
            try {
                C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                if (appMonitor != null) {
                    Iterator it = ((CopyOnWriteArrayList) appMonitor.getUserDataCenter().LJIIJJI).iterator();
                    while (it.hasNext()) {
                        try {
                            ((InterfaceC1264830iuU) it.next()).LIZ();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrManager", "handlePreANRs", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrManager", "handlePreANRs", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C1264740iuL.LIZIZ) {
                    C1265070ius.LJII.LIZJ(i, jCurrentTimeMillis);
                    return;
                }
                C1265070ius c1265070ius2 = C1265070ius.LJII;
                if (jCurrentTimeMillis - c1265070ius2.LJI >= 5000) {
                    c1265070ius2.LJI = jCurrentTimeMillis;
                    c1265070ius2.LIZ(jCurrentTimeMillis, true, null, i);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.cr.anr1.AnrManager", "onSigquitDetected", "java/lang/Throwable", ProfileManager.VERSION);
                C1265110iuw.LIZJ(th3);
            }
        }
    }

    public static long LJJIIZI(String str, boolean z) {
        if (isSoLoaded) {
            return nGetVmSize(str, z ? 1 : 0);
        }
        return 0L;
    }

    public static void LJJJIL(String str, String str2) {
        if (!isSoLoaded) {
            return;
        }
        doRegister(str, str2);
    }

    public static long LJJJLZIJ(int i, String str) {
        if (isSoLoaded) {
            return nStringDumperCreate(str, i);
        }
        return 0L;
    }

    public static void LJJJLIIL(Context context, File file) {
        String absolutePath;
        if (isSoLoaded) {
            String absolutePath2 = file.getAbsolutePath();
            String str = context.getApplicationInfo().nativeLibraryDir;
            File file2 = C1264470itu.LIZLLL.LIZIZ;
            if (!file2.exists()) {
                file2.mkdirs();
            }
            String absolutePath3 = new File(file2, C1265010ium.LIZ()).getAbsolutePath();
            int i = Build.VERSION.SDK_INT;
            C1264180itR.LIZIZ();
            File file3 = C1264180itR.LIZLLL;
            if (file3 == null) {
                absolutePath = "";
            } else {
                absolutePath = file3.getAbsolutePath();
            }
            nStartNativeCrashMonitor(i, str, absolutePath2, absolutePath3, absolutePath, C1264990iuk.LIZIZ(), C1264990iuk.LIZ().LJFF, C1264990iuk.LJIIIZ);
            return;
        }
        C1263980it7.LIZJ("npth so load fail", new Exception());
    }

    public static void handleCrashFromDumperThread(long j, int i) {
        List<ICrashCallback> list;
        C1264990iuk.LJIIIIZZ = true;
        C1265010ium c1265010ium = C1265010ium.LJ;
        if (c1265010ium != null) {
            C1265000iul c1265000iul = c1265010ium.LIZIZ;
            if (j > 0) {
                c1265000iul.getClass();
                try {
                    C1265600ivj appMonitor = MonitorManager.getAppMonitor();
                    if (appMonitor != null) {
                        Iterator<InterfaceC1266760ixb> it = appMonitor.getUserDataCenter().LJFF(CrashType.NATIVE).iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().LIZ(j, CrashType.NATIVE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.cr.cr.NativeCrashHandler", "handlePreCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.cr.cr.NativeCrashHandler", "handlePreCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            c1265000iul.LIZ.LIZ(i, j, false, C1265000iul.LIZIZ, C1265000iul.LIZJ);
            if (j > 0) {
                String strLJJIJLIJ = LJJIJLIJ(c1265000iul.LIZ.LIZ.getAbsolutePath());
                if (!TextUtils.isEmpty(strLJJIJLIJ)) {
                    Iterator<C1265510iva> it2 = MonitorManager.getCrashListenerList().iterator();
                    while (it2.hasNext()) {
                        C1265510iva next = it2.next();
                        if (next != null) {
                            C1264590iu6 userDataCenter = next.getUserDataCenter();
                            CrashType crashType = CrashType.NATIVE;
                            synchronized (userDataCenter.LJ) {
                                list = userDataCenter.LJ.getList(crashType);
                            }
                            Iterator<ICrashCallback> it3 = list.iterator();
                            while (it3.hasNext()) {
                                try {
                                    it3.next().onCrash(CrashType.NATIVE, strLJJIJLIJ, null);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.cr.cr.NativeCrashHandler", "handleMonitorCallbacks", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void LJJJJZ(int i, boolean z, boolean z2) {
        if (isSoLoaded) {
            nEnablePrioriryParams(z, z2, i);
        }
    }

    public static void LJJJZ(long j, char[] cArr, int i) {
        if (isSoLoaded) {
            nStringDumperDumpCharArray(j, cArr, i);
        }
    }

    public static void LJJL(int i, long j, String str) {
        if (isSoLoaded) {
            nStringDumperDumpString(j, str, i);
        }
    }

    public static void LJIILIIL(int i, String str, boolean z) {
        if (isSoLoaded) {
            try {
                if (Build.VERSION.SDK_INT == 23) {
                    String str2 = Build.MANUFACTURER;
                    if (!TextUtils.isEmpty(str2)) {
                        if (str2.toLowerCase(Locale.getDefault()).contains("oppo")) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.cr.jni.NativeBridge", "dumpLogcat", "java/lang/Throwable", ProfileManager.VERSION);
            }
            nDumpLogcat(str, i);
            if (z) {
                SystemClock.sleep(1000L);
            }
        }
    }
}
