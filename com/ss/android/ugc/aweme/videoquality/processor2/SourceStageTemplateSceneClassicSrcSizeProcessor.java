package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C1I9I;
import X.C708730RkK;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageTemplateSceneClassicSrcSizeProcessor {
    public final C708730RkK LIZ;
    public final String LIZIZ;

    public final C1I9I LIZ() {
        final String str = this.LIZIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C1I9I>(str) { // from class: X.1I9J
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                return new C1I9I(this.LIZ, this.LIZIZ);
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 195));
        return (C1I9I) c1i2a.LIZ();
    }

    public SourceStageTemplateSceneClassicSrcSizeProcessor(C708730RkK initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:TemplateScene:ClassicSrcSize";
    }
}
