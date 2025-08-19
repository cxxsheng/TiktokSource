package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("ecom_shop_optimize_config")
/* loaded from: classes13.dex */
public final class EcomShopPageOptimizeExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final ShopOptimizeConfig LIZ = new ShopOptimizeConfig(false, new ArrayList(), true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(445));

    @JvmStatic
    public static final boolean LIZ(int i) {
        List<Integer> parallelRenderCardBlacklist = ((ShopOptimizeConfig) LIZIZ.getValue()).getParallelRenderCardBlacklist();
        if (parallelRenderCardBlacklist != null) {
            Iterator<T> it = parallelRenderCardBlacklist.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() == i) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }
}
