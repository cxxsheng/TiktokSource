package com.ss.android.ugc.aweme.search.optimize.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_lynx_env_reuse_enable")
/* loaded from: classes15.dex */
public final class SearchLynxEnvReuseExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(533));

    public static boolean LIZ(String str) {
        List list;
        if (!((Boolean) LIZ.getValue()).booleanValue() || str == null) {
            return false;
        }
        Lazy lazy = SearchTemplateBundleSceneExp.LIZIZ;
        if (lazy.getValue() == null || (list = (List) lazy.getValue()) == null) {
            return false;
        }
        return list.contains(str);
    }
}
