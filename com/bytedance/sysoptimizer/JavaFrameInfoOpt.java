package com.bytedance.sysoptimizer;

import X.C1278600jGh;
import android.content.Context;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes21.dex */
public class JavaFrameInfoOpt {
    public static volatile boolean sInit;

    public static native int nStart(ExceptionInfo[] exceptionInfoArr, boolean z, boolean z2, boolean z3, int i);

    public static void mockCrash(boolean z) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "JavaFrameInfoOpt_mockCrash");
            transmitHandler.postDelayed(new Runnable() { // from class: com.bytedance.sysoptimizer.JavaFrameInfoOpt.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        testGetMethodParams(true, (byte) 17, 'a', (short) 52, 4369, 286331153L, 0.11f, 0.11d, "aa", new Object());
                        testGetMethodParams(false, (byte) 34, 'b', (short) 67, 8738, 572662306L, 0.22f, 0.22d, "bb", new Object());
                        testGetMethodParams(true, (byte) 51, 'c', (short) 34, 13107, 858993459L, 0.33f, 0.33d, "cc", null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.sys2.JavaFrameInfoOpt$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }

                private void testGetMethodParams(boolean z2, byte b, char c, short s, int i, long j, float f, double d, String str, Object obj) {
                    obj.hashCode();
                }
            }, 1000L);
        }
    }

    public static class ExceptionInfo {
        public String msg;
        public String type;

        public ExceptionInfo(String str, String str2) {
            this.type = str;
            this.msg = str2;
        }
    }

    public static int start(Context context, ExceptionInfo[] exceptionInfoArr, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        if (!Process.is64Bit()) {
            System.out.println("JavaFrameInfoOpt only support 64 bits");
            return 0;
        }
        if (sInit) {
            return 1;
        }
        if (SysOptimizer.loadOptimizerLibrary(context) && !sInit) {
            C1278600jGh c1278600jGh = new C1278600jGh();
            c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
            c1278600jGh.LIZIZ = true;
            ShadowHook.init(c1278600jGh.LIZ());
            int iNStart = nStart(exceptionInfoArr, z, z2, z3, i);
            sInit = true;
            mockCrash(z4);
            return iNStart;
        }
        return -1;
    }
}
