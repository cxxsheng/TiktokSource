package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("inspire_tab_dynamic_cover_optimize")
/* loaded from: classes2.dex */
public final class InspireTabDynamicCoverOptimize {

    @Group(isDefault = true, value = "默认，动图，多点播放")
    public static final boolean DEFAULT = false;
    public static final InspireTabDynamicCoverOptimize INSTANCE = new InspireTabDynamicCoverOptimize();

    @Group("优化，视频，单点播放")
    public static final boolean OPT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(542));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
