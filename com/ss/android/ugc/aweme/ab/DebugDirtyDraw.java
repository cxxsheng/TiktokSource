package com.ss.android.ugc.aweme.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("debug_dirty_draw")
/* loaded from: classes13.dex */
public final class DebugDirtyDraw {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(168));

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeInt("debug_dirty_draw", ABManager.getInstance().getIntValue(true, "debug_dirty_draw", 31744, 0));
    }
}
