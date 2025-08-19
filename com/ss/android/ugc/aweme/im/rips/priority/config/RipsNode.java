package com.ss.android.ugc.aweme.im.rips.priority.config;

import X.InterfaceC1728110uxi;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RipsNode<T extends RipsUI<?, ?>> {
    public static final /* synthetic */ int LJII = 0;
    public final Function0<RipsUI<BasicRipsLogic<State>, State>> LIZ;
    public final Class<RipsUI<BasicRipsLogic<State>, State>> LIZIZ;
    public final Class<BasicRipsLogic<State>> LIZJ;
    public final Class<State> LIZLLL;
    public final int LJ;
    public final Lazy LJFF;
    public boolean LJI;

    public final RipsUI<BasicRipsLogic<State>, State> LIZIZ() {
        return (RipsUI) this.LJFF.getValue();
    }

    public final void LIZ(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        ripsContext.bindInternal(LIZIZ(), this.LJ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RipsNode(Function0<? extends RipsUI<BasicRipsLogic<State>, State>> initializer, Class<RipsUI<BasicRipsLogic<State>, State>> uiClazz, Class<BasicRipsLogic<State>> logicClazz, Class<State> stateClazz, int i) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        Intrinsics.checkNotNullParameter(uiClazz, "uiClazz");
        Intrinsics.checkNotNullParameter(logicClazz, "logicClazz");
        Intrinsics.checkNotNullParameter(stateClazz, "stateClazz");
        this.LIZ = initializer;
        this.LIZIZ = uiClazz;
        this.LIZJ = logicClazz;
        this.LIZLLL = stateClazz;
        this.LJ = i;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 825));
    }
}
