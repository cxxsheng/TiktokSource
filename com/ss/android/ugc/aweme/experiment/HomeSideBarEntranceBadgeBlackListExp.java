package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

@ABKey("home_sidebar_entrance_badge_black_list")
/* loaded from: classes14.dex */
public final class HomeSideBarEntranceBadgeBlackListExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(214));

    public static boolean LIZ(String tabId) {
        List list;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, "homepage_home")) {
            return false;
        }
        Lazy lazy = LIZ;
        if (lazy.getValue() == null || (list = (List) lazy.getValue()) == null || !list.contains(tabId)) {
            return false;
        }
        return true;
    }
}
