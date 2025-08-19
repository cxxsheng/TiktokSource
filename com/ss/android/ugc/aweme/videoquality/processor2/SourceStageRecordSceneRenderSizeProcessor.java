package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C2382771I9g;
import X.C701600RXf;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageRecordSceneRenderSizeProcessor {
    public final C701600RXf LIZ;
    public final String LIZIZ;

    public final C2382771I9g LIZ() {
        final String str = this.LIZIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C2382771I9g>(str) { // from class: X.1I9h
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C2382771I9g c2382771I9g = new C2382771I9g(this.LIZ, this.LIZIZ);
                C2317371Fga.LJIILJJIL.LIZ();
                int i = C2382801I9j.LIZ;
                C2317371Fga.LJIILJJIL.LIZ();
                c2382771I9g.LIZJ.setValue(c2382771I9g, C2382771I9g.LIZLLL[0], new CompileConfigResolution(i, C2382801I9j.LIZIZ));
                return c2382771I9g;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(new ALambdaS936S0100000_52(this, 192));
        return (C2382771I9g) c1i2a.LIZ();
    }

    public SourceStageRecordSceneRenderSizeProcessor(C701600RXf initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:RecordScene:RenderSize";
    }
}
