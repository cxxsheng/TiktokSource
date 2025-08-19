package com.bytedance.locallife.live.goodsshelves.manager;

import X.C2238771Cd6;
import X.InterfaceC2236371CYe;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShelfGuessLikeTabPriorityStrategy implements InterfaceC2236371CYe {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(17));

    @Override // X.InterfaceC2236371CYe
    public final int getTabId() {
        String string = ((Keva) this.LIZ.getValue()).getString("live_life_shelf_tab_strategy", "5");
        Intrinsics.checkNotNullExpressionValue(string, "localStorage.getString(S…ID_GUESS_LIKE.toString())");
        Integer numLIZ = C2238771Cd6.LIZ(string, 5);
        if (numLIZ == null) {
            return 5;
        }
        return numLIZ.intValue();
    }
}
