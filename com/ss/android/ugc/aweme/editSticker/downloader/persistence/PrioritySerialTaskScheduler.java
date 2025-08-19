package com.ss.android.ugc.aweme.editSticker.downloader.persistence;

import X.C185R;
import X.C1FSK;
import X.C1FSN;
import X.C1FSO;
import X.C1FSQ;
import X.C1FSR;
import X.C1FST;
import X.C1FSV;
import Y.ACallableS141S0200000_50;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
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
import kotlin.jvm.internal.ALambdaS166S0400000_50;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrioritySerialTaskScheduler<Param, Target> implements C1FSO<Param, Target> {
    public final C1FST<Param, Target> LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C1FSR LJ;
    public boolean LJFF;
    public final Queue<C1FSQ<Param, Target>> LJI;
    public final Queue<C1FSQ<Param, Target>> LJII;
    public final Queue<C1FSQ<Param, Target>> LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final Lazy LJIIJJI;
    public final AtomicInteger LJIIL;
    public final List<Param> LJIILIIL;

    public final C185R<Param, C1FSV<Param, Target>> LIZLLL() {
        Object value = this.LJIIIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C185R) value;
    }

    public final void LJIIJ() {
        LJIIIIZZ(new Function0<Unit>(this) { // from class: com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler$start$1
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
                    C1FST<Param, Target> c1fst = prioritySerialTaskScheduler.LIZ;
                    C1FSK c1fskLIZ = c1fst.LIZ(obj, c1fst.LIZ.nextTaskID());
                    c1fskLIZ.getClass();
                    ((ConcurrentLinkedQueue) prioritySerialTaskScheduler.LJI).offer(c1fskLIZ);
                }
                prioritySerialTaskScheduler.LJIILIIL.clear();
                this.this$0.LJIIIZ();
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJIIIZ() {
        C1FSQ c1fsq;
        while (this.LJFF && this.LJIIL.get() > 0) {
            if (!((ConcurrentLinkedQueue) this.LJII).isEmpty()) {
                c1fsq = (C1FSQ) ((ConcurrentLinkedQueue) this.LJII).poll();
            } else if (!((ConcurrentLinkedQueue) this.LJI).isEmpty()) {
                c1fsq = (C1FSQ) ((ConcurrentLinkedQueue) this.LJI).poll();
            } else {
                return;
            }
            if (c1fsq != null) {
                ((ConcurrentLinkedQueue) this.LJIIIIZZ).offer(c1fsq);
                Task.callInBackground(new ACallableS141S0200000_50(c1fsq, this, 2));
                this.LJIIL.decrementAndGet();
            } else {
                return;
            }
        }
    }

    public final void LJI(C1FSQ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int i = task.LIZJ.get();
        if (3 != i && 4 != i) {
            task.LIZ(2);
        }
        LJIIIIZZ(new ALambdaS575S0200000_50((C1FSQ) task, (C1FSQ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 34));
    }

    @Override // X.C1FSO
    public final void LIZ(C1FSQ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(3);
        ((ConcurrentLinkedQueue) this.LJIIIIZZ).remove(task);
        LJIIIIZZ(new ALambdaS575S0200000_50((C1FSQ) task, (C1FSQ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 34));
        this.LJIIL.incrementAndGet();
        LJIIIIZZ(new ALambdaS881S0100000_50(this, (PrioritySerialTaskScheduler<Object, Object>) 203));
    }

    @Override // X.C1FSO
    public final void LIZIZ(C1FSQ<Param, Target> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(4);
        ((ConcurrentLinkedQueue) this.LJIIIIZZ).remove(task);
        int i = task.LIZLLL;
        if (i < this.LIZIZ) {
            task.LIZLLL = i + 1;
            ((ConcurrentLinkedQueue) this.LJI).offer(task);
        }
        LJIIIIZZ(new ALambdaS575S0200000_50((C1FSQ) task, (C1FSQ<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 34));
        this.LJIIL.incrementAndGet();
        LJIIIIZZ(new ALambdaS881S0100000_50(this, (PrioritySerialTaskScheduler<Object, Object>) 203));
    }

    public final boolean LJ(Param param) {
        if (param == null) {
            return false;
        }
        for (Object obj : this.LJII) {
            Param param2 = ((C1FSQ) obj).LIZIZ;
            if (param2 != null && param2.equals(param)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final boolean LJFF(Param param) {
        if (param == null) {
            return false;
        }
        for (Object obj : this.LJIIIIZZ) {
            Param param2 = ((C1FSQ) obj).LIZIZ;
            if (param2 != null && param2.equals(param)) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(final Function0<? extends Object> function0) {
        if (Intrinsics.areEqual(this.LJIIJJI.getValue(), ThreadMethodProxy.currentThread())) {
            try {
                function0.invoke();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.dow.per2.pri32", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                C1FSR c1fsr = this.LJ;
                if (c1fsr != null) {
                    c1fsr.LIZ(e);
                    return;
                }
                return;
            }
        }
        this.LJIIJ.post(new Runnable(this) { // from class: X.1FSS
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
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.edi1.dow.per2.pri32", "rusaf1", "java/lang/Exception", ProfileManager.VERSION);
                    C1FSR c1fsr2 = prioritySerialTaskScheduler.LJ;
                    if (c1fsr2 != null) {
                        c1fsr2.LIZ(e2);
                    }
                }
            }
        });
    }

    public PrioritySerialTaskScheduler(C1FSN taskGenerator) {
        Intrinsics.checkNotNullParameter(taskGenerator, "taskGenerator");
        this.LIZ = taskGenerator;
        this.LIZJ = true;
        this.LJI = new ConcurrentLinkedQueue();
        this.LJII = new ConcurrentLinkedQueue();
        this.LJIIIIZZ = new ConcurrentLinkedQueue();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(313));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrioritySerialTaskScheduler_<init>_mMainHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(173));
        this.LJIIL = new AtomicInteger(3);
        this.LJIILIIL = Collections.synchronizedList(new ArrayList());
    }

    public final void LJIIJJI(Param param, C1FSV<Param, Target> c1fsv) {
        LJIIIIZZ(new ALambdaS323S0300000_50(this, (PrioritySerialTaskScheduler<C1FSV<Param, Target>, Target>) param, c1fsv, (C1FSV<C1FSV<Param, Target>, Target>) 7));
    }

    public final void LIZJ(Param param, C1FSV<Param, Target> c1fsv) {
        if (param == null) {
            return;
        }
        Object obj = null;
        if (!LJ(param) && !LJFF(param)) {
            Iterator it = ((ConcurrentLinkedQueue) this.LJI).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Param param2 = ((C1FSQ) next).LIZIZ;
                if (param2 != null && param2.equals(param)) {
                    obj = next;
                    break;
                }
            }
            C1FSQ c1fsqLIZ = (C1FSQ) obj;
            if (c1fsqLIZ != null) {
                ((ConcurrentLinkedQueue) this.LJI).remove(c1fsqLIZ);
            } else {
                C1FST<Param, Target> c1fst = this.LIZ;
                c1fsqLIZ = c1fst.LIZ(param, c1fst.LIZ.nextTaskID());
                if (c1fsqLIZ == null) {
                    return;
                }
            }
            ((ConcurrentLinkedQueue) this.LJII).offer(c1fsqLIZ);
            this.LJFF = true;
            LJIIIIZZ(new ALambdaS166S0400000_50((Object) param, (Object) new ALambdaS575S0200000_50(this, c1fsqLIZ, 33), (Function0<? extends Object>) c1fsv, (C1FSV<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 3));
            LJIIIZ();
            return;
        }
        if (this.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add priority task, download is already started, no reentrance, info: ");
            sb.append(param);
            StringBuilderCache.release(sb);
            return;
        }
        LJIIIIZZ(new ALambdaS166S0400000_50((Object) param, (Object) null, (Function0<? extends Object>) c1fsv, (C1FSV<Object, Object>) this, (PrioritySerialTaskScheduler<Object, Object>) 3));
    }

    public static void LJII(PrioritySerialTaskScheduler prioritySerialTaskScheduler, Object obj, C1FSV c1fsv) {
        prioritySerialTaskScheduler.getClass();
        prioritySerialTaskScheduler.LJIIIIZZ(new ALambdaS166S0400000_50(obj, (Object) null, (Function0<? extends Object>) c1fsv, (C1FSV<Object, Object>) prioritySerialTaskScheduler, (PrioritySerialTaskScheduler<Object, Object>) 3));
    }
}
