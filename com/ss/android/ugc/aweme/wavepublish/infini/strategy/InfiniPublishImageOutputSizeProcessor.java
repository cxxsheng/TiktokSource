package com.ss.android.ugc.aweme.wavepublish.infini.strategy;

import X.C0T5T;
import X.C1I2A;
import X.C757070Tg6;
import X.C757090Tg8;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPublishImageOutputSizeProcessor {
    public final CreationData LIZ;
    public final InfiniPackData LIZIZ;
    public final String LIZJ;

    public final int[] LIZ() {
        C1I2A c1i2a = new C1I2A(new C757070Tg6(this.LIZJ));
        c1i2a.LIZIZ(new ALambdaS902S0100000_18(this, 931));
        C757090Tg8 c757090Tg8 = (C757090Tg8) c1i2a.LIZ();
        C0T5T.LJ(new ALambdaS543S0200000_18(this, c757090Tg8, 108));
        return new int[]{c757090Tg8.getOutputSize().getWidth(), c757090Tg8.getOutputSize().getHeight()};
    }

    public InfiniPublishImageOutputSizeProcessor(CreationData creationData, InfiniPackData initParams) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = creationData;
        this.LIZIZ = initParams;
        this.LIZJ = "InfiniPublishStage:OutputSize";
    }
}
