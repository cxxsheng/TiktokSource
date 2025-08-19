package com.bytedance.android.livesdk.slideuptip;

import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class LiveSlideUpTipsGuideUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(305));

    @JvmStatic
    public static final boolean LIZ(String str) {
        Map map;
        if (str != null && str.length() > 0 && (map = (Map) LIZ.getValue()) != null && map.containsKey(str)) {
            return true;
        }
        return false;
    }
}
