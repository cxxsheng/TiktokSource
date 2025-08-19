package com.tt.miniapp.thread;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.thread.Scheduler;
import com.bytedance.bdp.appbase.base.thread.ThreadPools;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;

/* loaded from: classes4.dex */
public class ThreadUtil {
    public static boolean isUIThread() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static void cancelUIRunnable(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        BdpPool.cancelRunnable(runnable);
    }

    public static void runOnUIThread(Runnable runnable) {
        runOnUIThread(runnable, true);
    }

    public static void runOnUIThreadAtFront(Runnable runnable) {
        runOnUIThreadAtFront(runnable, true);
    }

    public static void runNotOnUIThread(Runnable runnable) {
        if (isUIThread()) {
            ThreadPools.defaults().execute(runnable);
        } else {
            BdpPool.directRun(runnable);
        }
    }

    public static Thread getThread(Runnable runnable, String str) {
        return new TransmitThread(runnable, str);
    }

    public static void runOnWorkThread(Runnable runnable, Scheduler scheduler) {
        runOnWorkThread(runnable, scheduler, true);
    }

    public static void runOnUIThread(Runnable runnable, long j) {
        if (j <= 0) {
            BdpPool.runOnMain(runnable);
        } else {
            BdpPool.postMain(j, runnable);
        }
    }

    public static void runOnUIThread(Runnable runnable, boolean z) {
        if (isUIThread() && z) {
            BdpPool.directRun(runnable);
        } else {
            BdpPool.runOnMain(runnable);
        }
    }

    public static void runOnUIThreadAtFront(Runnable runnable, boolean z) {
        if (isUIThread() && z) {
            BdpPool.directRun(runnable);
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.head();
        builder.onMain();
        builder.runnable(runnable);
        builder.start();
    }

    public static void runOnWorkThread(Runnable runnable, Scheduler scheduler, boolean z) {
        if (!z && !isUIThread()) {
            BdpPool.directRun(runnable);
        } else {
            scheduler.execute(runnable);
        }
    }
}
