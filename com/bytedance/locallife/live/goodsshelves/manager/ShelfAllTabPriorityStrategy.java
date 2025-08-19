package com.bytedance.locallife.live.goodsshelves.manager;

import X.C2238771Cd6;
import X.InterfaceC2236371CYe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShelfAllTabPriorityStrategy implements InterfaceC2236371CYe {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(13));

    @Override // X.InterfaceC2236371CYe
    public final int getTabId() {
        String string = ((Keva) this.LIZ.getValue()).getString("live_life_shelf_tab_strategy", ProfileManager.VERSION);
        Intrinsics.checkNotNullExpressionValue(string, "localStorage.getString(S…Y, TAB_ID_ALL.toString())");
        Integer numLIZ = C2238771Cd6.LIZ(string, 1);
        if (numLIZ == null) {
            return 1;
        }
        return numLIZ.intValue();
    }
}
