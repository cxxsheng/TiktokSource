package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C1I9L;
import X.C1IA4;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageCanvasSceneImageMaxSizeProcessor {
    public final C1IA4 LIZ;
    public final String LIZIZ;

    public final C1I9L LIZ() {
        final String str = this.LIZIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C1I9L>(str) { // from class: X.1IA3
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                return new C1I9L(this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 183));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 184));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 185));
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 186));
        return (C1I9L) c1i2a.LIZ();
    }

    public SourceStageCanvasSceneImageMaxSizeProcessor(C1IA4 initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:CanvasScene:ImageMaxSize";
    }
}
