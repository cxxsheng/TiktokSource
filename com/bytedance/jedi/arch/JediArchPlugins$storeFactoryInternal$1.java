package com.bytedance.jedi.arch;

import com.bytedance.jedi.arch.internal.RxStore;
import io.reactivex.Scheduler;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class JediArchPlugins$storeFactoryInternal$1 extends Lambda implements Function2<JediViewModel<State>, State, RxStore<State>> {
    public JediArchPlugins$storeFactoryInternal$1() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ RxStore<State> invoke(JediViewModel<State> jediViewModel, State state) {
        State state2 = state;
        Intrinsics.checkNotNullParameter(jediViewModel, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(state2, "state");
        JediArchPlugins.INSTANCE.getClass();
        return new RxStore<>(state2, (Scheduler) JediArchPlugins.LIZJ.invoke());
    }
}
