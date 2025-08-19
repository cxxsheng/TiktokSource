package com.ss.android.ugc.aweme.lancet;

import O.O;
import android.os.Build;
import android.util.Log;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationHandler;
import java.util.Map;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class ProxyLancet {

    public static class LiveHostLog implements IHostLog {
        @Override // com.bytedance.android.livehostapi.platform.IHostLog
        public void flush() {
        }

        @Override // com.bytedance.android.livehostapi.platform.IHostLog
        public void logV3(String str, Map<String, String> map) {
        }

        public LiveHostLog() {
            ServiceManager.registerService(IHostLog.class, this);
        }
    }

    public static Object newProxyInstance(ClassLoader classLoader, Class<?>[] clsArr, InvocationHandler invocationHandler) {
        try {
            if (Build.VERSION.SDK_INT == 23 && clsArr != null && clsArr.length == 1 && clsArr[0] == IHostLog.class) {
                IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
                if (iHostLog == null) {
                    return new LiveHostLog();
                }
                return iHostLog;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.pro232", "nepro3ins1", "java/lang/Throwable", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(th, O.C("newProxyInstance\n", Log.getStackTraceString(th)));
        }
        return Origin.callThrowOne();
    }
}
