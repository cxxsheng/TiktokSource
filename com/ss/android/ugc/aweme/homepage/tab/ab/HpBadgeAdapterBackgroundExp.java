package com.ss.android.ugc.aweme.homepage.tab.ab;

import X.C2054207uT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("homepage_badge_adapter_background")
/* loaded from: classes45.dex */
public final class HpBadgeAdapterBackgroundExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C2054207uT LIZ = new C2054207uT(false, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(487));

    public static Integer LIZ() {
        C2054207uT c2054207uT = (C2054207uT) LIZIZ.getValue();
        if (c2054207uT != null) {
            return c2054207uT.LIZ();
        }
        return null;
    }

    public static boolean LIZIZ() {
        C2054207uT c2054207uT = (C2054207uT) LIZIZ.getValue();
        if (c2054207uT != null) {
            return c2054207uT.LIZIZ();
        }
        return false;
    }
}
