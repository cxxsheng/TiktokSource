package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.GroupCheckUserInfoFallbackConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_sdk_group_check_user_info_fallback")
/* loaded from: classes33.dex */
public final class SdkOptionsGroupCheckUserInfoFallback {
    public static final SdkOptionsGroupCheckUserInfoFallback INSTANCE = new SdkOptionsGroupCheckUserInfoFallback();

    @Group(isDefault = true)
    public static final GroupCheckUserInfoFallbackConfig DEFAULT = new GroupCheckUserInfoFallbackConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(13));

    public final GroupCheckUserInfoFallbackConfig getDEFAULT() {
        return DEFAULT;
    }

    public final GroupCheckUserInfoFallbackConfig getValue() {
        return (GroupCheckUserInfoFallbackConfig) value$delegate.getValue();
    }
}
