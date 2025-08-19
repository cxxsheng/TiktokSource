package com.ss.android.ugc.pendant.atom.impl.task;

import X.C1102960ehP;
import X.InterfaceC1102540egj;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.jvm.internal.ALambdaS85S0210000_25;

/* loaded from: classes19.dex */
public final class PendantVideoTypeRule$listener$1 implements InterfaceC1102540egj {
    public final /* synthetic */ PendantVideoTypeRule LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // X.InterfaceC1102540egj
    public final void LIZ(C1102960ehP c1102960ehP) {
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS85S0210000_25 aLambdaS85S0210000_25 = new ALambdaS85S0210000_25(this.LIZ, c1102960ehP, this.LIZIZ, 5);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS85S0210000_25);
    }

    public PendantVideoTypeRule$listener$1(PendantVideoTypeRule pendantVideoTypeRule, boolean z) {
        this.LIZ = pendantVideoTypeRule;
        this.LIZIZ = z;
    }
}
