package com.bytedance.monitor.collector;

import X.C1284940jQv;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class IOMonitor extends AbsMonitor {
    public static final List<C1284940jQv> LJFF = new ArrayList(100);
    public static final Object LJI = new Object();
    public static volatile int LJII = 0;

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LJII(int i) {
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZIZ() {
        try {
            return new Pair<>(this.LIZ, LJFF.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.IOMonitor", "dumpInfo", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public IOMonitor(int i) {
        super(i, "io_monitor");
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final Pair<String, ?> LIZJ(long j, long j2) {
        C1284940jQv c1284940jQv;
        try {
            String str = this.LIZ;
            ArrayList arrayList = new ArrayList();
            synchronized (LJI) {
                int i = 0;
                if (((ArrayList) LJFF).size() < 100) {
                    while (true) {
                        List<C1284940jQv> list = LJFF;
                        if (i >= ((ArrayList) list).size()) {
                            break;
                        }
                        arrayList.add(((ArrayList) list).get(i));
                        i++;
                    }
                } else {
                    while (i < 100) {
                        arrayList.add(((ArrayList) LJFF).get(((LJII + i) + 1) % 100));
                        i++;
                    }
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            do {
                size--;
                if (size < 0) {
                    break;
                }
                c1284940jQv = (C1284940jQv) arrayList.get(size);
                if (c1284940jQv.LIZ < j2 || c1284940jQv.LIZIZ > j) {
                    arrayList2.add(c1284940jQv);
                }
            } while (c1284940jQv.LIZIZ >= j);
            return new Pair<>(str, arrayList2.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.IOMonitor", "dumpInfosRange", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.monitor.collector.AbsMonitor
    public final void LIZLLL(long j, long j2, long j3) {
        PerfMonitorManager.getInstance().getLogInstance();
    }

    public static void saveIOInfo(long j, long j2, long j3, long j4, String str, String str2) {
        synchronized (LJI) {
            if (LJII >= 100) {
                LJII -= 100;
            }
            List<C1284940jQv> list = LJFF;
            if (((ArrayList) list).size() >= 100) {
                C1284940jQv c1284940jQv = (C1284940jQv) ((ArrayList) list).get(LJII);
                c1284940jQv.LIZ = j;
                c1284940jQv.LIZIZ = j2;
                c1284940jQv.LIZJ = j4;
                c1284940jQv.LIZLLL = str;
                c1284940jQv.LJ = str2;
            } else {
                C1284940jQv c1284940jQv2 = new C1284940jQv();
                c1284940jQv2.LIZ = j;
                c1284940jQv2.LIZIZ = j2;
                c1284940jQv2.LIZJ = j4;
                c1284940jQv2.LIZLLL = str;
                c1284940jQv2.LJ = str2;
                ((ArrayList) list).add(c1284940jQv2);
            }
            LJII++;
        }
    }
}
