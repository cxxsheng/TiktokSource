package com.bytedance.bdp.appbase.base.thread;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;

/* loaded from: classes4.dex */
public class BdpThreadUtil {
    public static void runOnUIThread(Runnable runnable) {
        BdpPool.runOnMain(runnable);
    }

    public static void runOnWorkIO(Runnable runnable) {
        BdpPool.postIOQuickly(runnable);
    }

    public static void runOnWorkThread(Runnable runnable) {
        BdpPool.executeQuickly(runnable);
    }

    public static void runOnUIThread(Runnable runnable, long j) {
        if (j <= 0) {
            BdpPool.runOnMain(runnable);
        } else {
            BdpPool.postMain(j, runnable);
        }
    }

    public static void runOnUIThread(Runnable runnable, boolean z) {
        if (z) {
            BdpPool.runOnMain(runnable);
        } else {
            BdpPool.postMain(runnable);
        }
    }
}
