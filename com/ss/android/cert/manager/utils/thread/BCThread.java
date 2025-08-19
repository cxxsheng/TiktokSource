package com.ss.android.cert.manager.utils.thread;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
public class BCThread implements Runnable {
    public static volatile ExecutorService CACHED_EXECUTOR;
    public CallbackRunnable _d_p;
    public Runnable mRunnable;

    public BCThread() {
        this(null);
    }

    public void start() {
        getCachedExecutor().execute(this);
    }

    public static ExecutorService getCachedExecutor() {
        if (CACHED_EXECUTOR == null) {
            synchronized (BCThread.class) {
                if (CACHED_EXECUTOR == null) {
                    CACHED_EXECUTOR = TTExecutors.getNormalExecutor();
                }
            }
        }
        return CACHED_EXECUTOR;
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.mRunnable;
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.cer.man.ut.thr2.BCThread", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void setExecutorService(ExecutorService executorService) {
        CACHED_EXECUTOR = executorService;
    }

    public static void submitRunnable(Runnable runnable) {
        getCachedExecutor().execute(runnable);
    }

    public BCThread(Runnable runnable) {
        this.mRunnable = runnable;
    }
}
