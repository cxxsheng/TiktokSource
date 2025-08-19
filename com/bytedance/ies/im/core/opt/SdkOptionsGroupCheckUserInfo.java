package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.GroupErrorProcessConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_sdk_group_check_user_info")
/* loaded from: classes37.dex */
public final class SdkOptionsGroupCheckUserInfo {
    public static final SdkOptionsGroupCheckUserInfo INSTANCE = new SdkOptionsGroupCheckUserInfo();

    @Group(isDefault = true)
    public static final GroupErrorProcessConfig DEFAULT = new GroupErrorProcessConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(53));

    public final GroupErrorProcessConfig getDEFAULT() {
        return DEFAULT;
    }

    public final GroupErrorProcessConfig getValue() {
        return (GroupErrorProcessConfig) value$delegate.getValue();
    }
}
