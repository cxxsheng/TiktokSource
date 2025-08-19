package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("home_sidebar_sync_frame_state_opt")
/* loaded from: classes14.dex */
public final class HomeSideBarFrameSyncOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(640));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
