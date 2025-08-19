package com.ss.android.ugc.aweme.sidebar.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("side_bar_banner_lynx_container_restart_auto_play_internal")
/* loaded from: classes14.dex */
public final class SideBarBannerRestartAutoPlayInternal {
    public static final Lazy LIZ;
    public static final int LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(646));
        LIZ = lazy;
        int iIntValue = ((Number) lazy.getValue()).intValue();
        int iIntValue2 = SideBarBannerAutoPlayInternal.LIZIZ;
        if (iIntValue >= iIntValue2) {
            iIntValue2 = ((Number) lazy.getValue()).intValue();
        }
        LIZIZ = iIntValue2;
    }
}
