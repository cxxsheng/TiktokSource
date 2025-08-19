package com.ss.android.ugc.aweme.pizza_impl.strategy.common;

import X.AbstractC1790550waQ;
import X.C1790020wZZ;
import X.C1790200wZr;
import X.C1790480waJ;
import X.C1790490waK;
import X.C1790600waV;
import X.C1790610waW;
import X.C1790620waX;
import X.C1790700waf;
import X.InterfaceC1790640waZ;
import X.InterfaceC1790820war;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.pizza_impl.context.PzContextManager;
import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.aweme.pizza_impl.strategy.common.PzSameTimeShowOptLimit;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS393S0000000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes30.dex */
public final class PzSameTimeShowOptLimit implements InterfaceC1790640waZ {
    public List<C1790020wZZ> LIZJ;
    public List<C1790020wZZ> LIZLLL;
    public int LIZ = 10;
    public int LIZIZ = 5000;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS333S0000000_35.get$arr$(211));
    public final C1790610waW LJFF = new InterfaceC1790820war() { // from class: X.0waW
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
        @Override // X.InterfaceC1790820war
        public final void LIZ(InterfaceC1790950wb4 component, String curState, String beforeState) {
            C1790620waX c1790620waXLJII;
            InterfaceC1791130wbM interfaceC1791130wbMLJIIIIZZ;
            ?? arrayList;
            String str;
            String str2;
            C1790620waX c1790620waX;
            WeakReference<InterfaceC1790950wb4> weakReference;
            final InterfaceC1790950wb4 interfaceC1790950wb4;
            PzEngine pzEngine;
            Intrinsics.checkNotNullParameter(component, "component");
            Intrinsics.checkNotNullParameter(curState, "curState");
            Intrinsics.checkNotNullParameter(beforeState, "beforeState");
            if (Intrinsics.areEqual(curState, beforeState)) {
                return;
            }
            if (Intrinsics.areEqual(curState, "show")) {
                C1790620waX c1790620waXLJII2 = this.LIZ.LJII(component);
                if (c1790620waXLJII2 != null) {
                    PzSameTimeShowOptLimit pzSameTimeShowOptLimit = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("component show, cid:");
                    sb.append(component.id());
                    AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb));
                    c1790620waXLJII2.d = SystemClock.elapsedRealtime();
                    List<C1790020wZZ> list = pzSameTimeShowOptLimit.LIZJ;
                    if (list == null || (interfaceC1791130wbMLJIIIIZZ = component.LJIIIIZZ()) == null) {
                        arrayList = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        CopyOnWriteArrayList<WeakReference<PzComponent>> copyOnWriteArrayList = PzContextManager.LIZ;
                        List<C1790020wZZ> listEmptyList = pzSameTimeShowOptLimit.LIZLLL;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        List listLIZIZ = PzContextManager.LIZIZ(interfaceC1791130wbMLJIIIIZZ, list, listEmptyList);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((ArrayList) listLIZIZ).iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            PzComponent pzComponent = (PzComponent) next;
                            C1790700waf c1790700waf = pzComponent.LIZLLL;
                            if (c1790700waf != null) {
                                str = c1790700waf.LIZ;
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.areEqual(str, "show")) {
                                C1790700waf c1790700waf2 = pzComponent.LIZLLL;
                                if (c1790700waf2 != null) {
                                    str2 = c1790700waf2.LIZ;
                                } else {
                                    str2 = null;
                                }
                                if (Intrinsics.areEqual(str2, "consume") || Intrinsics.areEqual(component, pzComponent)) {
                                }
                            }
                            arrayList2.add(next);
                        }
                        arrayList = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            C1790620waX c1790620waXLJII3 = pzSameTimeShowOptLimit.LJII((PzComponent) it2.next());
                            if (c1790620waXLJII3 != null) {
                                arrayList.add(c1790620waXLJII3);
                            }
                        }
                    }
                    if (arrayList.size() > pzSameTimeShowOptLimit.LIZ && (c1790620waX = (C1790620waX) SequencesKt___SequencesKt.minOrNull(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence((CopyOnWriteArrayList) pzSameTimeShowOptLimit.LJ.getValue()), new ALambdaS919S0100000_35(pzSameTimeShowOptLimit, 150)))) != null && (weakReference = c1790620waX.a) != null && (interfaceC1790950wb4 = weakReference.get()) != null) {
                        if (Intrinsics.areEqual(interfaceC1790950wb4.state(), "show")) {
                            InterfaceC1791130wbM interfaceC1791130wbMLJIIIIZZ2 = interfaceC1790950wb4.LJIIIIZZ();
                            if ((interfaceC1791130wbMLJIIIIZZ2 instanceof PzEngine) && (pzEngine = (PzEngine) interfaceC1791130wbMLJIIIIZZ2) != null) {
                                ThreadUtils.LIZIZ(new RunnableC1790650waa(pzEngine, new InterfaceC853130XSa() { // from class: X.0XSg
                                    @Override // X.InterfaceC853130XSa
                                    public final AbstractC853150XSc getName() {
                                        return C853170XSe.LIZ;
                                    }

                                    @Override // X.InterfaceC853130XSa
                                    public final InterfaceC1790950wb4 getParams() {
                                        return interfaceC1790950wb4;
                                    }
                                }));
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("remove component, cid:");
                        sb2.append(interfaceC1790950wb4.id());
                        sb2.append(" state:");
                        sb2.append(interfaceC1790950wb4.state());
                        AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(curState, "hide") || (c1790620waXLJII = this.LIZ.LJII(component)) == null) {
                return;
            }
            ((CopyOnWriteArrayList) this.LIZ.LJ.getValue()).remove(c1790620waXLJII);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("component hide, cid:");
            sb3.append(component.id());
            AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb3));
        }
    };

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return false;
    }

    public final C1790620waX LJII(InterfaceC1790950wb4 interfaceC1790950wb4) {
        Object next;
        Iterator it = ((CopyOnWriteArrayList) this.LJ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1790620waX) next).a.get(), interfaceC1790950wb4)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1790620waX) next;
    }

    @Override // X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("count_limit");
        } else {
            obj = null;
        }
        int iLIZ = C1790200wZr.LIZ(obj);
        if (iLIZ <= 0) {
            iLIZ = 10;
        }
        this.LIZ = iLIZ;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("threshold");
        }
        int iLIZ2 = C1790200wZr.LIZ(obj2);
        if (iLIZ2 <= 0) {
            iLIZ2 = 5000;
        }
        this.LIZIZ = iLIZ2;
        this.LIZJ = model.LIZLLL();
        this.LIZLLL = model.LIZIZ();
    }

    @Override // X.InterfaceC1790640waZ
    public final boolean LIZIZ(InterfaceC1791130wbM pzEngine, InterfaceC1790950wb4 component) {
        Object obj;
        boolean z;
        String strId;
        String str;
        String str2;
        PzComponent pzComponent;
        C1790490waK c1790490waK;
        Map<Object, Object> mapLIZ;
        PzComponent pzComponent2;
        C1790490waK c1790490waK2;
        Map<Object, Object> mapLIZ2;
        Intrinsics.checkNotNullParameter(pzEngine, "pzEngine");
        Intrinsics.checkNotNullParameter(component, "component");
        pzEngine.LJIIIZ(this.LJFF);
        boolean z2 = component instanceof PzComponent;
        Object obj2 = null;
        if (z2 && (pzComponent2 = (PzComponent) component) != null && (c1790490waK2 = pzComponent2.LIZJ) != null && (mapLIZ2 = c1790490waK2.LIZ()) != null) {
            obj = mapLIZ2.get("same_show_opt_priority");
        } else {
            obj = null;
        }
        int iLIZ = C1790200wZr.LIZ(obj);
        if (iLIZ <= 0) {
            iLIZ = 1000;
        }
        List<C1790020wZZ> list = this.LIZJ;
        boolean z3 = true;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1790600waV.LIZ.LJI("PzSameTimeShowOptLimit", "strategy scope is empty");
        } else if (iLIZ > this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("必保组件：");
            sb.append(component.id());
            sb.append(" 优先级：");
            sb.append(iLIZ);
            AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb));
        } else {
            List<String> listLJII = component.LJII();
            CopyOnWriteArrayList<WeakReference<PzComponent>> copyOnWriteArrayList = PzContextManager.LIZ;
            List<C1790020wZZ> listEmptyList = this.LIZLLL;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List listLIZIZ = PzContextManager.LIZIZ(pzEngine, list, listEmptyList);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZIZ).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    PzComponent pzComponent3 = (PzComponent) next;
                    if (listLJII != null && listLJII.equals(pzComponent3.LJII())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(pzComponent3.LJII());
                        sb2.append(" 已有组件正在展示");
                        AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb2));
                        break;
                    }
                    C1790700waf c1790700waf = pzComponent3.LIZLLL;
                    if (c1790700waf != null) {
                        str = c1790700waf.LIZ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str, "show")) {
                        C1790700waf c1790700waf2 = pzComponent3.LIZLLL;
                        if (c1790700waf2 != null) {
                            str2 = c1790700waf2.LIZ;
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.areEqual(str2, "consume")) {
                        }
                    }
                    arrayList.add(next);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C1790620waX c1790620waXLJII = LJII((PzComponent) it2.next());
                        if (c1790620waXLJII != null) {
                            arrayList2.add(c1790620waXLJII);
                        }
                    }
                    if (arrayList2.size() >= this.LIZ) {
                        for (C1790620waX c1790620waX : SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(arrayList2), AFLambdaS393S0000000_35.get$arr$(50))) {
                            int i = c1790620waX.b;
                            long j = c1790620waX.c;
                            long jElapsedRealtime = SystemClock.elapsedRealtime() - c1790620waX.d;
                            if (i <= this.LIZIZ && i <= iLIZ && jElapsedRealtime >= j) {
                                C1790600waV c1790600waV = C1790600waV.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("willHideComponent[id:");
                                InterfaceC1790950wb4 interfaceC1790950wb4 = c1790620waX.a.get();
                                if (interfaceC1790950wb4 != null) {
                                    strId = interfaceC1790950wb4.id();
                                } else {
                                    strId = null;
                                }
                                sb3.append(strId);
                                sb3.append(" priority:");
                                sb3.append(i);
                                sb3.append("] newComponent[id:");
                                sb3.append(component.id());
                                sb3.append(" priority:");
                                sb3.append(iLIZ);
                                sb3.append(']');
                                c1790600waV.LIZJ("PzSameTimeShowOptLimit", StringBuilderCache.release(sb3));
                                z3 = true;
                            }
                        }
                        z3 = false;
                    }
                }
            }
        }
        if (z2 && (pzComponent = (PzComponent) component) != null && (c1790490waK = pzComponent.LIZJ) != null && (mapLIZ = c1790490waK.LIZ()) != null) {
            obj2 = mapLIZ.get("must_show_time");
        }
        long jLIZIZ = C1790200wZr.LIZIZ(obj2) * 1000;
        if (jLIZIZ <= 0) {
            jLIZIZ = 120000;
        }
        ((CopyOnWriteArrayList) this.LJ.getValue()).add(new C1790620waX(new WeakReference(component), iLIZ, jLIZIZ));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("verifyResult：");
        sb4.append(z3);
        AbstractC1790550waQ.LIZLLL("PzSameTimeShowOptLimit", StringBuilderCache.release(sb4));
        return z3;
    }
}
