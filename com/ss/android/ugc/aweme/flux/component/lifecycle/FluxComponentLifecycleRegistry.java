package com.ss.android.ugc.aweme.flux.component.lifecycle;

import X.AbstractC797740VAz;
import X.C792010UvM;
import X.C792030UvO;
import X.C792080UvT;
import X.InterfaceC791880Uv9;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.flux.exp.FluxLifecycleBugFix;
import com.ss.android.ugc.aweme.flux.utils.BlockMutableSharedFlow;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FluxComponentLifecycleRegistry extends FluxComponentLifecycle implements LifecycleOwner {
    public final boolean a;
    public final boolean b;
    public final C792010UvM c;
    public Lifecycle.State d;
    public final C792080UvT e;
    public final Set<InterfaceC791880Uv9> f;
    public FluxComponentLifecycle.Event g;
    public final Function2<FluxComponentLifecycle.State, FluxComponentLifecycle.State, Unit> h;
    public final BlockMutableSharedFlow<FluxComponentLifecycle.State> i;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        if (this.a) {
            return this.c.d;
        }
        return this.e;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0UvT] */
    public FluxComponentLifecycleRegistry() {
        boolean z;
        if (FluxLifecycleBugFix.LIZ() != 3 && FluxLifecycleBugFix.LIZ() != 2) {
            z = false;
        } else {
            z = true;
        }
        this.a = z;
        this.b = FluxLifecycleBugFix.LIZ() == 0;
        this.c = new C792010UvM();
        this.d = Lifecycle.State.INITIALIZED;
        this.e = new AbstractC797740VAz() { // from class: X.0UvT
            @Override // androidx.lifecycle.Lifecycle
            public final Lifecycle.State getCurrentState() {
                return this.a.d;
            }
        };
        this.f = new LinkedHashSet();
        this.h = new ALambdaS956S0100000_19(this, 29);
        BlockMutableSharedFlow<FluxComponentLifecycle.State> blockMutableSharedFlow = new BlockMutableSharedFlow<>(FluxComponentLifecycle.State.DESTROYED);
        ((ArrayList) blockMutableSharedFlow.LIZ).add(new FluxComponentLifecycleRegistry$_eventFlow$1$1(this, null));
        this.i = blockMutableSharedFlow;
    }

    public final void LIZ(InterfaceC791880Uv9 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.a) {
            C792010UvM c792010UvM = this.c;
            c792010UvM.getClass();
            c792010UvM.e.put(Integer.valueOf(observer.hashCode()), new C792030UvO(observer, c792010UvM.a));
            return;
        }
        this.f.add(observer);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle.Event r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry.LIZIZ(com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle$Event, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
