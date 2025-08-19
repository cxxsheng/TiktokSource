package com.tt.miniapp.thread.sync;

import com.bytedance.bdp.appbase.base.thread.Scheduler;

/* loaded from: classes4.dex */
public abstract class Observable<T> {
    public Scheduler mObsverSchduler;
    public Scheduler mSubScheduler;

    public abstract boolean isUnSubscribe();

    public abstract void subscribe(Subscriber<T> subscriber);

    public abstract boolean unSubscribe();

    public void subscribeSimple() {
        subscribe(null);
    }

    public Observable observeOn(Scheduler scheduler) {
        this.mObsverSchduler = scheduler;
        return this;
    }

    public Observable schudleOn(Scheduler scheduler) {
        this.mSubScheduler = scheduler;
        return this;
    }

    public static <T> Observable<T> create(Function<T> function) {
        return CompletableObservable.newInstance(function);
    }

    public static Observable create(Runnable runnable) {
        return CompletableObservable.newInstance(runnable);
    }
}
