package com.ss.android.ugc.aweme.miniapp_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("bdp_recently_use_miniapp_change_animation")
/* loaded from: classes14.dex */
public final class BdpRecentlyUseMiniAppChangeAnimation {

    @Group(isDefault = true, value = "线上")
    public static final boolean DEFAULT = false;

    @Group("屏蔽交换动画")
    public static final boolean ENABLE = true;
    public static final BdpRecentlyUseMiniAppChangeAnimation INSTANCE = new BdpRecentlyUseMiniAppChangeAnimation();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(486));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }
}
