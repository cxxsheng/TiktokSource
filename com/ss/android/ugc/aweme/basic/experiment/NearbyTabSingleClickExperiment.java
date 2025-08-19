package com.ss.android.ugc.aweme.basic.experiment;

import X.C994500bsT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_tab_single_click_mode")
/* loaded from: classes17.dex */
public final class NearbyTabSingleClickExperiment {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(186));
        LIZ = lazy;
        boolean z2 = false;
        if (((Number) lazy.getValue()).intValue() != 1 && C994500bsT.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        LIZIZ = z;
        if (z && MainPageExperimentServiceImpl.LJI().LJFF() && C994500bsT.LIZ()) {
            z2 = true;
        }
        LIZJ = z2;
    }
}
