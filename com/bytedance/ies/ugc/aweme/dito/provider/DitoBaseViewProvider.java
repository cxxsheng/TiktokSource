package com.bytedance.ies.ugc.aweme.dito.provider;

import X.C1906280zb5;
import X.C1908950zfO;
import X.C1910320zhb;
import X.InterfaceC944803fv;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class DitoBaseViewProvider implements InterfaceC944803fv {
    public final Map<String, C1906280zb5> LIZ;

    @Override // X.InterfaceC944803fv
    public final Map<String, C1906280zb5> LIZ() {
        return this.LIZ;
    }

    public DitoBaseViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default_nav_toolbar", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(14), AFLambdaS414S0000000_1.get$arr$(15)));
        linkedHashMap.put("dito_toolbar", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(16), AFLambdaS414S0000000_1.get$arr$(17)));
        linkedHashMap.put("default_status_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(18), AFLambdaS414S0000000_1.get$arr$(19)));
        linkedHashMap.put("default_load_more", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(20), AFLambdaS414S0000000_1.get$arr$(21)));
        linkedHashMap.put("auto_event_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(22), AFLambdaS414S0000000_1.get$arr$(9)));
        linkedHashMap.put("dito_space_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(10), AFLambdaS414S0000000_1.get$arr$(11)));
        linkedHashMap.put("dito_general_placeholder", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(12), AFLambdaS414S0000000_1.get$arr$(13)));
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
