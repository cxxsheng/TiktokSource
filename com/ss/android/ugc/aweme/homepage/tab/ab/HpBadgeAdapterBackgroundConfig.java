package com.ss.android.ugc.aweme.homepage.tab.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@ABKey("homepage_badge_adapter_background_tab_list")
/* loaded from: classes12.dex */
public final class HpBadgeAdapterBackgroundConfig {

    @Group(isDefault = true, value = "默认配置")
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(556));

    public static boolean LIZ(String str) {
        List list;
        if (str != null && str.length() != 0 && HpBadgeAdapterBackgroundExp.LIZIZ() && (list = (List) LIZIZ.getValue()) != null && list.contains(str)) {
            return true;
        }
        return false;
    }
}
