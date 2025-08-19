package com.bytedance.live.livelink.kmp.impl.base.thread;

import X.C0P9S;
import X.C0P9V;
import Y.AActionS579S0100000_15;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TaskExecutor {
    public final Scheduler LIZ;
    public final AtomicLong LIZIZ;
    public final AtomicBoolean LIZJ;
    public final ConcurrentHashMap<Long, Disposable> LIZLLL;
    public final PublishSubject<C0P9V> LJ;
    public final CompositeDisposable LJFF;
    public final AtomicLong LJI;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" shutdown");
        C0P9S.LIZJ("TaskExecutor", StringBuilderCache.release(sb));
        if (!this.LIZJ.compareAndSet(false, true)) {
            C0P9S.LIZLLL("TaskExecutor", "It has already been shut down or is currently in the process of shutting down.");
            return;
        }
        try {
            Observable<Long> observableInterval = Observable.interval(0L, 100, TimeUnit.MILLISECONDS, this.LIZ);
            Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
            final ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 741);
            observableInterval.takeUntil(new Predicate(aLambdaS899S0100000_15) { // from class: X.0P9W
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS899S0100000_15, "function");
                    this.a = aLambdaS899S0100000_15;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(269), 320), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(270), 320), new AActionS579S0100000_15(this, 8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.thr2.TaskExecutor", "shu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shutdown exception=");
            sb2.append(e.getMessage());
            C0P9S.LIZIZ("TaskExecutor", StringBuilderCache.release(sb2));
        }
    }

    public TaskExecutor(Scheduler scheduler) {
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        this.LIZ = scheduler;
        this.LIZIZ = new AtomicLong(0L);
        this.LIZJ = new AtomicBoolean(false);
        this.LIZLLL = new ConcurrentHashMap<>();
        PublishSubject<C0P9V> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LJ = publishSubjectCreate;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJFF = compositeDisposable;
        this.LJI = new AtomicLong(0L);
        compositeDisposable.add(publishSubjectCreate.observeOn(scheduler).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 740), 320)));
    }

    public final long LIZIZ(long j, final String taskInfo, Function0 task) {
        boolean z;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        if (this.LIZJ.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submit task ");
            sb.append(taskInfo);
            sb.append(" failed because current TaskExecutor is disposed");
            C0P9S.LIZIZ("TaskExecutor", StringBuilderCache.release(sb));
            return -1L;
        }
        if (ThreadMethodProxy.currentThread().getId() == this.LJI.get()) {
            z = true;
        } else {
            z = false;
        }
        if (j <= 0 && z) {
            try {
                task.invoke();
                return -2L;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.ba.thr2.TaskExecutor", "submit", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invoke sameThread exception task=");
                sb2.append(taskInfo);
                sb2.append(" exception=");
                sb2.append(e.getMessage());
                sb2.append(" \n stackTrace ");
                sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(e));
                C0P9S.LIZIZ("TaskExecutor", StringBuilderCache.release(sb2));
                return -2L;
            }
        }
        final long jIncrementAndGet = this.LIZIZ.incrementAndGet();
        final C0P9V c0p9v = new C0P9V(jIncrementAndGet, taskInfo, task);
        if (j <= 0) {
            j = 0;
        }
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS, this.LIZ);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        observableTimer.flatMap(new AFunctionS448S0100000_15(new Function1<Long, ObservableSource<? extends Unit>>() { // from class: com.bytedance.live.livelink.kmp.impl.base.thread.TaskExecutor$submit$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends Unit> invoke(Long l) {
                Long it = l;
                Intrinsics.checkNotNullParameter(it, "it");
                try {
                    this.this$0.LJ.onNext(c0p9v);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.ba.thr2.TaskExecutor$submit$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("emit task taskId=");
                    sb3.append(jIncrementAndGet);
                    sb3.append(' ');
                    sb3.append(taskInfo);
                    sb3.append(" exception=");
                    sb3.append(e2.getMessage());
                    C0P9S.LIZIZ("TaskExecutor", StringBuilderCache.release(sb3));
                }
                Observable observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
                return observableEmpty;
            }
        }, 17)).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(this, jIncrementAndGet, 25), 320)).subscribe();
        return jIncrementAndGet;
    }
}
