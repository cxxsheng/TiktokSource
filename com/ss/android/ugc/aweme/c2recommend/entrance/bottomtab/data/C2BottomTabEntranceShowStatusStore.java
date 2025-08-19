package com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public final class C2BottomTabEntranceShowStatusStore {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(134));

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        boolean z = ((Keva) lazy.getValue()).getBoolean("c2_bottom_tab_entrance_show_status", false);
        ((Keva) lazy.getValue()).erase("c2_bottom_tab_entrance_show_status");
        return z;
    }
}
