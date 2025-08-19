package com.ss.android.ugc.aweme.lancet;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.crash.Npth;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class ApplicationLifecycleLancet {
    public void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        if (activityLifecycleCallbacks == null) {
            RuntimeException runtimeException = new RuntimeException("cannot register null!!!!!!!!");
            if (!"local_test".equals(AppContextManager.INSTANCE.getChannel())) {
                Npth.reportError(runtimeException);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(runtimeException);
                return;
            }
            throw runtimeException;
        }
        Origin.callVoid();
    }
}
