package com.ss.ugc.android.cachalot.common.async.pipeline;

import com.ss.ugc.android.cachalot.api.Trigger;
import com.ss.ugc.android.cachalot.common.async.controller.IndividualBindConfig;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SerialPreloader {
    public final AsyncBindManager<?> LIZ;
    public final Queue<Integer> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final boolean LIZLLL;
    public final Trigger LJ;
    public final boolean LJFF;
    public final Function0<Unit> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public SerialPreloader() {
        throw null;
    }

    public final void LIZ() {
        if (this.LJII) {
            return;
        }
        if (this.LJFF) {
            this.LJIIIIZZ = true;
            Integer numPoll = this.LIZIZ.poll();
            if (numPoll != null) {
                this.LIZ.LJ(numPoll.intValue(), new IndividualBindConfig(false, this.LIZLLL, false, false, this.LIZJ, new ALambdaS880S0100000_49(this, 277), null, null, null, 973), this.LJ);
                return;
            }
            this.LJIIIIZZ = false;
            this.LJI.invoke();
            return;
        }
        while ((!this.LIZIZ.isEmpty()) && !this.LJII) {
            Integer numPoll2 = this.LIZIZ.poll();
            if (numPoll2 != null) {
                this.LIZ.LJ(numPoll2.intValue(), new IndividualBindConfig(false, this.LIZLLL, false, false, null, null, null, null, null, 1021), this.LJ);
            }
        }
    }

    public SerialPreloader(AsyncBindManager bindManager, Queue preloadQ, Function0 canContinue, boolean z, Trigger trigger, boolean z2, Function0 onComplete, int i) {
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 32) != 0 ? true : z2;
        onComplete = (i & 64) != 0 ? AFLambdaS347S0000000_49.get$arr$(191) : onComplete;
        Intrinsics.checkNotNullParameter(bindManager, "bindManager");
        Intrinsics.checkNotNullParameter(preloadQ, "preloadQ");
        Intrinsics.checkNotNullParameter(canContinue, "canContinue");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        this.LIZ = bindManager;
        this.LIZIZ = preloadQ;
        this.LIZJ = canContinue;
        this.LIZLLL = z;
        this.LJ = trigger;
        this.LJFF = z2;
        this.LJI = onComplete;
    }
}
