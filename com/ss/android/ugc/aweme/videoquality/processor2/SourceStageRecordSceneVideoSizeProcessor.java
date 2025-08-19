package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C2382821I9l;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageRecordSceneVideoSizeProcessor {
    public final String LIZ;

    public SourceStageRecordSceneVideoSizeProcessor() {
        new Object();
        this.LIZ = "SourceStage:RecordScene:VideoSize";
    }

    public final C2382821I9l LIZ() {
        final String str = this.LIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C2382821I9l>(str) { // from class: X.1I9n
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C2382821I9l c2382821I9l = new C2382821I9l(this.LIZ, this.LIZIZ);
                c2382821I9l.LIZJ.setValue(c2382821I9l, C2382821I9l.LIZLLL[0], new CompileConfigResolution(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H));
                return c2382821I9l;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        });
        c1i2a.LIZIZ(AFLambdaS412S0000000_52.get$arr$(75));
        return (C2382821I9l) c1i2a.LIZ();
    }
}
