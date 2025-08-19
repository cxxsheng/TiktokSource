package com.bytedance.common.jato.memory.LeakRepair;

import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class LeakDetectStrategy {
    public static Handler mHandler;
    public static final LeakRepair2 mRepairer;

    public static LeakRepair2 getRepairer() {
        return mRepairer;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LeakDetectStrategy_<clinit>_mHandler");
        mHandler = transmitHandler;
        mRepairer = new LeakRepair2();
    }

    public static void waitForIdleForRefWatchers(final List<RefWatcher> list) {
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.common.jato.memory.LeakRepair.LeakDetectStrategy.2
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                try {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        LeakDetectStrategy.mRepairer.repair((RefWatcher) it.next());
                    }
                    return false;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.jat5.mem.LeakRepair.LeakDetectStrategy$2", "queueIdle", "java/lang/Throwable", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(th);
                    return false;
                }
            }
        });
    }

    public static void updateLeakedRefWatchers(List<RefWatcher> list) {
        final ArrayList arrayList = new ArrayList();
        for (RefWatcher refWatcher : list) {
            refWatcher.refreshGcTime();
            if (!refWatcher.isTargetReclaimed() && !refWatcher.isRepaired()) {
                if (refWatcher.isLeaked()) {
                    arrayList.add(refWatcher);
                    list.remove(refWatcher);
                }
            } else {
                list.remove(refWatcher);
            }
        }
        mHandler.post(new Runnable() { // from class: com.bytedance.common.jato.memory.LeakRepair.LeakDetectStrategy.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LeakDetectStrategy.waitForIdleForRefWatchers(arrayList);
            }
        });
    }
}
