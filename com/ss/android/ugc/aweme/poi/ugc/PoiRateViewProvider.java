package com.ss.android.ugc.aweme.poi.ugc;

import X.AbstractC10705040m;
import X.C1906280zb5;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;

/* loaded from: classes12.dex */
public final class PoiRateViewProvider extends AbstractC10705040m {
    public final Map<String, C1906280zb5> LIZ;

    @Override // X.InterfaceC944803fv
    public final Map<String, C1906280zb5> LIZ() {
        return this.LIZ;
    }

    public PoiRateViewProvider() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("lynx", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(99), AFLambdaS414S0000000_1.get$arr$(100)));
        linkedHashMap.put("poi_ugc_list_page_empty", new C1906280zb5(AFLambdaS414S0000000_1.get$arr$(101), AFLambdaS414S0000000_1.get$arr$(102)));
        this.LIZ = linkedHashMap;
    }
}
