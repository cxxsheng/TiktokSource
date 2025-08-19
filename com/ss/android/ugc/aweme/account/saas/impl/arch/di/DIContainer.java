package com.ss.android.ugc.aweme.account.saas.impl.arch.di;

import X.C0VD5;
import X.InterfaceC799830VJa;
import android.view.View;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DIContainer {
    public final View LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public DIContainer() {
        this(null);
    }

    public final Map<Class<C0VD5>, C0VD5> LIZLLL() {
        return (Map) this.LIZLLL.getValue();
    }

    public final Map<String, InterfaceC799830VJa<?, ?>> LJ() {
        return (Map) this.LIZIZ.getValue();
    }

    public final Map<Integer, View> LJFF() {
        return (Map) this.LIZJ.getValue();
    }

    public final void LIZJ() {
        LJ().clear();
        LJFF().clear();
        LIZLLL().clear();
    }

    public final void LIZ(InterfaceC799830VJa<?, ?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        LJ().put(component.getClass().getSimpleName(), component);
    }

    public DIContainer(View view) {
        this.LIZ = view;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(321));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(115));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(320));
    }

    public final void LIZIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJFF().put(Integer.valueOf(i), view);
    }
}
