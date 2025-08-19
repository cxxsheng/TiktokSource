package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import X.AbstractC1717750uh0;
import X.InterfaceC1717700ugv;
import X.InterfaceC1721300umj;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DrawerConfig<T extends RipsUI<?, ?>> implements Comparable<DrawerConfig<T>>, InterfaceC1721300umj {
    public static final /* synthetic */ int g = 0;
    public final Function0<RipsUI<BasicRipsLogic<State>, State>> a;
    public final Class<RipsUI<BasicRipsLogic<State>, State>> b;
    public final Class<BasicRipsLogic<State>> c;
    public final Class<State> d;
    public final AbstractC1717750uh0 e;
    public final Lazy f;

    public final RipsUI<BasicRipsLogic<State>, State> LIZJ() {
        return (RipsUI) this.f.getValue();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        DrawerConfig other = (DrawerConfig) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return other.e.LIZIZ - this.e.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1721300umj
    public final void LIZIZ(NestedRipsUI<?, ?> parent) {
        InterfaceC1717700ugv interfaceC1717700ugv;
        Intrinsics.checkNotNullParameter(parent, "parent");
        RipsUI<BasicRipsLogic<State>, State> ripsUILIZJ = LIZJ();
        int i = this.e.LIZJ;
        parent.linkToParent(ripsUILIZJ);
        parent.getRipsContext().bindInternal(ripsUILIZJ, i, RipsUI.class, BasicRipsLogic.class, State.class);
        if ((parent instanceof InterfaceC1717700ugv) && (interfaceC1717700ugv = (InterfaceC1717700ugv) parent) != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.feature.input.DrawerConfig<com.ss.android.ugc.aweme.rips.RipsUI<*, *>>");
            interfaceC1717700ugv.bind(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DrawerConfig(Function0<? extends RipsUI<BasicRipsLogic<State>, State>> initializer, Class<RipsUI<BasicRipsLogic<State>, State>> uiClazz, Class<BasicRipsLogic<State>> logicClazz, Class<State> stateClazz, AbstractC1717750uh0 area) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        Intrinsics.checkNotNullParameter(area, "area");
        this.a = initializer;
        this.b = uiClazz;
        this.c = logicClazz;
        this.d = stateClazz;
        this.e = area;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 263));
    }
}
