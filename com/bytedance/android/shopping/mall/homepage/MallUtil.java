package com.bytedance.android.shopping.mall.homepage;

import X.C584970MqC;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(275));

    public static Map LIZ(ECLynxCard lynxCard, Map map) {
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        HashMap map2 = new HashMap();
        map2.put("ec.lynxCardSetData", new C584970MqC(lynxCard));
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        return map2;
    }
}
