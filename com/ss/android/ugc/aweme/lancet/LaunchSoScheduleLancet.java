package com.ss.android.ugc.aweme.lancet;

import X.C2272201Dpv;
import X.C2272211Dpw;
import X.C2272231Dpy;
import X.C709802j7;
import X.C974000bLP;
import X.RunnableC2272241Dpz;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.LaunchSoLoadWindowConfig;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import me.ele.lancet.base.Origin;

/* loaded from: classes46.dex */
public class LaunchSoScheduleLancet {
    public static boolean isHook() {
        if (C2272231Dpy.LIZLLL && C709802j7.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static void loadLibrary(String str) {
        long jUptimeMillis = SystemClock.uptimeMillis() - C2272231Dpy.LJI;
        C974000bLP.LIZIZ(str);
        Origin.callVoid();
        C974000bLP.LIZ(str, true);
        postSoLoad(jUptimeMillis, str, C2272231Dpy.LJIILLIIL);
    }

    public static void scheduleSo(String str) {
        ConcurrentLinkedDeque<C2272211Dpw> concurrentLinkedDeque;
        ConcurrentLinkedDeque<C2272201Dpv> concurrentLinkedDeque2 = C2272231Dpy.LJII;
        if (concurrentLinkedDeque2 != null && concurrentLinkedDeque2.size() > 0 && (concurrentLinkedDeque = C2272231Dpy.LJIIIIZZ) != null && concurrentLinkedDeque.peek() != null && Objects.equals(C2272231Dpy.LJIIIIZZ.peek().LIZ, str)) {
            C2272211Dpw c2272211DpwPoll = C2272231Dpy.LJIIIIZZ.poll();
            C2272231Dpy c2272231DpyLIZ = C2272231Dpy.LIZ();
            long jLongValue = c2272211DpwPoll.LIZIZ - ((Number) LaunchSoLoadWindowConfig.LIZIZ.getValue()).longValue();
            int i = c2272211DpwPoll.LIZJ;
            c2272231DpyLIZ.getClass();
            c2272231DpyLIZ.LIZIZ.execute(new RunnableC2272241Dpz(c2272231DpyLIZ, jLongValue, SystemClock.uptimeMillis(), i));
        }
    }

    public static void postSoLoad(long j, String str, int i) {
        if (isHook()) {
            if (C2272231Dpy.LJ && ThreadMethodProxy.currentThread().getName().equals(C2272231Dpy.LJFF)) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - C2272231Dpy.LJI;
            ConcurrentHashMap<String, C2272201Dpv> concurrentHashMap = C2272231Dpy.LJIIJ;
            if (concurrentHashMap.get(str) == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                Looper.myLooper();
                concurrentHashMap.put(str, new C2272201Dpv(j, jUptimeMillis, str, i, str));
            }
            scheduleSo(str);
        }
    }
}
