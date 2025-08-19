package com.ss.android.ugc.aweme.pizza_impl.context;

import X.AbstractC1790550waQ;
import X.C1790020wZZ;
import X.C1790360wa7;
import X.C1790490waK;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PzContextManager {
    public static final CopyOnWriteArrayList<WeakReference<PzComponent>> LIZ = new CopyOnWriteArrayList<>();

    public static void LIZ(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addComponentToContext, id:");
        sb.append(component.id());
        sb.append(" locs:");
        sb.append(component.LJII());
        AbstractC1790550waQ.LIZLLL("PzContextManager", StringBuilderCache.release(sb));
        LIZ.add(new WeakReference<>(component));
    }

    public static void LIZJ(InterfaceC1790950wb4 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeComponentFromContext, id:");
        sb.append(component.id());
        sb.append(" locs:");
        sb.append(component.LJII());
        AbstractC1790550waQ.LIZLLL("PzContextManager", StringBuilderCache.release(sb));
        CollectionsKt__MutableCollectionsKt.removeAll((List) LIZ, (Function1) new ALambdaS907S0100000_23(component, 439));
    }

    public static List LIZIZ(InterfaceC1791130wbM engine, List scopes, List excludedScopes) {
        ArrayList arrayList;
        InterfaceC1791130wbM interfaceC1791130wbM;
        WeakReference<InterfaceC1791130wbM> weakReference;
        String domain;
        WeakReference<InterfaceC1791130wbM> weakReference2;
        InterfaceC1791130wbM interfaceC1791130wbM2;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        Intrinsics.checkNotNullParameter(excludedScopes, "excludedScopes");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = scopes.iterator();
        while (it.hasNext()) {
            C1790020wZZ c1790020wZZ = (C1790020wZZ) it.next();
            if (!TextUtils.isEmpty(c1790020wZZ.LIZJ()) && !Intrinsics.areEqual(engine.getDomain(), c1790020wZZ.LIZJ())) {
                CopyOnWriteArrayList<WeakReference<PzComponent>> copyOnWriteArrayList = LIZ;
                ArrayList arrayList3 = new ArrayList();
                Iterator<WeakReference<PzComponent>> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    WeakReference<PzComponent> next = it2.next();
                    WeakReference<PzComponent> weakReference3 = next;
                    if (weakReference3.get() != null) {
                        PzComponent pzComponent = weakReference3.get();
                        if (pzComponent != null && (weakReference2 = pzComponent.LIZ) != null && (interfaceC1791130wbM2 = weakReference2.get()) != null) {
                            domain = interfaceC1791130wbM2.getDomain();
                        } else {
                            domain = null;
                        }
                        if (Intrinsics.areEqual(domain, c1790020wZZ.LIZJ())) {
                            arrayList3.add(next);
                        }
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object obj = ((Reference) it3.next()).get();
                    if (obj != null) {
                        arrayList4.add(obj);
                    }
                }
                arrayList = new ArrayList();
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    PzComponent pzComponent2 = (PzComponent) next2;
                    C1790490waK c1790490waK = pzComponent2.LIZJ;
                    if (c1790490waK != null && C1790360wa7.LIZ(pzComponent2, c1790490waK, c1790020wZZ)) {
                        arrayList.add(next2);
                    }
                }
            } else {
                CopyOnWriteArrayList<WeakReference<PzComponent>> copyOnWriteArrayList2 = LIZ;
                ArrayList arrayList5 = new ArrayList();
                Iterator<WeakReference<PzComponent>> it5 = copyOnWriteArrayList2.iterator();
                while (it5.hasNext()) {
                    WeakReference<PzComponent> next3 = it5.next();
                    WeakReference<PzComponent> weakReference4 = next3;
                    if (weakReference4.get() != null) {
                        PzComponent pzComponent3 = weakReference4.get();
                        if (pzComponent3 != null && (weakReference = pzComponent3.LIZ) != null) {
                            interfaceC1791130wbM = weakReference.get();
                        } else {
                            interfaceC1791130wbM = null;
                        }
                        if (Intrinsics.areEqual(interfaceC1791130wbM, engine)) {
                            arrayList5.add(next3);
                        }
                    }
                }
                ArrayList arrayList6 = new ArrayList();
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    Object obj2 = ((Reference) it6.next()).get();
                    if (obj2 != null) {
                        arrayList6.add(obj2);
                    }
                }
                arrayList = new ArrayList();
                Iterator it7 = arrayList6.iterator();
                while (it7.hasNext()) {
                    Object next4 = it7.next();
                    PzComponent pzComponent4 = (PzComponent) next4;
                    C1790490waK c1790490waK2 = pzComponent4.LIZJ;
                    if (c1790490waK2 != null && C1790360wa7.LIZ(pzComponent4, c1790490waK2, c1790020wZZ)) {
                        arrayList.add(next4);
                    }
                }
            }
            arrayList2.addAll(arrayList);
        }
        if (!excludedScopes.isEmpty()) {
            ArrayList arrayList7 = new ArrayList();
            Iterator it8 = arrayList2.iterator();
            while (it8.hasNext()) {
                Object next5 = it8.next();
                PzComponent pzComponent5 = (PzComponent) next5;
                if (!(excludedScopes instanceof Collection) || !excludedScopes.isEmpty()) {
                    Iterator it9 = excludedScopes.iterator();
                    while (it9.hasNext()) {
                        C1790020wZZ c1790020wZZ2 = (C1790020wZZ) it9.next();
                        C1790490waK c1790490waK3 = pzComponent5.LIZJ;
                        if (c1790490waK3 == null || !C1790360wa7.LIZ(pzComponent5, c1790490waK3, c1790020wZZ2)) {
                        }
                    }
                }
                arrayList7.add(next5);
            }
            return arrayList7;
        }
        return arrayList2;
    }
}
