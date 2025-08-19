package com.ss.android.ugc.aweme.homepage.touch.utils;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class ConflatedEventBus<T> {
    public final MutableStateFlow<Pair<Integer, T>> LIZ;
    public final ConflatedEventBus$special$$inlined$mapNotNull$1 LIZIZ;
    public final Object LIZJ;

    public ConflatedEventBus() {
        this(null);
    }

    public ConflatedEventBus(Object obj) {
        MutableStateFlow<Pair<Integer, T>> MutableStateFlow = StateFlowKt.MutableStateFlow(new Pair(Integer.MIN_VALUE, null));
        this.LIZ = MutableStateFlow;
        this.LIZIZ = new ConflatedEventBus$special$$inlined$mapNotNull$1(MutableStateFlow);
        Object second = MutableStateFlow.getValue().getSecond();
        this.LIZJ = second == null ? Boolean.FALSE : second;
    }

    public final void LIZ(T data) {
        Intrinsics.checkNotNullParameter(data, "data");
        MutableStateFlow<Pair<Integer, T>> mutableStateFlow = this.LIZ;
        mutableStateFlow.setValue(new Pair<>(Integer.valueOf(mutableStateFlow.getValue().getFirst().intValue() + 1), data));
    }
}
