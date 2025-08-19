package com.ss.android.ugc.pendant.atom.impl.task;

import X.C1102740eh3;
import X.InterfaceC1101970efo;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.jvm.internal.ALambdaS550S0200000_25;

/* loaded from: classes19.dex */
public final class PendantVideoProgressRule$listener$1 implements InterfaceC1101970efo {
    public final /* synthetic */ PendantVideoProgressRule LIZ;

    public PendantVideoProgressRule$listener$1(PendantVideoProgressRule pendantVideoProgressRule) {
        this.LIZ = pendantVideoProgressRule;
    }

    @Override // X.InterfaceC1101970efo
    public final void LIZ(C1102740eh3 c1102740eh3) {
        if (c1102740eh3 != null) {
            PendantVideoProgressRule pendantVideoProgressRule = this.LIZ;
            ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
            ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(c1102740eh3, pendantVideoProgressRule, 86);
            threadPoolUtils.getClass();
            ThreadPoolUtils.LIZJ(aLambdaS550S0200000_25);
        }
    }
}
