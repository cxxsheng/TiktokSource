package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.C1233980i6j;
import X.C1B8J;
import Y.ACallableS221S0000000_27;
import bolts.Task;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2RecImgPreConnectExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class C2ImagePreConnectComponent extends C1B8J {
    public static long b = -1;

    @Override // X.C1B8J
    public final void LJIJ() {
        List<String> listLIZJ;
        C1233980i6j c1233980i6j = C2RecImgPreConnectExp.LIZ;
        String scene = LJIILIIL().getScene().getValue();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Lazy lazy = C2RecImgPreConnectExp.LIZIZ;
        Integer numLIZ = ((C1233980i6j) lazy.getValue()).LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1 && (listLIZJ = ((C1233980i6j) lazy.getValue()).LIZJ()) != null && listLIZJ.contains(scene)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - b > 120000) {
                Task.callInBackground(new ACallableS221S0000000_27(this, 1));
                b = jCurrentTimeMillis;
            }
        }
    }
}
