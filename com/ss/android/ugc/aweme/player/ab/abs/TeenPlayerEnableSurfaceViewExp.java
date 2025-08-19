package com.ss.android.ugc.aweme.player.ab.abs;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("teen_player_enable_surfaceview")
/* loaded from: classes.dex */
public final class TeenPlayerEnableSurfaceViewExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TeenPlayerEnableSurfaceViewExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.player.ab.abs.TeenPlayerEnableSurfaceViewExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "teen_player_enable_surfaceview", 31744, 0));
        }
    });

    public static boolean LIZ() {
        Lazy lazy = LIZ;
        if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
            return true;
        }
        return false;
    }
}
