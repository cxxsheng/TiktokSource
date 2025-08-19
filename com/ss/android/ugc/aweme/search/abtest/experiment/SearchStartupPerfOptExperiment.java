package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1169980gRV;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("search_startup_perf_opt")
/* loaded from: classes20.dex */
public final class SearchStartupPerfOptExperiment {
    public static final SearchStartupPerfOptExperiment LIZ = new SearchStartupPerfOptExperiment();
    public static final C1169980gRV LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean isEnableV3;

    @JvmStatic
    public static final boolean searchAlphaAnim() {
        if (LIZIZ.LIZIZ() == 1) {
            return true;
        }
        return false;
    }

    static {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C1169980gRV c1169980gRV = new C1169980gRV();
        C1169980gRV c1169980gRV2 = (C1169980gRV) ABManager.getInstance().getValueSafely(true, "search_startup_perf_opt", 31744, C1169980gRV.class, c1169980gRV);
        if (c1169980gRV2 != null) {
            c1169980gRV = c1169980gRV2;
        }
        LIZIZ = c1169980gRV;
        boolean z5 = false;
        if (c1169980gRV.LJFF() == 1) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (c1169980gRV.LJI() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        LIZLLL = z2;
        if (c1169980gRV.LJII() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        isEnableV3 = z3;
        if (c1169980gRV.LJIIIIZZ() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        LJ = z4;
        if (c1169980gRV.LJIIIZ() == 1) {
            z5 = true;
        }
        LJFF = z5;
    }
}
