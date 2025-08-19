package com.ss.android.ugc.aweme.helper;

import X.C0YHP;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import com.ss.android.ugc.aweme.search.absettings.ComponentCallbackConcurrentFixExperiment;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ComponentCallbacksHelper implements ComponentCallbacks {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(371));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(370));
    public boolean c;

    public final ConcurrentHashMap<Integer, WeakReference<C0YHP>> LIZIZ() {
        return (ConcurrentHashMap) this.b.getValue();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C0YHP c0yhp;
        if (ComponentCallbackConcurrentFixExperiment.LIZ()) {
            for (Map.Entry<Integer, WeakReference<C0YHP>> entry : LIZIZ().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                C0YHP c0yhp2 = entry.getValue().get();
                if (c0yhp2 != null) {
                    c0yhp2.onLowMemory();
                } else {
                    LIZIZ().remove(Integer.valueOf(iIntValue));
                }
            }
            return;
        }
        for (Reference reference : (List) this.a.getValue()) {
            if (reference != null && (c0yhp = (C0YHP) reference.get()) != null) {
                c0yhp.onLowMemory();
            }
        }
    }

    public final void LIZ(C0YHP componentCallbacks) {
        Intrinsics.checkNotNullParameter(componentCallbacks, "componentCallbacks");
        if (ComponentCallbackConcurrentFixExperiment.LIZ()) {
            LIZIZ().put(Integer.valueOf(componentCallbacks.hashCode()), new WeakReference<>(componentCallbacks));
        } else {
            ((List) this.a.getValue()).add(new WeakReference(componentCallbacks));
        }
    }

    public final void LIZJ(C0YHP componentCallbacks) {
        Object obj;
        Intrinsics.checkNotNullParameter(componentCallbacks, "componentCallbacks");
        if (ComponentCallbackConcurrentFixExperiment.LIZ()) {
            LIZIZ().remove(Integer.valueOf(componentCallbacks.hashCode()));
            return;
        }
        Iterator it = ((List) this.a.getValue()).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference == null || (obj = reference.get()) == null || obj == componentCallbacks) {
                it.remove();
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        C0YHP c0yhp;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (ComponentCallbackConcurrentFixExperiment.LIZ()) {
            for (Map.Entry<Integer, WeakReference<C0YHP>> entry : LIZIZ().entrySet()) {
                int iIntValue = entry.getKey().intValue();
                C0YHP c0yhp2 = entry.getValue().get();
                if (c0yhp2 != null) {
                    c0yhp2.onConfigurationChanged(newConfig);
                } else {
                    LIZIZ().remove(Integer.valueOf(iIntValue));
                }
            }
            return;
        }
        for (Reference reference : (List) this.a.getValue()) {
            if (reference != null && (c0yhp = (C0YHP) reference.get()) != null) {
                c0yhp.onConfigurationChanged(newConfig);
            }
        }
    }
}
