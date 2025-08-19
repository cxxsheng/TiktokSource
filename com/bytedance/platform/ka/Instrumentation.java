package com.bytedance.platform.ka;

import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class Instrumentation extends android.app.Instrumentation {
    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        super.callApplicationOnCreate(application);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Instrumentation_callApplicationOnCreate");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Ha3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.startService("com.ss.android.push.daemon.PushService");
                this.a.startService("com.ss.android.push.daemon.PushProcessService");
            }
        }, 200L);
    }

    public void startService(String str) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(getContext().getPackageName(), str));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(getContext(), intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pla.ka.Instrumentation", "stser", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
