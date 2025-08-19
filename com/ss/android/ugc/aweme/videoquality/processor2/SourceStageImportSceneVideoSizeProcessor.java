package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C2382861I9p;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageImportSceneVideoSizeProcessor {
    public final String LIZ;

    public SourceStageImportSceneVideoSizeProcessor() {
        new Object();
        this.LIZ = "SourceStage:ImportScene:VideoSize";
    }

    public final C2382861I9p LIZ() {
        final String str = this.LIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C2382861I9p>(str) { // from class: X.1I9r
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C2382861I9p c2382861I9p = new C2382861I9p(this.LIZ, this.LIZIZ);
                c2382861I9p.LIZJ.setValue(c2382861I9p, C2382861I9p.LIZLLL[0], new CompileConfigResolution(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H));
                return c2382861I9p;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(AFLambdaS412S0000000_52.get$arr$(73));
        return (C2382861I9p) c1i2a.LIZ();
    }
}
