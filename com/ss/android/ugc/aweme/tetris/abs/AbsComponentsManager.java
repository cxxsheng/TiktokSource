package com.ss.android.ugc.aweme.tetris.abs;

import X.AbstractC786000Ulf;
import X.C039G;
import X.C0O4H;
import X.C0O4I;
import X.C0O4J;
import X.C0O4K;
import X.C0UW4;
import X.C21635019ez;
import X.C785830UlO;
import X.InterfaceC202376140l;
import X.InterfaceC983603mB;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS22S0410000_14;
import kotlin.jvm.internal.ALambdaS68S0500000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsComponentsManager<T> {
    public final List<? extends InterfaceC983603mB<T>> LIZ;
    public C0UW4<T> LIZIZ;
    public final Map<String, C0O4J<T>> LIZJ;
    public final List<C0O4J<T>> LIZLLL;
    public final List<AbstractC786000Ulf<T>> LJ;
    public Object LJFF;
    public String LJI;
    public volatile boolean LJII;

    public final void LIZLLL() {
        this.LJII = true;
        this.LIZ.clear();
        ((ArrayList) this.LIZLLL).clear();
        ((LinkedHashMap) this.LIZJ).clear();
    }

    public AbsComponentsManager(List<? extends InterfaceC983603mB<T>> componentGroups) {
        Intrinsics.checkNotNullParameter(componentGroups, "componentGroups");
        this.LIZ = componentGroups;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new ArrayList();
        this.LJ = CollectionsKt__CollectionsKt.mutableListOf(new C785830UlO());
        this.LJI = "";
    }

    public final void LIZIZ(View holder, String componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0O4J c0o4j = (C0O4J) ((LinkedHashMap) this.LIZJ).get(componentName);
        if (c0o4j != null) {
            if (c0o4j instanceof InterfaceC202376140l) {
                ((InterfaceC202376140l) c0o4j).LJLI(holder);
                return;
            }
            throw new IllegalStateException("Component is not ViewComponent!");
        }
    }

    public final void LIZJ(Object holder, String holderName) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(holderName, "holderName");
        this.LJFF = holder;
        this.LJI = holderName;
        this.LJII = false;
        Iterator<? extends InterfaceC983603mB<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().init(holder);
        }
        Iterator<? extends InterfaceC983603mB<T>> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            List<C0O4J<T>> components = it2.next().getComponents();
            if (!components.isEmpty()) {
                for (C0O4J<T> c0o4j : components) {
                    this.LIZJ.put(c0o4j.getClass().getSimpleName(), c0o4j);
                    ((ArrayList) this.LIZLLL).add(c0o4j);
                }
            }
        }
    }

    public final List<C0O4I<T>> LJ(T t2, boolean z) {
        T t3;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            C0O4J c0o4j = (C0O4J) it.next();
            Collection<C0O4K<T>> componentMessages = c0o4j.getComponentMessages();
            if (componentMessages != null) {
                ArrayList arrayList2 = new ArrayList();
                for (T t4 : componentMessages) {
                    C0O4K c0o4k = (C0O4K) t4;
                    if (Intrinsics.areEqual(c0o4k.LIZ, t2) && (!z || (c0o4j instanceof C0O4H) || c0o4k.LIZLLL)) {
                        arrayList2.add(t4);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new C0O4I((C0O4K) it2.next(), c0o4j));
                }
                arrayList.addAll(arrayList3);
            }
        }
        List<AbstractC786000Ulf<T>> list = this.LJ;
        if (list != null && !list.isEmpty()) {
            for (AbstractC786000Ulf<T> abstractC786000Ulf : this.LJ) {
                if (Intrinsics.areEqual(abstractC786000Ulf.LIZ, t2) || (t3 = abstractC786000Ulf.LIZ) == State.NULL || t3 == null) {
                    arrayList = (List<C0O4I<T>>) CollectionsKt___CollectionsKt.toMutableList((Collection) abstractC786000Ulf.LIZ(arrayList));
                }
            }
        }
        return arrayList;
    }

    public final void LIZ(final T t2, final Bundle bundle, final C039G c039g) {
        List<C0O4I<T>> listLJ = LJ(t2, false);
        C0UW4<T> c0uw4 = this.LIZIZ;
        if (c0uw4 != null) {
            c0uw4.LIZIZ(listLJ, t2, this.LJI, new ALambdaS68S0500000_48(this, listLJ, t2, bundle, c039g, 0));
        } else {
            LJFF(listLJ, t2, false, bundle, c039g);
        }
        final C21635019ez c21635019ez = (C21635019ez) this;
        LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: com.ss.android.ugc.aweme.tetris.abs.AbsComponentsManager$bindComponentsType$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (c21635019ez.LJII) {
                    return;
                }
                try {
                    List listLJ2 = c21635019ez.LJ(t2, true);
                    AbsComponentsManager<T> absComponentsManager = c21635019ez;
                    C0UW4<T> c0uw42 = absComponentsManager.LIZIZ;
                    if (c0uw42 != 0) {
                        T t3 = t2;
                        c0uw42.LIZIZ(listLJ2, t3, absComponentsManager.LJI, new ALambdaS68S0500000_48(absComponentsManager, listLJ2, t3, bundle, c039g, 1));
                    } else {
                        absComponentsManager.LJFF(listLJ2, t2, true, bundle, c039g);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tet.abs5.AbsComponentsManager$bindComponentsType$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public final void LJFF(List<C0O4I<T>> list, T t2, boolean z, Bundle bundle, C039G c039g) {
        for (C0O4I<T> c0o4i : list) {
            C0UW4<T> c0uw4 = this.LIZIZ;
            if (c0uw4 != null) {
                c0uw4.LIZ(c0o4i, t2, this.LJFF, this.LJI, new ALambdaS22S0410000_14((C0O4I) c0o4i, (C0O4I<Bundle>) t2, bundle, (Bundle) c039g, (C039G) z, true));
            } else {
                c0o4i.LIZIZ.run(c0o4i.LIZ.LIZIZ, t2, bundle, c039g, z);
            }
        }
    }
}
