package com.ss.android.ugc.aweme.homepage.experiment;

import X.C1112070ew6;
import X.C1BS7;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hp_left_slide_to_user_page_config")
/* loaded from: classes42.dex */
public final class HomeLeftSlideExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(313));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(314));

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    @JvmStatic
    public static final int LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C1112070ew6 c1112070ew6 = (C1112070ew6) LIZ.getValue();
        if (c1112070ew6 != null) {
            return C1BS7.LIZ.LIZ(tabId, c1112070ew6);
        }
        return 0;
    }
}
