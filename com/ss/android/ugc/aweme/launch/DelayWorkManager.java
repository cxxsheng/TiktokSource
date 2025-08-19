package com.ss.android.ugc.aweme.launch;

import X.C1238880iEd;
import X.C1238890iEe;
import X.C1238910iEg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS66S0001000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DelayWorkManager {
    public final HashMap<String, GroupWork> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(469));
    public final Lazy LIZJ;

    public abstract class GroupWork implements Runnable {
        public CallbackRunnable _d_p;
        public final String a;
        public volatile int b;
        public final LinkedList<Runnable> c;
        public volatile boolean d;
        public volatile boolean e;
        public final /* synthetic */ DelayWorkManager f;

        public boolean LIZJ() {
            return false;
        }

        public abstract GroupWork LIZLLL();

        public abstract void LJFF();

        public final void LIZIZ() {
            this.d = true;
            synchronized (this.c) {
                this.c.clear();
            }
        }

        public final Runnable LJ() {
            Runnable runnable;
            synchronized (this.c) {
                runnable = (Runnable) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(this.c);
            }
            return runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.d) {
                return;
            }
            this.e = true;
            LJFF();
            AFLambdaS365S0000000_12 predict = AFLambdaS365S0000000_12.get$arr$(465);
            ALambdaS552S0200000_27 aLambdaS552S0200000_27 = new ALambdaS552S0200000_27(this.f, this, 33);
            synchronized (this) {
                Intrinsics.checkNotNullParameter(predict, "predict");
                this.b--;
                if (((Boolean) predict.invoke(Integer.valueOf(this.b))).booleanValue()) {
                    aLambdaS552S0200000_27.invoke();
                }
            }
        }

        public final void LIZ(Runnable work) {
            Intrinsics.checkNotNullParameter(work, "work");
            synchronized (this.c) {
                if (this.d) {
                    return;
                }
                this.c.add(work);
            }
        }

        public GroupWork(DelayWorkManager delayWorkManager, String groupName) {
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            this.f = delayWorkManager;
            this.a = groupName;
            this.b = 1;
            this.c = new LinkedList<>();
        }
    }

    public final void LIZ(GroupWork work) {
        Intrinsics.checkNotNullParameter(work, "work");
        LIZIZ(work.a);
    }

    public final GroupWork LJFF(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        return this.LIZ.get(groupName);
    }

    public DelayWorkManager(int i) {
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS66S0001000_16(i, 0));
    }

    public final void LIZIZ(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        synchronized (this.LIZ) {
            GroupWork groupWork = this.LIZ.get(groupName);
            if (groupWork != null) {
                groupWork.LIZIZ();
                this.LIZ.remove(groupName);
            }
        }
    }

    public final void LJ(GroupWork work) {
        Intrinsics.checkNotNullParameter(work, "work");
        if (!this.LIZ.isEmpty()) {
            synchronized (this.LIZ) {
                if (!this.LIZ.isEmpty()) {
                    if (!work.d && (!work.e || !work.LIZJ())) {
                        ((ExecutorService) this.LIZJ.getValue()).submit(work);
                    }
                    this.LIZ.remove(work.a);
                }
            }
        }
    }

    public final void LIZJ(long j, Runnable work) {
        GroupWork groupWorkLJII;
        Intrinsics.checkNotNullParameter(work, "work");
        if (work instanceof GroupWork) {
            groupWorkLJII = (GroupWork) work;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("default_");
            sb.append(C1238910iEg.LIZ.getAndIncrement());
            groupWorkLJII = LJII(work, StringBuilderCache.release(sb), false);
        }
        LIZLLL(groupWorkLJII, j);
    }

    public final void LIZLLL(GroupWork work, long j) {
        Intrinsics.checkNotNullParameter(work, "work");
        if (j > 0 && !work.d) {
            ((ScheduledExecutorService) this.LIZIZ.getValue()).schedule(work, j, TimeUnit.MILLISECONDS);
        } else {
            if (work.d) {
                return;
            }
            ((ScheduledExecutorService) this.LIZIZ.getValue()).submit(work);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, "predict");
        r1 = r3.b;
        r3.b = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (((java.lang.Boolean) r4.invoke(java.lang.Integer.valueOf(r1))).booleanValue() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        r2.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0069, code lost:
    
        monitor-exit(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        r4 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(466);
        r2 = new kotlin.jvm.internal.ALambdaS155S1200000_27(r5, r6, r3, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        monitor-enter(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork LJI(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.launch.DelayWorkManager$GroupWork> r0 = r5.LIZ
            java.lang.Object r3 = r0.get(r6)
            com.ss.android.ugc.aweme.launch.DelayWorkManager$GroupWork r3 = (com.ss.android.ugc.aweme.launch.DelayWorkManager.GroupWork) r3
            if (r3 == 0) goto L6a
            if (r7 == 0) goto L20
            boolean r0 = r3 instanceof X.C1238880iEd
            if (r0 == 0) goto L47
        L10:
            r0 = 466(0x1d2, float:6.53E-43)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r4 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r4 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r4
            kotlin.jvm.internal.ALambdaS155S1200000_27 r2 = new kotlin.jvm.internal.ALambdaS155S1200000_27
            r0 = 0
            r2.<init>(r5, r6, r3, r0)
            monitor-enter(r3)
            goto L25
        L20:
            boolean r0 = r3 instanceof X.C1238890iEe
            if (r0 == 0) goto L47
            goto L10
        L25:
            java.lang.String r0 = "predict"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)     // Catch: java.lang.Throwable -> L44
            int r1 = r3.b     // Catch: java.lang.Throwable -> L44
            int r0 = r1 + 1
            r3.b = r0     // Catch: java.lang.Throwable -> L44
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L44
            java.lang.Object r0 = r4.invoke(r0)     // Catch: java.lang.Throwable -> L44
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L44
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L44
            if (r0 == 0) goto L69
            r2.invoke()     // Catch: java.lang.Throwable -> L44
            goto L69
        L44:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L47:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "GroupWork "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " has been registered with different type "
            r1.append(r0)
            java.lang.Class r0 = r3.getClass()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L69:
            monitor-exit(r3)
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.launch.DelayWorkManager.LJI(java.lang.String, boolean):com.ss.android.ugc.aweme.launch.DelayWorkManager$GroupWork");
    }

    public final GroupWork LJII(Runnable work, String groupName, boolean z) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(work, "work");
        GroupWork groupWorkLJI = LJI(groupName, z);
        if (groupWorkLJI == null) {
            synchronized (this.LIZ) {
                groupWorkLJI = LJI(groupName, z);
                if (groupWorkLJI == null) {
                    if (z) {
                        groupWorkLJI = new C1238880iEd(this, groupName);
                    } else {
                        groupWorkLJI = new C1238890iEe(this, groupName);
                    }
                    this.LIZ.put(groupName, groupWorkLJI);
                }
            }
        }
        groupWorkLJI.LIZ(work);
        return groupWorkLJI;
    }
}
