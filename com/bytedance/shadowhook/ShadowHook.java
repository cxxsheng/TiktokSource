package com.bytedance.shadowhook;

import X.C1278600jGh;
import X.C1278610jGi;
import X.C1278630jGk;
import X.InterfaceC1278620jGj;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public final class ShadowHook {
    public static final InterfaceC1278620jGj defaultLibLoader = null;
    public static final int defaultMode = Mode.SHARED.getValue();
    public static long initCostMs = -1;
    public static int initErrno = 2;
    public static boolean inited;

    public enum RecordItem {
        TIMESTAMP,
        CALLER_LIB_NAME,
        OP,
        LIB_NAME,
        SYM_NAME,
        SYM_ADDR,
        NEW_ADDR,
        BACKUP_LEN,
        ERRNO,
        STUB
    }

    public static native String nativeGetArch();

    public static native boolean nativeGetDebuggable();

    public static native int nativeGetInitErrno();

    public static native int nativeGetMode();

    public static native boolean nativeGetRecordable();

    public static native String nativeGetRecords(int i);

    public static native String nativeGetVersion();

    public static native int nativeInit(int i, boolean z);

    public static native void nativeSetDebuggable(boolean z);

    public static native void nativeSetRecordable(boolean z);

    public static native String nativeToErrmsg(int i);

    public enum Mode {
        SHARED(0),
        UNIQUE(1);

        public final int value;

        public int getValue() {
            return this.value;
        }

        Mode(int i) {
            this.value = i;
        }
    }

    public static long getInitCostMs() {
        return initCostMs;
    }

    public static int getInitErrno() {
        return initErrno;
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public static int init() {
        return init(null);
    }

    public static boolean loadLibrary() {
        return loadLibrary(null);
    }

    public static String getArch() {
        if (isInitedOk()) {
            return nativeGetArch();
        }
        return "unknown";
    }

    public static boolean getDebuggable() {
        if (isInitedOk()) {
            return nativeGetDebuggable();
        }
        return false;
    }

    public static boolean getRecordable() {
        if (isInitedOk()) {
            return nativeGetRecordable();
        }
        return false;
    }

    public static Mode getMode() {
        if (isInitedOk()) {
            Mode mode = Mode.SHARED;
            if (mode.getValue() != nativeGetMode()) {
                return Mode.UNIQUE;
            }
            return mode;
        }
        return Mode.SHARED;
    }

    public static boolean isInitedOk() {
        if (inited) {
            if (initErrno == 0) {
                return true;
            }
            return false;
        }
        if (!loadLibrary()) {
            return false;
        }
        try {
            int iNativeGetInitErrno = nativeGetInitErrno();
            if (iNativeGetInitErrno != 2) {
                initErrno = iNativeGetInitErrno;
                inited = true;
                if (iNativeGetInitErrno == 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.shadowhook.ShadowHook", "isInitedOk", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static void setDebuggable(boolean z) {
        if (isInitedOk()) {
            nativeSetDebuggable(z);
        }
    }

    public static void setRecordable(boolean z) {
        if (isInitedOk()) {
            nativeSetRecordable(z);
        }
    }

    public static boolean loadLibrary(C1278610jGi c1278610jGi) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("shadowhook");
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.shadowhook.ShadowHook", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String toErrmsg(int i) {
        if (i == 0) {
            return "OK";
        }
        if (i == 1) {
            return "Pending task";
        }
        if (i == 2) {
            return "Not initialized";
        }
        if (i == 100) {
            return "Load libshadowhook.so failed";
        }
        if (i == 101) {
            return "Init exception";
        }
        if (isInitedOk()) {
            return nativeToErrmsg(i);
        }
        return "Unknown";
    }

    public static String getRecords(RecordItem... recordItemArr) {
        if (isInitedOk()) {
            int i = 0;
            for (RecordItem recordItem : recordItemArr) {
                switch (C1278630jGk.LIZ[recordItem.ordinal()]) {
                    case 1:
                        i |= 1;
                        break;
                    case 2:
                        i |= 2;
                        break;
                    case 3:
                        i |= 4;
                        break;
                    case 4:
                        i |= 8;
                        break;
                    case 5:
                        i |= 16;
                        break;
                    case 6:
                        i |= 32;
                        break;
                    case 7:
                        i |= 64;
                        break;
                    case 8:
                        i |= 128;
                        break;
                    case 9:
                        i |= 256;
                        break;
                    case 10:
                        i |= 512;
                        break;
                }
            }
            if (i == 0) {
                i = 1023;
            }
            return nativeGetRecords(i);
        }
        return null;
    }

    public static synchronized int init(C1278610jGi c1278610jGi) {
        if (inited) {
            return initErrno;
        }
        inited = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1278610jGi == null) {
            c1278610jGi = new C1278600jGh().LIZ();
        }
        if (!loadLibrary(c1278610jGi)) {
            initErrno = 100;
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initErrno;
        }
        try {
            initErrno = nativeInit(c1278610jGi.LIZ, c1278610jGi.LIZIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.shadowhook.ShadowHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
            initErrno = 101;
        }
        boolean z = c1278610jGi.LIZJ;
        if (z) {
            try {
                nativeSetRecordable(z);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.shadowhook.ShadowHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
                initErrno = 101;
            }
        }
        initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
        return initErrno;
    }
}
