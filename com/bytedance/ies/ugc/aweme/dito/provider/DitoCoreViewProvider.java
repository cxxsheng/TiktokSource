package com.bytedance.ies.ugc.aweme.dito.provider;

import X.C1906280zb5;
import X.C1908950zfO;
import X.C1910320zhb;
import X.InterfaceC10706040n;
import X.InterfaceC944803fv;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class DitoCoreViewProvider implements InterfaceC944803fv {
    public final Map<String, InterfaceC10706040n> LIZ;

    @Override // X.InterfaceC944803fv
    public final Map<String, InterfaceC10706040n> LIZ() {
        return this.LIZ;
    }

    public DitoCoreViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dito_empty_space_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(23), AFLambdaS414S0000000_1.get$arr$(24)));
        linkedHashMap.put("dito_view_pager", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(25), AFLambdaS414S0000000_1.get$arr$(26)));
        this.LIZ = linkedHashMap;
    }

    @Override // X.InterfaceC944803fv
    public final BaseDitoModel<?> LIZIZ(DitoViewModel ditoViewModel, C1910320zhb c1910320zhb) {
        return C1908950zfO.LIZ(ditoViewModel, c1910320zhb, this);
    }

    @Override // X.InterfaceC944803fv
    public final BaseDitoView<?> LIZJ(Context context, C1910320zhb c1910320zhb, DitoViewModel ditoViewModel, BaseDitoModel<?> baseDitoModel) {
        return C1908950zfO.LIZIZ(this, context, c1910320zhb, ditoViewModel, baseDitoModel);
    }
}
