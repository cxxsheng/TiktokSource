package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@ABKey("long_press_play_control_modal_switch")
/* loaded from: classes13.dex */
public final class LongPressPlayControlModalExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(565));

    public static boolean LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
