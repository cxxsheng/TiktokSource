package com.bytedance.ies.fluent2.rxjava;

import X.C1AEZ;
import X.C1AFS;
import X.C2180391AEw;
import X.InterfaceC2180401AEx;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentRxManagerKt {
    public static final WeakHashMap<InterfaceC2180401AEx<?, ?, ?>, FluentRxNetManager<?, ?, ?>> LIZ = new WeakHashMap<>();
    public static final WeakHashMap<C1AEZ<?>, C1AFS<?>> LIZIZ;

    static {
        new WeakHashMap();
        new WeakHashMap();
        LIZIZ = new WeakHashMap<>();
    }

    public static final FluentRxNetManager<?, ?, ?> LIZ(C2180391AEw<?, ?, ?> c2180391AEw) {
        Intrinsics.checkNotNullParameter(c2180391AEw, "<this>");
        WeakHashMap<InterfaceC2180401AEx<?, ?, ?>, FluentRxNetManager<?, ?, ?>> weakHashMap = LIZ;
        FluentRxNetManager<?, ?, ?> fluentRxNetManager = weakHashMap.get(c2180391AEw.LIZIZ);
        if (fluentRxNetManager == null) {
            FluentRxNetManager<?, ?, ?> fluentRxNetManager2 = new FluentRxNetManager<>(c2180391AEw.LIZIZ);
            weakHashMap.put(c2180391AEw.LIZIZ, fluentRxNetManager2);
            LIZJ(c2180391AEw, new ALambdaS877S0100000_46(c2180391AEw, (C2180391AEw<Object, Object, Object>) 28));
            return fluentRxNetManager2;
        }
        return fluentRxNetManager;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <Item, Response, RequestParam> C1AFS<Item> LIZIZ(C2180391AEw<Item, Response, RequestParam> c2180391AEw) {
        Intrinsics.checkNotNullParameter(c2180391AEw, "<this>");
        WeakHashMap<C1AEZ<?>, C1AFS<?>> weakHashMap = LIZIZ;
        C1AFS<Item> c1afs = (C1AFS) weakHashMap.get(c2180391AEw.LJFF.getValue());
        if (c1afs == null) {
            C1AFS<Item> c1afs2 = new C1AFS<>((C1AEZ) c2180391AEw.LJFF.getValue());
            weakHashMap.put(c2180391AEw.LJFF.getValue(), c1afs2);
            LIZJ(c2180391AEw, new ALambdaS877S0100000_46(c2180391AEw, (C2180391AEw<Object, Object, Object>) 29));
            return c1afs2;
        }
        return c1afs;
    }

    public static final void LIZJ(C2180391AEw<?, ?, ?> c2180391AEw, final Function0<Unit> function0) {
        LifecycleOwner lifecycleOwner = c2180391AEw.LIZLLL.get();
        if (lifecycleOwner != null && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.08zb
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        source.getLifecycle().removeObserver(this);
                        function0.invoke();
                    }
                }
            });
        } else {
            function0.invoke();
        }
    }
}
