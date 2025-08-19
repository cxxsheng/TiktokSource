package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_share_panel_nav_add_search_exp")
/* loaded from: classes6.dex */
public final class IMSharePanelAddSearchExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(163));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }
}
