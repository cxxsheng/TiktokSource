package com.ss.android.ugc.pendant.atom.impl.task;

import X.AbstractC1103060ehZ;
import X.C1102520egh;
import X.InterfaceC1101920efj;
import X.RunnableC1102530egi;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MultiImageTimeRule extends AbstractC1103060ehZ {
    public final long LIZLLL;
    public final String LJ = "MultiImageTimeRule";
    public final String LJFF = "MultiImageTimeRule2";
    public final RunnableC1102530egi LJI = new Runnable() { // from class: X.0egi
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            ALog.d(this.a.LJFF, "time up stop");
            this.a.LIZIZ(Boolean.FALSE);
        }
    };
    public final C1102520egh LJII = new C1102520egh(this);

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0egi] */
    public MultiImageTimeRule(long j) {
        this.LIZLLL = j;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 450);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 451);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }
}
