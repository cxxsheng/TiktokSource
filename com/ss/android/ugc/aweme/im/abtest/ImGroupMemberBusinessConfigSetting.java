package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_member_business_config_setting")
/* loaded from: classes29.dex */
public final class ImGroupMemberBusinessConfigSetting {

    @Group(isDefault = true, value = "线上")
    public static final GroupMemberConfigSetting LIZ;
    public static final Lazy LIZIZ;

    static {
        GroupMemberConfigSetting groupMemberConfigSetting = new GroupMemberConfigSetting();
        groupMemberConfigSetting.setRealTimeUpdateUser(1);
        groupMemberConfigSetting.setReturnListOpt(1);
        LIZ = groupMemberConfigSetting;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(244));
    }
}
