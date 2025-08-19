package com.ss.ugc.android.cachalot.common.abtest.experiment;

import X.C1IVA;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;

@ABKey("cachalot_chunk_2_forecast_pre_bind_config")
/* loaded from: classes50.dex */
public final class Chunk2ForecastPreBindExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final C1IVA LIZ;
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;

    static {
        boolean z;
        C1IVA c1iva = new C1IVA();
        LIZ = c1iva;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(374));
        LIZIZ = lazy;
        boolean z2 = true;
        if (((C1IVA) lazy.getValue()).LIZIZ() == c1iva.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        LIZJ = z;
        if (((C1IVA) lazy.getValue()).LIZ() == c1iva.LIZ()) {
            z2 = false;
        }
        LIZLLL = z2;
    }
}
