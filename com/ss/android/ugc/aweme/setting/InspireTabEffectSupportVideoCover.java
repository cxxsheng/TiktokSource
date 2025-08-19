package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@ABKey("inspire_tab_effect_support_video_cover")
/* loaded from: classes30.dex */
public final class InspireTabEffectSupportVideoCover {

    @Group(isDefault = true, value = "默认，线上")
    public static final boolean DEFAULT = false;
    public static final InspireTabEffectSupportVideoCover INSTANCE = new InspireTabEffectSupportVideoCover();

    @Group("支持视频播放")
    public static final boolean OPT = true;
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(242));

    public final boolean getValue() {
        return ((Boolean) value$delegate.getValue()).booleanValue();
    }
}
