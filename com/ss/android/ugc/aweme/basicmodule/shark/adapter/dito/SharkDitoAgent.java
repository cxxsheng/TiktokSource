package com.ss.android.ugc.aweme.basicmodule.shark.adapter.dito;

import X.C1910320zhb;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.IDitoViewAgentSpi;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class SharkDitoAgent implements IDitoViewAgentSpi {
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZ = AFLambdaS414S0000000_1.get$arr$(31);
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZIZ = AFLambdaS414S0000000_1.get$arr$(32);
    public final String LIZJ = "shark-container";

    public static SharkDitoAgent LIZJ() {
        return new SharkDitoAgent();
    }

    @Override // X.InterfaceC10706040n
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC10706040n
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZIZ() {
        return this.LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.data.IDitoViewAgentSpi
    public final String getSubType() {
        return this.LIZJ;
    }
}
