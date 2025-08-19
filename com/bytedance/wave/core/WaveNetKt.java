package com.bytedance.wave.core;

import X.AbstractC745520T6d;
import X.C0T73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class WaveNetKt {
    public static final void LIZ(WaveNet addObserver, final Function1<? super AbstractC745520T6d, Unit> observer) {
        Intrinsics.checkNotNullParameter(addObserver, "$this$addObserver");
        Intrinsics.checkNotNullParameter(observer, "observer");
        addObserver.LIZ(new C0T73() { // from class: X.1I3o
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
                Intrinsics.checkNotNullParameter(event, "event");
                observer.invoke(event);
            }
        });
    }

    public static final void LIZIZ(WaveNet travelRunnable, Function1<? super WaveNode, Unit> action) {
        Intrinsics.checkNotNullParameter(travelRunnable, "$this$travelRunnable");
        Intrinsics.checkNotNullParameter(action, "action");
        travelRunnable.LJIIIIZZ(new ALambdaS936S0100000_52(action, 99), false);
    }
}
