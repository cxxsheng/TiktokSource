package com.ss.android.ugc.aweme.task.commontask.videotask.rule;

import X.AbstractC1103060ehZ;
import X.InterfaceC1101920efj;
import Y.AObjectS163S0100000_25;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.util.List;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PageRule extends AbstractC1103060ehZ {
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final AObjectS163S0100000_25 LJFF;
    public final String LJI;

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJI;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 347);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 348);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    public PageRule(List<String> mPageInfoRule, boolean z) {
        Intrinsics.checkNotNullParameter(mPageInfoRule, "mPageInfoRule");
        this.LIZLLL = mPageInfoRule;
        this.LJ = z;
        this.LJFF = new AObjectS163S0100000_25(this, 20);
        this.LJI = "PageRule";
    }
}
