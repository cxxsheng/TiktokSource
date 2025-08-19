package com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

/* loaded from: classes54.dex */
public final class NearbyTabPopupMenuBubbleManager {
    public boolean LIZ;

    public final void LIZIZ() {
        if (this.LIZ) {
            return;
        }
        this.LIZ = !LIZ(AFLambdaS304S0000000_8.get$arr$(128));
    }

    public static boolean LIZ(Function0 function0) {
        Keva repo = Keva.getRepo("nearby_tab_bubble");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bubble_for_tab_menu_frequency_");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (repo.getLong(StringBuilderCache.release(sb), 0L) == 0) {
            if (function0 != null) {
                function0.invoke();
                return true;
            }
            return true;
        }
        return false;
    }
}
