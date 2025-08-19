package io.reactivex.internal.schedulers;

import X.AbstractC1633840sVf;
import X.C1634170sWC;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public final class TrampolineScheduler extends Scheduler {
    public static final TrampolineScheduler a = new TrampolineScheduler();

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        return new C1634170sWC();
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable) {
        ObjectHelper.requireNonNull(runnable, "run is null");
        runnable.run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            timeUnit.sleep(j);
            ObjectHelper.requireNonNull(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e) {
            ThreadMethodProxy.currentThread().interrupt();
            RxJavaPlugins.LIZJ(e);
        }
        return EmptyDisposable.INSTANCE;
    }
}
