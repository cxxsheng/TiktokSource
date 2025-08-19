package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.GroupMemberVersionConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_member_version_setting")
/* loaded from: classes29.dex */
public final class ImGroupMemberVersionSetting {
    public static final ImGroupMemberVersionSetting INSTANCE = new ImGroupMemberVersionSetting();

    @Group(isDefault = true, value = "默认")
    public static final GroupMemberVersionConfig DEFAULT = new GroupMemberVersionConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(469));

    public final GroupMemberVersionConfig getValue() {
        return (GroupMemberVersionConfig) value$delegate.getValue();
    }
}
