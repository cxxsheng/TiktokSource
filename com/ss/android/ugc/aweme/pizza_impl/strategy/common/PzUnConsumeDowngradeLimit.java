package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.AbstractC1790550waQ;
import X.C1790200wZr;
import X.C1790480waJ;
import X.C1790970wb6;
import X.C1791000wb9;
import X.C1791020wbB;
import X.C8334037h;
import X.InterfaceC1790640waZ;
import X.InterfaceC1790820war;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzUnConsumeDowngradeLimit;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes30.dex */
public final class PzUnConsumeDowngradeLimit implements InterfaceC1790640waZ {
    public long LIZ;
    public volatile boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(212));
    public final CoroutineScope LJFF = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(new CoroutineName("PzUnConsumeDowngradeLimit")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C1791000wb9(CoroutineExceptionHandler.Key)));
    public final C1790970wb6 LJI = new InterfaceC1790820war() { // from class: X.0wb6
        @Override // X.InterfaceC1790820war
        public final void LIZ(InterfaceC1790950wb4 component, String curState, String beforeState) {
            List<String> listLIZJ;
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(curState, "curState");
            Intrinsics.checkNotNullParameter(beforeState, "beforeState");
            if (Intrinsics.areEqual(curState, beforeState)) {
                return;
            }
            int iHashCode = curState.hashCode();
            if (iHashCode != 3202370) {
                if (iHashCode != 3529469) {
                    if (iHashCode != 951516156 || !curState.equals("consume")) {
                        return;
                    }
                } else {
                    if (!curState.equals("show")) {
                        return;
                    }
                    C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
                    if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZ.LIZLLL) && (listLIZJ = component.LIZJ()) != null && CollectionsKt___CollectionsKt.contains(listLIZJ, this.LIZ.LIZJ)) {
                        CopyOnWriteArrayList<C1791020wbB> copyOnWriteArrayListLJIIIIZZ = this.LIZ.LJIIIIZZ();
                        if ((copyOnWriteArrayListLJIIIIZZ instanceof Collection) && copyOnWriteArrayListLJIIIIZZ.isEmpty()) {
                            this.LIZ.LJIIIIZZ().add(new C1791020wbB(new WeakReference(component)));
                        } else {
                            Iterator<C1791020wbB> it = copyOnWriteArrayListLJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next().LIZ.get(), component)) {
                                    break;
                                }
                            }
                            this.LIZ.LJIIIIZZ().add(new C1791020wbB(new WeakReference(component)));
                        }
                    }
                    C1791020wbB c1791020wbBLJII = this.LIZ.LJII(component);
                    if (c1791020wbBLJII == null) {
                        return;
                    }
                    PzUnConsumeDowngradeLimit pzUnConsumeDowngradeLimit = this.LIZ;
                    c1791020wbBLJII.LIZIZ = SystemClock.elapsedRealtime();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("downgrade component show, cid:");
                    sb.append(component.id());
                    sb.append(" showTime:");
                    sb.append(SystemClock.elapsedRealtime());
                    AbstractC1790550waQ.LIZLLL("PzUnConsumeDowngradeLimit", StringBuilderCache.release(sb));
                    pzUnConsumeDowngradeLimit.LJIIIZ();
                    return;
                }
            } else if (!curState.equals("hide")) {
                return;
            }
            C1791020wbB c1791020wbBLJII2 = this.LIZ.LJII(component);
            if (c1791020wbBLJII2 != null) {
                this.LIZ.LJIIIIZZ().remove(c1791020wbBLJII2);
            }
            C8334037h c8334037h2 = PizzaStrategyVerifyOptimizeAB.LIZ;
            if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZ.LIZLLL)) {
                component.LJIIIZ(this.LIZ.LIZJ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("downgrade component remove. curState:");
            sb2.append(curState);
            sb2.append(", cid:");
            sb2.append(component.id());
            sb2.append(" needCountDownSize:");
            sb2.append(this.LIZ.LJIIIIZZ().size());
            AbstractC1790550waQ.LIZLLL("PzUnConsumeDowngradeLimit", StringBuilderCache.release(sb2));
        }
    };

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    public final CopyOnWriteArrayList<C1791020wbB> LJIIIIZZ() {
        return (CopyOnWriteArrayList) this.LJ.getValue();
    }

    public final void LJIIIZ() {
        C1791020wbB next;
        InterfaceC1790950wb4 interfaceC1790950wb4;
        if (this.LIZIZ) {
            return;
        }
        Iterator<C1791020wbB> it = LJIIIIZZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ.get() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1791020wbB c1791020wbB = next;
        if (c1791020wbB != null) {
            this.LIZIZ = true;
            LJIIIIZZ().remove(c1791020wbB);
            C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
            if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZLLL) && (interfaceC1790950wb4 = c1791020wbB.LIZ.get()) != null) {
                interfaceC1790950wb4.LJIIIZ(this.LIZJ);
            }
            BuildersKt__Builders_commonKt.launch$default(this.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzUnConsumeDowngradeLimit$scheduleNextCountDownComponent$1(c1791020wbB, this, null), 2, null);
        }
    }

    public final C1791020wbB LJII(InterfaceC1790950wb4 interfaceC1790950wb4) {
        C1791020wbB next;
        Iterator<C1791020wbB> it = LJIIIIZZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ.get(), interfaceC1790950wb4)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Object, Object> mapLIZ = model.LIZ();
        if (mapLIZ != null) {
            obj = mapLIZ.get("limit_time");
        } else {
            obj = null;
        }
        this.LIZ = C1790200wZr.LIZIZ(obj) * 1000;
        this.LIZJ = model.LIZJ();
        this.LIZLLL = model.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downgrade init, showTimeLimit: ");
        sb.append(this.LIZ);
        AbstractC1790550waQ.LIZLLL("PzUnConsumeDowngradeLimit", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LIZ <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verify true, showTimeLimit: ");
            sb.append(this.LIZ);
            sb.append(" <= 0");
            AbstractC1790550waQ.LIZLLL("PzUnConsumeDowngradeLimit", StringBuilderCache.release(sb));
            return true;
        }
        pzEngine.LJIIIZ(this.LJI);
        C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
        if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZLLL)) {
            component.LJI(this.LIZJ);
            return true;
        }
        CopyOnWriteArrayList<C1791020wbB> copyOnWriteArrayListLJIIIIZZ = LJIIIIZZ();
        if (!(copyOnWriteArrayListLJIIIIZZ instanceof Collection) || !copyOnWriteArrayListLJIIIIZZ.isEmpty()) {
            Iterator<C1791020wbB> it = copyOnWriteArrayListLJIIIIZZ.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ.get(), component)) {
                    return true;
                }
            }
        }
        LJIIIIZZ().add(new C1791020wbB(new WeakReference(component)));
        return true;
    }
}
