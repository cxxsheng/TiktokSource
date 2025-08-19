package com.ss.android.ugc.aweme.task.commontask.videotask.rule;

import X.AbstractC1103060ehZ;
import X.C1025390cgI;
import X.C1037103uo;
import X.InterfaceC1101920efj;
import Y.AObjectS163S0100000_25;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PageRuleV2 extends AbstractC1103060ehZ {
    public static final C1037103uo LJIIIIZZ = new C1037103uo();
    public final Function2<String, String, Boolean> LIZLLL;
    public C1025390cgI LJ;
    public final AObjectS163S0100000_25 LJFF;
    public final AObjectS163S0100000_25 LJI;
    public final String LJII;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJII;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 349);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 350);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PageRuleV2(Function2<? super String, ? super String, Boolean> mRuleInput) {
        Intrinsics.checkNotNullParameter(mRuleInput, "mRuleInput");
        this.LIZLLL = mRuleInput;
        this.LJFF = new AObjectS163S0100000_25(this, 21);
        this.LJI = new AObjectS163S0100000_25(this, 22);
        this.LJII = "PageRuleV2";
    }
}
