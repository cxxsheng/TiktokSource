package com.bytedance.osfix;

import X.C783480Uhb;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.bytehook.ByteHook;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes13.dex */
public class NativeToolUtil {
    public static final TransmitHandler LIZ;

    public static native void fixGetSetEnvCall();

    public static native void fixGpuTimeout();

    public static native void hookGetSetEnvCall();

    public static native void logSoLoader(long j);

    public static native void nativeCrash();

    public static native void nlogcatI(String str);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("osfix");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NativeToolUtil_<clinit>_mHandler");
        LIZ = transmitHandler;
    }

    public static void LIZ(Context context) {
        if (C783480Uhb.LIZ(context)) {
            ByteHook.init();
            fixGetSetEnvCall();
        }
    }

    public static void alogDelay(final String str, long j) {
        if (j > 0) {
            LIZ.postDelayed(new Runnable() { // from class: X.0Uha
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ALog.i("javaNativeToolUtil", str);
                }
            }, j);
        } else {
            ALog.i("javaNativeToolUtil", str);
        }
    }
}
