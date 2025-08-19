package com.bytedance.ies.ugc.aweme.dito.core.adapter;

import X.AbstractC1910230zhS;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS450S0000000_37;

/* loaded from: classes32.dex */
public final class DitoViewHolderFactory {
    public final Map<String, Pair<Integer, Function2<ViewGroup, DitoViewModel, AbstractC1910230zhS>>> LIZ;
    public final Map<Integer, String> LIZIZ;
    public final Map<String, Integer> LIZJ;
    public int LIZLLL;

    public DitoViewHolderFactory() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("default", new Pair(0, AFLambdaS450S0000000_37.get$arr$(1)));
        linkedHashMap.put("list", new Pair(1073741824, AFLambdaS450S0000000_37.get$arr$(2)));
        this.LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(((Pair) entry.getValue()).getFirst(), entry.getKey());
        }
        this.LIZIZ = linkedHashMap2;
        this.LIZJ = new LinkedHashMap();
    }
}
