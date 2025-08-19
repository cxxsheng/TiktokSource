package com.ss.android.ugc.aweme.feed.ui.seekbar.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("seek_bar_clean_mode_state_reset")
/* loaded from: classes45.dex */
public final class SeekBarCleanModeStateResetExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(427));

    public static boolean LIZ() {
        if (!((Boolean) LIZ.getValue()).booleanValue() && !FeedPinchService.INSTANCE.getPinchService().canPinchSlideAndMoveToNext()) {
            return false;
        }
        return true;
    }
}
