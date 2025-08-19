package com.ss.android.ugc.aweme.feed.alien_card.template.ab;

import X.C1676870td4;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_card_template_component_load_opt")
/* loaded from: classes28.dex */
public final class AlienCardComponentLoadOptimize {

    @Group(isDefault = true, value = "默认配置")
    public static final C1676870td4 LIZ = new C1676870td4(false, null, 5000, 500);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(231));

    public static boolean LIZ(String str) {
        if (((C1676870td4) LIZIZ.getValue()).LIZIZ() && Intrinsics.areEqual(str, "homepage_hot")) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str, String businessId) {
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (!LIZ(str) || ((listLIZ = ((C1676870td4) LIZIZ.getValue()).LIZ()) != null && listLIZ.contains(businessId))) {
            return false;
        }
        return true;
    }
}
