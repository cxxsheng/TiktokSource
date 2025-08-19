package com.bytedance.android.shopping.new_cart.utils;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CartSettingUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(450));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(451));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(449));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(452));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(448));

    public static boolean LIZIZ() {
        return ((Boolean) LJ.getValue()).booleanValue();
    }

    public static void LIZ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (ECSettingKeys.INSTANCE.getYATA_CART_INVALID_RECOMMEND_ENABLE()) {
            action.invoke();
        }
    }
}
