package com.ss.android.ugc.aweme.task.commontask.videotask.rule;

import X.AbstractC1103060ehZ;
import X.InterfaceC1101920efj;
import X.InterfaceC1103330ei0;
import Y.AObjectS163S0100000_25;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class LivePreviewRule extends AbstractC1103060ehZ {
    public final long LIZLLL;
    public InterfaceC1103330ei0<Boolean> LJFF;
    public final String LJ = "LivePreviewRule";
    public final AObjectS163S0100000_25 LJI = new AObjectS163S0100000_25(this, 19);

    @Override // X.AbstractC1103060ehZ
    public final String LIZLLL() {
        return this.LJ;
    }

    public LivePreviewRule(long j) {
        this.LIZLLL = j;
    }

    @Override // X.C1101930efk
    public final void LIZ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 345);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }

    @Override // X.C1101930efk
    public final void LIZJ(InterfaceC1101920efj<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.LIZJ(observer);
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 346);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LJ(aLambdaS856S0100000_25);
    }
}
