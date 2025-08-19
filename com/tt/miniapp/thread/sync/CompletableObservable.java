package com.tt.miniapp.thread.sync;

import com.bytedance.bdp.appbase.base.thread.Scheduler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes30.dex */
public class CompletableObservable<T> extends Observable implements Excutor {
    public Runnable innerAction;
    public Function<T> innerFunction;
    public CompletableFutureTask<T> task;

    @Override // com.tt.miniapp.thread.sync.Observable
    public boolean isUnSubscribe() {
        CompletableFutureTask<T> completableFutureTask = this.task;
        if (completableFutureTask == null) {
            return false;
        }
        return completableFutureTask.isUnSubscribe();
    }

    @Override // com.tt.miniapp.thread.sync.Observable
    public boolean unSubscribe() {
        CompletableFutureTask<T> completableFutureTask = this.task;
        if (completableFutureTask == null) {
            return false;
        }
        return completableFutureTask.cancel();
    }

    public CompletableObservable(Runnable runnable) {
        this.innerAction = runnable;
    }

    public CompletableObservable(Function<T> function) {
        this.innerFunction = function;
    }

    public static <M> CompletableObservable newInstance(Function<M> function) {
        if (function != null) {
            return new CompletableObservable(function);
        }
        throw new NullPointerException("function is null");
    }

    public static CompletableObservable newInstance(Runnable runnable) {
        if (runnable != null) {
            return new CompletableObservable(runnable);
        }
        throw new NullPointerException("action is null");
    }

    @Override // com.tt.miniapp.thread.sync.Observable
    public synchronized void subscribe(final Subscriber subscriber) {
        if (this.task == null) {
            Runnable runnable = this.innerAction;
            if (runnable != null) {
                this.task = new CompletableFutureTask<T>(new CompletableCallable(runnable)) { // from class: com.tt.miniapp.thread.sync.CompletableObservable.1
                    public CallbackRunnable _d_p;

                    @Override // com.tt.miniapp.thread.sync.CompletableFutureTask
                    public void onError(Throwable th) {
                        Subscriber subscriber2 = subscriber;
                        if (subscriber2 != null) {
                            subscriber2.onError(th);
                        }
                    }

                    @Override // com.tt.miniapp.thread.sync.CompletableFutureTask
                    public void onResult(T t2) {
                        Scheduler scheduler = CompletableObservable.this.mObsverSchduler;
                        if (scheduler == null) {
                            Subscriber subscriber2 = subscriber;
                            if (subscriber2 != null) {
                                subscriber2.onSuccess();
                                return;
                            }
                            return;
                        }
                        scheduler.execute(new Runnable() { // from class: com.tt.miniapp.thread.sync.CompletableObservable.1.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                Subscriber subscriber3 = subscriber;
                                if (subscriber3 != null) {
                                    subscriber3.onSuccess();
                                }
                            }
                        });
                    }
                };
            }
            Function<T> function = this.innerFunction;
            if (function != null) {
                this.task = new CompletableFutureTask<T>(new CompletableCallable(function)) { // from class: com.tt.miniapp.thread.sync.CompletableObservable.2
                    public CallbackRunnable _d_p;

                    @Override // com.tt.miniapp.thread.sync.CompletableFutureTask
                    public void onError(Throwable th) {
                        Subscriber subscriber2 = subscriber;
                        if (subscriber2 != null) {
                            subscriber2.onError(th);
                        }
                    }

                    @Override // com.tt.miniapp.thread.sync.CompletableFutureTask
                    public void onResult(final T t2) {
                        Scheduler scheduler = CompletableObservable.this.mObsverSchduler;
                        if (scheduler == null) {
                            Subscriber subscriber2 = subscriber;
                            if (subscriber2 != null) {
                                subscriber2.onSuccess(t2);
                                return;
                            }
                            return;
                        }
                        scheduler.execute(new Runnable() { // from class: com.tt.miniapp.thread.sync.CompletableObservable.2.1
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public void run() {
                                Subscriber subscriber3 = subscriber;
                                if (subscriber3 != 0) {
                                    subscriber3.onSuccess(t2);
                                }
                            }
                        });
                    }
                };
            }
            Scheduler scheduler = this.mSubScheduler;
            if (scheduler == null) {
                this.task.run();
            } else {
                scheduler.execute(this.task);
            }
        } else {
            throw new IllegalStateException("Observable has subscribed");
        }
    }
}
