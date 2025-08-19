package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.C1790480waJ;
import X.C1790960wb5;
import X.C1790990wb8;
import X.C1791010wbA;
import X.C8334037h;
import X.InterfaceC1790640waZ;
import X.InterfaceC1790820war;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.setting.PizzaStrategyVerifyOptimizeAB;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzContinuousShowUnConsumeLimit;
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
public final class PzContinuousShowUnConsumeLimit implements InterfaceC1790640waZ {
    public String LIZ;
    public String LIZIZ;
    public volatile boolean LIZLLL;
    public long LIZJ = Long.MAX_VALUE;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(210));
    public final CoroutineScope LJFF = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(new CoroutineName("PzContinuousShowUnConsumeLimit")).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C1790990wb8(CoroutineExceptionHandler.Key)));
    public final C1790960wb5 LJI = new InterfaceC1790820war() { // from class: X.0wb5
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
                    if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZ.LIZIZ) && (listLIZJ = component.LIZJ()) != null && CollectionsKt___CollectionsKt.contains(listLIZJ, this.LIZ.LIZ)) {
                        CopyOnWriteArrayList<C1791010wbA> copyOnWriteArrayListLJIIIIZZ = this.LIZ.LJIIIIZZ();
                        if ((copyOnWriteArrayListLJIIIIZZ instanceof Collection) && copyOnWriteArrayListLJIIIIZZ.isEmpty()) {
                            this.LIZ.LJIIIIZZ().add(new C1791010wbA(new WeakReference(component)));
                        } else {
                            Iterator<C1791010wbA> it = copyOnWriteArrayListLJIIIIZZ.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next().LIZ.get(), component)) {
                                    break;
                                }
                            }
                            this.LIZ.LJIIIIZZ().add(new C1791010wbA(new WeakReference(component)));
                        }
                    }
                    C1791010wbA c1791010wbALJII = this.LIZ.LJII(component);
                    if (c1791010wbALJII == null) {
                        return;
                    }
                    PzContinuousShowUnConsumeLimit pzContinuousShowUnConsumeLimit = this.LIZ;
                    c1791010wbALJII.LIZIZ = SystemClock.elapsedRealtime();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("component show, cid:");
                    sb.append(component.id());
                    sb.append(" showTime:");
                    sb.append(SystemClock.elapsedRealtime());
                    AbstractC1790550waQ.LIZLLL("PzContinuousShowUnConsumeLimit", StringBuilderCache.release(sb));
                    pzContinuousShowUnConsumeLimit.LJIIIZ();
                    return;
                }
            } else if (!curState.equals("hide")) {
                return;
            }
            C1791010wbA c1791010wbALJII2 = this.LIZ.LJII(component);
            if (c1791010wbALJII2 != null) {
                this.LIZ.LJIIIIZZ().remove(c1791010wbALJII2);
            }
            C8334037h c8334037h2 = PizzaStrategyVerifyOptimizeAB.LIZ;
            if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZ.LIZIZ)) {
                component.LJIIIZ(this.LIZ.LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("component hide, cid:");
            sb2.append(component.id());
            sb2.append(" needCountDownSize:");
            sb2.append(this.LIZ.LJIIIIZZ().size());
            AbstractC1790550waQ.LIZLLL("PzContinuousShowUnConsumeLimit", StringBuilderCache.release(sb2));
        }
    };

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    public final CopyOnWriteArrayList<C1791010wbA> LJIIIIZZ() {
        return (CopyOnWriteArrayList) this.LJ.getValue();
    }

    public final void LJIIIZ() {
        C1791010wbA next;
        InterfaceC1790950wb4 interfaceC1790950wb4;
        if (this.LIZLLL) {
            return;
        }
        Iterator<C1791010wbA> it = LJIIIIZZ().iterator();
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
        C1791010wbA c1791010wbA = next;
        if (c1791010wbA != null) {
            this.LIZLLL = true;
            LJIIIIZZ().remove(c1791010wbA);
            C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
            if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZIZ) && (interfaceC1790950wb4 = c1791010wbA.LIZ.get()) != null) {
                interfaceC1790950wb4.LJIIIZ(this.LIZ);
            }
            BuildersKt__Builders_commonKt.launch$default(this.LJFF, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PzContinuousShowUnConsumeLimit$scheduleNextCountDownComponent$1(c1791010wbA, this, null), 2, null);
        }
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Double d;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model.LIZJ();
        this.LIZIZ = model.LJ();
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("time_limit");
        }
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            this.LIZJ = ((long) d.doubleValue()) * 1000;
        }
    }

    public final C1791010wbA LJII(InterfaceC1790950wb4 interfaceC1790950wb4) {
        C1791010wbA next;
        Iterator<C1791010wbA> it = LJIIIIZZ().iterator();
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

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        pzEngine.LJIIIZ(this.LJI);
        C8334037h c8334037h = PizzaStrategyVerifyOptimizeAB.LIZ;
        if (PizzaStrategyVerifyOptimizeAB.LIZIZ(this.LIZIZ)) {
            component.LJI(this.LIZ);
            return true;
        }
        Iterator<C1791010wbA> it = LJIIIIZZ().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().LIZ.get(), component)) {
                if (i >= 0) {
                    return true;
                }
            } else {
                i++;
            }
        }
        LJIIIIZZ().add(new C1791010wbA(new WeakReference(component)));
        return true;
    }
}
