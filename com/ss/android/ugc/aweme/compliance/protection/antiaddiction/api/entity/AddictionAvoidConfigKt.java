package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity;

import X.C1317650kHg;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes13.dex */
public final class AddictionAvoidConfigKt {
    public static final C1317650kHg LIZ = new C1317650kHg(2, 20, 2, 20, 15, 1, 5, 1, 5, 5, 2, 20);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(137));

    public static final Map<String, Integer> LIZ(List<String> list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            map.put(obj, Integer.valueOf(i));
            i = i2;
        }
        return map;
    }
}
