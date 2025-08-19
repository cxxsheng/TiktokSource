package com.bytedance.monitor.collector;

import X.C1284800jQh;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class BinderMonitor extends AbsMonitor {
    public static final List<C1284800jQh> LJFF = new ArrayList(CameraPositionSearchWaitTime.DEFAULT);
    public static final Object LJI = new Object();
    public static volatile int LJII = 0;

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJII(int i) {
    }

    public static String getStacktrace() {
        return Log.getStackTraceString(new Exception());
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, String> LIZIZ() {
        try {
            return new Pair<>(this.LIZ, LJFF.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.bin10", "dumpInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static List LJIIIIZZ() {
        ArrayList arrayList = new ArrayList();
        synchronized (LJI) {
            int i = 0;
            if (((ArrayList) LJFF).size() < 200) {
                while (true) {
                    List<C1284800jQh> list = LJFF;
                    if (i >= ((ArrayList) list).size()) {
                        break;
                    }
                    arrayList.add(((ArrayList) list).get(i));
                    i++;
                }
            } else {
                while (i < 200) {
                    arrayList.add(((ArrayList) LJFF).get(((LJII + i) + 1) % CameraPositionSearchWaitTime.DEFAULT));
                    i++;
                }
            }
        }
        return arrayList;
    }

    public BinderMonitor(int i) {
        super(i, "binder_monitor");
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, String> LIZJ(long j, long j2) {
        C1284800jQh c1284800jQh;
        try {
            String str = this.LIZ;
            List listLJIIIIZZ = LJIIIIZZ();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) listLJIIIIZZ;
            int size = arrayList2.size();
            do {
                size--;
                if (size < 0) {
                    break;
                }
                c1284800jQh = (C1284800jQh) arrayList2.get(size);
                if (c1284800jQh.LIZ < j2 || c1284800jQh.LIZIZ > j) {
                    arrayList.add(c1284800jQh);
                }
            } while (c1284800jQh.LIZIZ >= j);
            return new Pair<>(str, arrayList.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.bin10", "dumpInfosRange", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LIZLLL(long j, long j2, long j3) {
        PerfMonitorManager.getInstance().getLogInstance();
    }

    public static void saveBinderInfo(long j, long j2, long j3) {
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        synchronized (LJI) {
            if (LJII >= 200) {
                LJII -= CameraPositionSearchWaitTime.DEFAULT;
            }
            List<C1284800jQh> list = LJFF;
            if (((ArrayList) list).size() >= 200) {
                C1284800jQh c1284800jQh = (C1284800jQh) ((ArrayList) list).get(LJII);
                c1284800jQh.LIZ = j;
                c1284800jQh.LIZIZ = j2;
                c1284800jQh.LIZJ = j3;
                c1284800jQh.LIZLLL = stackTrace;
            } else {
                C1284800jQh c1284800jQh2 = new C1284800jQh();
                c1284800jQh2.LIZ = j;
                c1284800jQh2.LIZIZ = j2;
                c1284800jQh2.LIZJ = j3;
                c1284800jQh2.LIZLLL = stackTrace;
                ((ArrayList) list).add(c1284800jQh2);
            }
            LJII++;
        }
    }
}
