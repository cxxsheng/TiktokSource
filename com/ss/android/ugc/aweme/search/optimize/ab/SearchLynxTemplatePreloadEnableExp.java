package com.ss.android.ugc.aweme.search.optimize.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@ABKey("search_lynx_template_preload_scene")
/* loaded from: classes15.dex */
public final class SearchLynxTemplatePreloadEnableExp {

    @Group(isDefault = true, value = "不启用")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(534));

    public static boolean LIZ(String str) {
        List list;
        if (str == null) {
            return false;
        }
        Lazy lazy = LIZIZ;
        if (lazy.getValue() == null || (list = (List) lazy.getValue()) == null) {
            return false;
        }
        return list.contains(str);
    }
}
