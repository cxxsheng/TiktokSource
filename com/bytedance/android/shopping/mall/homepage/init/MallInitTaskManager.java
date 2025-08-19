package com.bytedance.android.shopping.mall.homepage.init;

import X.C0NEB;
import X.C0NFR;
import X.C582510MmE;
import X.C584550MpW;
import X.InterfaceC582520MmF;
import X.InterfaceC589320MxD;
import Y.AConsumerS101S0100000_14;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallInitTaskManager implements C0NEB, InterfaceC582520MmF, ByteXGenericLifecycleObserver {
    public static final C584550MpW f = new Object() { // from class: X.0MpW
    };
    public static final Map<String, MallInitTaskManager> g = new LinkedHashMap();
    public volatile int a;
    public WeakReference<LifecycleOwner> b;
    public WeakReference<C582510MmE> c;
    public final SparseArray<PriorityQueue<InterfaceC589320MxD>> d = new SparseArray<>();
    public final SparseArray<PriorityQueue<InterfaceC589320MxD>> e = new SparseArray<>();

    @Override // X.InterfaceC582520MmF
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC582520MmF
    public final void LJFF(boolean z) {
    }

    @Override // X.InterfaceC582520MmF
    public final void LJI() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onHostCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestory();
        }
    }

    @Override // X.InterfaceC582520MmF
    public final void LIZIZ() {
        LJIIIZ(4);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onHostCreate() {
        LJIIIZ(1);
    }

    @Override // X.InterfaceC582520MmF
    public final void onNAStraightOutRenderEnd() {
        LJIIIZ(3);
    }

    @Override // X.InterfaceC582520MmF
    public final void LIZ() {
        C582510MmE c582510MmE;
        WeakReference<C582510MmE> weakReference = this.c;
        if (weakReference != null && (c582510MmE = weakReference.get()) != null) {
            c582510MmE.LIZJ(this);
        }
        this.c = null;
        if (this.a >= 2) {
            this.a = 1;
        }
        LJIIIIZZ(2);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestory() {
        C582510MmE c582510MmE;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        WeakReference<LifecycleOwner> weakReference = this.b;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.b = null;
        WeakReference<C582510MmE> weakReference2 = this.c;
        if (weakReference2 != null && (c582510MmE = weakReference2.get()) != null) {
            c582510MmE.LIZJ(this);
        }
        this.c = null;
        this.a = 0;
        LJIIIIZZ(0);
    }

    @Override // X.InterfaceC582520MmF
    public final void LJ(boolean z) {
        LJIIIZ(2);
    }

    @Override // X.C0NEB
    public final void LIZJ(LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        WeakReference<LifecycleOwner> weakReference = this.b;
        if (weakReference != null && (lifecycleOwner2 = weakReference.get()) != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.b = new WeakReference<>(lifecycleOwner);
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void LJIIIIZZ(int i) {
        while (i < 4) {
            PriorityQueue<InterfaceC589320MxD> priorityQueue = this.d.get(i);
            if (priorityQueue != null) {
                priorityQueue.clear();
            }
            PriorityQueue<InterfaceC589320MxD> priorityQueue2 = this.e.get(i);
            if (priorityQueue2 != null) {
                priorityQueue2.clear();
            }
            i++;
        }
    }

    public final void LJIIJ(final InterfaceC589320MxD interfaceC589320MxD) {
        Single.just(0).observeOn(Schedulers.computation()).subscribe(new AConsumerS101S0100000_14((Function1) new Function1<Integer, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.init.MallInitTaskManager$runTaskAsync$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                if (this.this$0.a >= interfaceC589320MxD.E()) {
                    interfaceC589320MxD.run();
                }
                return Unit.INSTANCE;
            }
        }, 37), new AConsumerS101S0100000_14(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.mall.homepage.init.MallInitTaskManager$runTaskAsync$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NFR c0nfr = C0NFR.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MallInitTaskManager run task error, msg : ");
                sb.append(th.getMessage());
                ECMallLogUtil.LIZIZ(c0nfr, StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 37));
    }

    @Override // X.C0NEB
    public final void LJII(InterfaceC589320MxD task) {
        Intrinsics.checkNotNullParameter(task, "task");
        int iE = task.E();
        if (iE <= this.a) {
            if (!task.isAsync()) {
                task.run();
                return;
            } else {
                LJIIJ(task);
                return;
            }
        }
        if (task.isAsync()) {
            if (this.e.get(iE) == null) {
                this.e.put(iE, new PriorityQueue<>());
            }
            this.e.get(iE).add(task);
        } else {
            if (this.d.get(iE) == null) {
                this.d.put(iE, new PriorityQueue<>());
            }
            this.d.get(iE).add(task);
        }
    }

    public final void LJIIIZ(int i) {
        InterfaceC589320MxD interfaceC589320MxDPoll;
        InterfaceC589320MxD interfaceC589320MxDPoll2;
        this.a = i;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                PriorityQueue<InterfaceC589320MxD> priorityQueue = this.e.get(i2);
                if (priorityQueue != null && priorityQueue.peek() != null) {
                    PriorityQueue<InterfaceC589320MxD> priorityQueue2 = this.e.get(i2);
                    if (priorityQueue2 != null && (interfaceC589320MxDPoll2 = priorityQueue2.poll()) != null) {
                        LJIIJ(interfaceC589320MxDPoll2);
                    }
                } else {
                    while (true) {
                        PriorityQueue<InterfaceC589320MxD> priorityQueue3 = this.d.get(i2);
                        if (priorityQueue3 == null || priorityQueue3.peek() == null) {
                            break;
                        }
                        PriorityQueue<InterfaceC589320MxD> priorityQueue4 = this.d.get(i2);
                        if (priorityQueue4 != null && (interfaceC589320MxDPoll = priorityQueue4.poll()) != null) {
                            interfaceC589320MxDPoll.run();
                        }
                    }
                    if (i2 != i) {
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
