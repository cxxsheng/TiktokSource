package com.ss.android.ugc.aweme.videoquality.processor2;

import X.C1I2A;
import X.C1I2B;
import X.C1I9N;
import X.C693840R3j;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.AFLambdaS412S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SourceStageRecordScenePhotoSizeProcessor {
    public final C693840R3j LIZ;
    public final String LIZIZ;

    public final C1I9N LIZ() {
        final String str = this.LIZIZ;
        final C693840R3j c693840R3j = this.LIZ;
        C1I2A c1i2a = new C1I2A(new C1I2B<C1I9N>(str, c693840R3j) { // from class: X.1I9O
            public final String LIZ;
            public final C693840R3j LIZIZ;
            public final String LIZJ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZJ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C1I9N c1i9n = new C1I9N(this.LIZ, this.LIZJ);
                C693840R3j c693840R3j2 = this.LIZIZ;
                c1i9n.LIZJ.setValue(c1i9n, C1I9N.LIZLLL[0], new CompileConfigResolution(c693840R3j2.LIZ, c693840R3j2.LIZIZ));
                return c1i9n;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                Intrinsics.checkNotNullParameter(c693840R3j, "initParams");
                this.LIZ = str;
                this.LIZIZ = c693840R3j;
                this.LIZJ = "Default";
            }
        });
        c1i2a.LIZIZ(AFLambdaS412S0000000_52.get$arr$(74));
        return (C1I9N) c1i2a.LIZ();
    }

    public SourceStageRecordScenePhotoSizeProcessor(C693840R3j initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        this.LIZIZ = "SourceStage:RecordScene:PhotoSize";
    }
}
