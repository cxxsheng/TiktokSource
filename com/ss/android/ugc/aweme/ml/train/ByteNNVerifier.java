package com.ss.android.ugc.aweme.ml.train;

import X.C500510JdG;
import X.C500520JdH;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsByteNNVerifier;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ByteNNVerifier {
    public final File LIZ;
    public final Lazy LIZIZ;

    public ByteNNVerifier(File modelFile) {
        Intrinsics.checkNotNullParameter(modelFile, "modelFile");
        this.LIZ = modelFile;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 219));
    }

    public final C500520JdH LIZ(List<C500510JdG> dataSets) {
        boolean z;
        Intrinsics.checkNotNullParameter(dataSets, "dataSets");
        IToolsByteNNVerifier iToolsByteNNVerifier = (IToolsByteNNVerifier) this.LIZIZ.getValue();
        if (iToolsByteNNVerifier != null && iToolsByteNNVerifier.createEngine()) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (C500510JdG c500510JdG : dataSets) {
                float[] fArr = c500510JdG.LIZ;
                IToolsByteNNVerifier iToolsByteNNVerifier2 = (IToolsByteNNVerifier) this.LIZIZ.getValue();
                if (iToolsByteNNVerifier2 != null) {
                    float fDoVerification = iToolsByteNNVerifier2.doVerification(fArr);
                    if (fDoVerification >= 0.0f) {
                        boolean z2 = true;
                        if (fDoVerification > 0.5f) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (c500510JdG.LIZIZ[0] <= 0.5f) {
                            z2 = false;
                        }
                        if (z == z2) {
                            if (z) {
                                i++;
                            } else {
                                i2++;
                            }
                        } else if (z) {
                            i3++;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            C500520JdH c500520JdH = new C500520JdH(i, i2, i3, i4);
            IToolsByteNNVerifier iToolsByteNNVerifier3 = (IToolsByteNNVerifier) this.LIZIZ.getValue();
            if (iToolsByteNNVerifier3 != null) {
                iToolsByteNNVerifier3.destroyEngine();
            }
            return c500520JdH;
        }
        return null;
    }
}
