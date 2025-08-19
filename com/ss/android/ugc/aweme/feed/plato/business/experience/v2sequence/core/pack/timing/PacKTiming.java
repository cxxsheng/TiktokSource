package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing;

import X.RunnableC885503Ri;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;

/* loaded from: classes12.dex */
public abstract class PacKTiming {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 234));

    public abstract int LIZ();

    public boolean LIZIZ() {
        return false;
    }

    public abstract void LIZLLL(String str);

    public static void LIZJ(PacKTiming pacKTiming) {
        if (pacKTiming.LIZIZ()) {
            pacKTiming.LIZLLL(null);
        } else {
            SequenceWorkThread.LIZ(new RunnableC885503Ri(pacKTiming, null));
        }
    }
}
