package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@ABKey("im_share_panel_search_open_keyboard_click_mob")
/* loaded from: classes6.dex */
public final class IMSharePanelSearchOpenKeyboardClickMob {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(164));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
