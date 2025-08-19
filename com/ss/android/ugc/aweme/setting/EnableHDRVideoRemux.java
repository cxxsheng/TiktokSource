package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("creative_tools_enable_hdr_video_remux")
/* loaded from: classes11.dex */
public final class EnableHDRVideoRemux {

    @Group(isDefault = true, value = "disabled")
    public static final boolean OPTION_FALSE = false;

    @Group("enabled")
    public static final boolean OPTION_TRUE = true;
    public static final EnableHDRVideoRemux INSTANCE = new EnableHDRVideoRemux();
    public static final Lazy isEnabled$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(348));

    @JvmStatic
    public static /* synthetic */ void isEnabled$annotations() {
    }

    @JvmStatic
    public static final boolean getValue() {
        return ABManager.getInstance().getBooleanValue(true, "creative_tools_enable_hdr_video_remux", 31744, false);
    }

    public static final boolean isEnabled() {
        return ((Boolean) isEnabled$delegate.getValue()).booleanValue();
    }
}
