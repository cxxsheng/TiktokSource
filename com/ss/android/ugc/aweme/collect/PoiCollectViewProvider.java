package com.ss.android.ugc.aweme.collect;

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
public final class PoiCollectViewProvider implements InterfaceC944803fv {
    public final Map<String, C1906280zb5> LIZ;

    @Override // X.InterfaceC944803fv
    public final Map<String, C1906280zb5> LIZ() {
        return this.LIZ;
    }

    public PoiCollectViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("collect_filter", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(44), AFLambdaS414S0000000_1.get$arr$(54)));
        linkedHashMap.put("collect_card_normal", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(55), AFLambdaS414S0000000_1.get$arr$(56)));
        linkedHashMap.put("collect_card_new", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(57), AFLambdaS414S0000000_1.get$arr$(58)));
        linkedHashMap.put("collect_card_groupon_v2", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(59), AFLambdaS414S0000000_1.get$arr$(60)));
        linkedHashMap.put("collect_card_groupon", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(61), AFLambdaS414S0000000_1.get$arr$(34)));
        linkedHashMap.put("collect_card_list_video", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(35), AFLambdaS414S0000000_1.get$arr$(36)));
        linkedHashMap.put("collect_card_poi_list", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(37), AFLambdaS414S0000000_1.get$arr$(38)));
        linkedHashMap.put("collect_label_layout", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(39), AFLambdaS414S0000000_1.get$arr$(40)));
        linkedHashMap.put("poi_detail_feeds_status_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(41), AFLambdaS414S0000000_1.get$arr$(42)));
        linkedHashMap.put("poi_collect_personal_enter_view", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(43), AFLambdaS414S0000000_1.get$arr$(45)));
        linkedHashMap.put("poi_collect_empty_collection", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(46), AFLambdaS414S0000000_1.get$arr$(47)));
        linkedHashMap.put("collect_top_bg", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(48), AFLambdaS414S0000000_1.get$arr$(49)));
        linkedHashMap.put("dito_strip", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(50), AFLambdaS414S0000000_1.get$arr$(51)));
        linkedHashMap.put("dito_awe_empty_placeholder", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(52), AFLambdaS414S0000000_1.get$arr$(53)));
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
