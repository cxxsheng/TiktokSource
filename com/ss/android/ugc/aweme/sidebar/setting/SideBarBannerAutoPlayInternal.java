package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("side_bar_banner_lynx_container_auto_play_internal")
/* loaded from: classes14.dex */
public final class SideBarBannerAutoPlayInternal {
    public static final Lazy LIZ;
    public static final int LIZIZ;

    static {
        int iIntValue;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(645));
        LIZ = lazy;
        if (((Number) lazy.getValue()).intValue() <= 0) {
            iIntValue = 3;
        } else {
            iIntValue = ((Number) lazy.getValue()).intValue();
        }
        LIZIZ = iIntValue;
    }
}
