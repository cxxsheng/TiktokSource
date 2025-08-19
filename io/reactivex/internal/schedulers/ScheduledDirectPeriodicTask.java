package io.reactivex.internal.schedulers;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    public static final long serialVersionUID = 1811839108042568751L;
    public CallbackRunnable _d_p;

    @Override // io.reactivex.internal.schedulers.AbstractDirectTask
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.runner = ThreadMethodProxy.currentThread();
        try {
            this.runnable.run();
            this.runner = null;
        } catch (Throwable th) {
            this.runner = null;
            lazySet(AbstractDirectTask.FINISHED);
            RxJavaPlugins.LIZJ(th);
        }
    }

    public ScheduledDirectPeriodicTask(Runnable runnable) {
        super(runnable);
    }
}
