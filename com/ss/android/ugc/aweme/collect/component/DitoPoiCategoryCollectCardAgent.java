package com.ss.android.ugc.aweme.collect.component;

import X.C1910320zhb;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.IDitoViewAgentSpi;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class DitoPoiCategoryCollectCardAgent implements IDitoViewAgentSpi {
    public final String LIZ = "collect_card_poi_list";
    public final Function2<Context, C1910320zhb, BaseDitoView<?>> LIZIZ = AFLambdaS414S0000000_1.get$arr$(63);
    public final Function2<DitoViewModel, C1910320zhb, BaseDitoModel<?>> LIZJ = AFLambdaS414S0000000_1.get$arr$(62);

    public static DitoPoiCategoryCollectCardAgent LIZJ() {
        return new DitoPoiCategoryCollectCardAgent();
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
