package com.ss.android.ugc.aweme.wavepublish.infini.strategy;

import X.C0TEQ;
import X.C1I2A;
import X.C757070Tg6;
import X.C757090Tg8;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPublishVideoOutputSizeProcessor {
    public final CreationData LIZ;
    public final InfiniPackData LIZIZ;
    public final String LIZJ;

    public final int[] LIZ() {
        C1I2A c1i2a = new C1I2A(new C757070Tg6(this.LIZJ));
        c1i2a.LIZIZ(new ALambdaS902S0100000_18(this, 932));
        C757090Tg8 c757090Tg8 = (C757090Tg8) c1i2a.LIZ();
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        VideoQualityWatchDog.LJJIII(new C0TEQ(this.LIZ).LIZIZ(0), new int[]{c757090Tg8.getOutputSize().getWidth(), c757090Tg8.getOutputSize().getHeight()});
        return new int[]{c757090Tg8.getOutputSize().getWidth(), c757090Tg8.getOutputSize().getHeight()};
    }

    public InfiniPublishVideoOutputSizeProcessor(CreationData creationData, InfiniPackData initParams) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = creationData;
        this.LIZIZ = initParams;
        this.LIZJ = "InfiniPublishStage:OutputSize";
    }
}
