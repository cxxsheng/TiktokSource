package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("search_pad_column_num")
/* loaded from: classes45.dex */
public final class SearchPadAutoColumnNumExp {

    @Group(isDefault = true, value = "默认无配置")
    public static final Map<Integer, Integer> LIZ;
    public static final Lazy LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(320, 2);
        linkedHashMap.put(375, 2);
        linkedHashMap.put(480, 2);
        linkedHashMap.put(600, 3);
        linkedHashMap.put(704, 3);
        linkedHashMap.put(800, 3);
        linkedHashMap.put(960, 4);
        linkedHashMap.put(1024, 4);
        linkedHashMap.put(1366, 5);
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(862));
    }

    public static int LIZ(int i) {
        Integer num;
        Map map = (Map) LIZIZ.getValue();
        if (map != null && (num = (Integer) map.get(Integer.valueOf(i))) != null) {
            return num.intValue();
        }
        return 2;
    }
}
