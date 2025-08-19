package com.ss.android.ugc.aweme.homepage.tab.data;

import X.C1BQD;
import X.C2208461BOv;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes42.dex */
public final class HomeTabDataConverterForSecBottom extends TabCacheAdapter<Integer> {
    public static final C1BQD Companion = new Object() { // from class: X.1BQD
    };
    public static final Map<String, Integer> secondBottomTabPageConfigMap;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1BQD] */
    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        secondBottomTabPageConfigMap = linkedHashMap;
        linkedHashMap.put("homepage_familiar", 3);
        linkedHashMap.put("homepage_mall", 12);
        linkedHashMap.put("homepage_nearby", 1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.homepage.tab.data.TabCacheAdapter
    public Integer realConvert() {
        int iIntValue;
        String str;
        Integer num;
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        List<String> listLIZJ = C2208461BOv.LIZIZ().LIZJ();
        if (listLIZJ.size() > 1 && (str = listLIZJ.get(1)) != null && (num = secondBottomTabPageConfigMap.get(str)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        return Integer.valueOf(iIntValue);
    }
}
