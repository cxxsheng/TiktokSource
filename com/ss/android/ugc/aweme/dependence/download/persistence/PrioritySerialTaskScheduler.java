package com.ss.android.ugc.aweme.dependence.download.persistence;

import X.AbstractC2311221FSb;
import X.C185R;
import X.C1FSY;
import X.C1FSZ;
import X.InterfaceC1392240mDz;
import X.InterfaceC2311231FSc;
import Y.ACallableS141S0200000_50;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrioritySerialTaskScheduler<Param, Target> implements InterfaceC1392240mDz<Param, Target> {
    public final AbstractC2311221FSb<Param, Target> LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public InterfaceC2311231FSc LJ;
    public boolean LJFF;
    public final Queue<C1FSZ<Param, Target>> LJI;
    public final Queue<C1FSZ<Param, Target>> LJII;
    public final Queue<C1FSZ<Param, Target>> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final Lazy LJIIJJI;
    public final AtomicInteger LJIIL;
    public final List<Param> LJIILIIL;

    public final C185R<Param, C1FSY<Param, Target>> LJ() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C185R) value;
    }

    public final void LJIIJJI() {
        LJIIIZ(new Function0<Unit>(this) { // from class: com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler$start$1
            public final /* synthetic */ PrioritySerialTaskScheduler<Param, Target> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                PrioritySerialTaskScheduler<Param, Target> prioritySerialTaskScheduler = this.this$0;
                prioritySerialTaskScheduler.LJFF = true;
                ((ConcurrentLinkedQueue) prioritySerialTaskScheduler.LJI).clear();
                Collection mInitParam = prioritySerialTaskScheduler.LJIILIIL;
                Intrinsics.checkNotNullExpressionValue(mInitParam, "mInitParam");
                for (Object obj : mInitParam) {
                    AbstractC2311221FSb<Param, Target> abstractC2311221FSb = prioritySerialTaskScheduler.LIZ;
                    C1FSZ c1fszLIZ = abstractC2311221FSb.LIZ(obj, abstractC2311221FSb.LIZ.nextTaskID());
                    c1fszLIZ.getClass();
                    ((ConcurrentLinkedQueue) prioritySerialTaskScheduler.LJI).offer(c1fszLIZ);
                }
                prioritySerialTaskScheduler.LJIILIIL.clear();
                this.this$0.LJIIJ();
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIIJ() {
        C1FSZ c1fsz;
        while (this.LJFF && this.LJIIL.get() > 0) {
            if (!((ConcurrentLinkedQueue) this.LJII).isEmpty()) {
                c1fsz = (C1FSZ) ((ConcurrentLinkedQueue) this.LJII).poll();
            } else if (!((ConcurrentLinkedQueue) this.LJI).isEmpty()) {
                c1fsz = (C1FSZ) ((ConcurrentLinkedQueue) this.LJI).poll();
            } else {
                return;
            }
            if (c1fsz != null) {
                ((ConcurrentLinkedQueue) this.LJIIIIZZ).offer(c1fsz);
                Task.callInBackground(new ACallableS141S0200000_50(c1fsz, this, 1));
                this.LJIIL.decrementAndGet();
            } else {
                return;
            }
        }
    }

    public static void LJII(String str) {
        CukaieManifest.LJFF().d(str);
    }

    @Override // X.InterfaceC1392240mDz
    public final void LIZJ(C1FSZ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int i = task.LIZJ.get();
        if (3 != i && 4 != i) {
            task.LIZ(2);
        }
        LJIIIZ(new ALambdaS575S0200000_50((C1FSZ) task, (C1FSZ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 32));
    }

    @Override // X.InterfaceC1392240mDz
    public final void LIZ(C1FSZ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(4);
        ((ConcurrentLinkedQueue) this.LJIIIIZZ).remove(task);
        int i = task.LIZLLL;
        if (i < this.LIZIZ) {
            task.LIZLLL = i + 1;
            ((ConcurrentLinkedQueue) this.LJI).offer(task);
        }
        LJIIIZ(new ALambdaS575S0200000_50((C1FSZ) task, (C1FSZ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 32));
        this.LJIIL.incrementAndGet();
        LJIIIZ(new ALambdaS881S0100000_50(this, (PrioritySerialTaskScheduler<Object, Object>) 202));
    }

    @Override // X.InterfaceC1392240mDz
    public final void LIZIZ(C1FSZ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(3);
        ((ConcurrentLinkedQueue) this.LJIIIIZZ).remove(task);
        LJIIIZ(new ALambdaS575S0200000_50((C1FSZ) task, (C1FSZ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 32));
        this.LJIIL.incrementAndGet();
        LJIIIZ(new ALambdaS881S0100000_50(this, (PrioritySerialTaskScheduler<Object, Object>) 202));
    }

    public final boolean LJFF(Param param) {
        Iterator it = ((ConcurrentLinkedQueue) this.LJII).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Param param2 = ((C1FSZ) next).LIZIZ;
            if (param2 != null && param2.equals(param)) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean LJI(Param param) {
        Iterator it = ((ConcurrentLinkedQueue) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Param param2 = ((C1FSZ) next).LIZIZ;
            if (param2 != null && param2.equals(param)) {
                if (next == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIIIZ(final Function0<? extends Object> function0) {
        if (Intrinsics.areEqual(this.LJIIJJI.getValue(), ThreadMethodProxy.currentThread())) {
            try {
                function0.invoke();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dep4.do.per2.pri32", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC2311231FSc interfaceC2311231FSc = this.LJ;
                if (interfaceC2311231FSc != null) {
                    interfaceC2311231FSc.LIZ(e);
                    return;
                }
                return;
            }
        }
        this.LJIIJ.post(new Runnable(this) { // from class: X.1FSa
            public CallbackRunnable _d_p;
            public final /* synthetic */ PrioritySerialTaskScheduler<Param, Target> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PrioritySerialTaskScheduler<Param, Target> prioritySerialTaskScheduler = this.a;
                Function0<Object> function02 = function0;
                prioritySerialTaskScheduler.getClass();
                try {
                    function02.invoke();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dep4.do.per2.pri32", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC2311231FSc interfaceC2311231FSc2 = prioritySerialTaskScheduler.LJ;
                    if (interfaceC2311231FSc2 != null) {
                        interfaceC2311231FSc2.LIZ(e2);
                    }
                }
            }
        });
    }

    public PrioritySerialTaskScheduler(AbstractC2311221FSb taskGenerator) {
        Intrinsics.checkNotNullParameter(taskGenerator, "taskGenerator");
        this.LIZ = taskGenerator;
        this.LIZJ = true;
        this.LJI = new ConcurrentLinkedQueue();
        this.LJII = new ConcurrentLinkedQueue();
        this.LJIIIIZZ = new ConcurrentLinkedQueue();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(301));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrioritySerialTaskScheduler_<init>_mMainHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(165));
        this.LJIIL = new AtomicInteger(3);
        this.LJIILIIL = Collections.synchronizedList(new ArrayList());
    }

    public final void LIZLLL(Param param, C1FSY<Param, Target> c1fsy) {
        Object obj = null;
        if (!LJFF(param) && !LJI(param)) {
            Iterator it = ((ConcurrentLinkedQueue) this.LJI).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Param param2 = ((C1FSZ) next).LIZIZ;
                if (param2 != null && param2.equals(param)) {
                    obj = next;
                    break;
                }
            }
            C1FSZ<Param, Target> c1fszLIZ = (C1FSZ) obj;
            if (c1fszLIZ != null) {
                ((ConcurrentLinkedQueue) this.LJI).remove(c1fszLIZ);
            } else {
                AbstractC2311221FSb<Param, Target> abstractC2311221FSb = this.LIZ;
                c1fszLIZ = abstractC2311221FSb.LIZ(param, abstractC2311221FSb.LIZ.nextTaskID());
                if (c1fszLIZ == null) {
                    return;
                }
            }
            ((ConcurrentLinkedQueue) this.LJII).offer(c1fszLIZ);
            this.LJFF = true;
            LJIIIZ(new ALambdaS148S0400000_29((Object) param, (Object) new ALambdaS575S0200000_50(this, c1fszLIZ, 31), (Function0<? extends Object>) c1fsy, (C1FSY<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 0));
            LJIIJ();
            return;
        }
        if (this.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add priority task, download is already started, no reentrance, info: ");
            sb.append(param);
            LJII(StringBuilderCache.release(sb));
            return;
        }
        LJIIIZ(new ALambdaS148S0400000_29((Object) param, (Object) null, (Function0<? extends Object>) c1fsy, (C1FSY<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 0));
    }

    public static void LJIIIIZZ(PrioritySerialTaskScheduler prioritySerialTaskScheduler, Object obj, C1FSY c1fsy) {
        prioritySerialTaskScheduler.getClass();
        prioritySerialTaskScheduler.LJIIIZ(new ALambdaS148S0400000_29(obj, (Object) null, (Function0<? extends Object>) c1fsy, (C1FSY<Object, Object>) prioritySerialTaskScheduler, (PrioritySerialTaskScheduler<Object, Object>) 0));
    }
}
