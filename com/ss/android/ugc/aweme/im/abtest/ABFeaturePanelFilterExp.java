package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_feature_panel_filter_config")
/* loaded from: classes17.dex */
public final class ABFeaturePanelFilterExp {

    @Group(isDefault = true, value = "roleId过滤名单")
    public static final long[] LIZ = {11, 28, 27, 42, 1001, 1002, 1003, 1004, 1005, 1006, 12, 13, 16, 17, 20, 21, 22, 25, 43, 50, 51, ImSdkSlowDbOpCostLimitSettings.DEFAULT, 54, 41, 44, 34, 33, 32, 29, 5, 6, 9, 15, 14, 18};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(650));

    public static boolean LIZ(List list) {
        if (LIZIZ.getValue() != null && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                long[] jArr = (long[]) LIZIZ.getValue();
                if (jArr != null && ArraysKt___ArraysKt.contains(jArr, jLongValue)) {
                    return true;
                }
            }
        }
        return false;
    }
}
