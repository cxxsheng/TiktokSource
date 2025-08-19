package com.ss.android.ugc.aweme.dito.container.ui;

import X.C1910320zhb;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.IDitoViewAgentSpi;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class DitoSketchViewAgent implements IDitoViewAgentSpi {
    public final String LIZ = "dito_container_sketch";
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZIZ = AFLambdaS414S0000000_1.get$arr$(71);
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZJ = AFLambdaS414S0000000_1.get$arr$(70);

    public static DitoSketchViewAgent LIZJ() {
        return new DitoSketchViewAgent();
    }

    @Override // X.InterfaceC10706040n
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC10706040n
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.data.IDitoViewAgentSpi
    public final String getSubType() {
        return this.LIZ;
    }
}
