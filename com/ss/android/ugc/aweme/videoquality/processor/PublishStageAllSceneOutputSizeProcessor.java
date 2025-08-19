package com.ss.android.ugc.aweme.videoquality.processor;

import X.C1I2A;
import X.C719740S4z;
import X.C757070Tg6;
import X.C757090Tg8;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class PublishStageAllSceneOutputSizeProcessor {
    public final C719740S4z LIZ;
    public final String LIZIZ;

    public final int[] LIZ() {
        C1I2A c1i2a = new C1I2A(new C757070Tg6(this.LIZIZ));
        new ALambdaS577S0200000_52(c1i2a, (C1I2A<C757090Tg8>) this, (PublishStageAllSceneOutputSizeProcessor) 18).invoke();
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 156));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 157));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 158));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 159));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, BalanceExecutionNormalLow.ID));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 161));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 162));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 163));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 154));
        new ALambdaS577S0200000_52(c1i2a, (C1I2A<C757090Tg8>) this, (PublishStageAllSceneOutputSizeProcessor) 17).invoke();
        C757090Tg8 c757090Tg8 = (C757090Tg8) c1i2a.LIZ();
        return new int[]{c757090Tg8.getOutputSize().getWidth(), c757090Tg8.getOutputSize().getHeight()};
    }

    public PublishStageAllSceneOutputSizeProcessor(C719740S4z initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "PublishStage:OutputSize";
    }
}
