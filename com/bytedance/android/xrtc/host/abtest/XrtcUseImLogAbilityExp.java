package com.bytedance.android.xrtc.host.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@ABKey("xrtc_use_im_log_ability_exp")
/* loaded from: classes31.dex */
public final class XrtcUseImLogAbilityExp {

    @Group(isDefault = true, value = "线上")
    public static final boolean DEFAULT = false;
    public static final XrtcUseImLogAbilityExp INSTANCE = new XrtcUseImLogAbilityExp();

    @Group("音视频日志使用IM日志能力")
    public static final boolean EXP = true;
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(215));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}
