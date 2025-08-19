package com.tt.miniapp.thread.sync;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Callable;

/* loaded from: classes30.dex */
public abstract class CompletableFutureTask<V> implements Runnable {
    public CallbackRunnable _d_p;
    public Callable<V> callable;
    public volatile int state;

    public abstract void onError(Throwable th);

    public abstract void onResult(V v);

    public boolean cancel() {
        if (this.state != 0 && this.state != 4) {
            return false;
        }
        this.state = 4;
        return true;
    }

    public boolean isCancelled() {
        if (this.state >= 4) {
            return true;
        }
        return false;
    }

    public boolean isUnSubscribe() {
        if (this.state >= 2) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.state != 0) {
            return;
        }
        this.state = 1;
        try {
            onResult(this.callable.call());
            this.state = 2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.thr2.sy.com384", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            onError(th);
            this.state = 3;
        }
    }

    public CompletableFutureTask(Callable<V> callable) {
        if (callable != null) {
            this.callable = callable;
            this.state = 0;
            return;
        }
        throw new NullPointerException("callable should not null");
    }
}
