package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_member_tag_setting")
/* loaded from: classes29.dex */
public final class ImGroupMemberTagSetting {

    @Group(isDefault = true, value = "默认")
    public static final GroupMemberTagConfig LIZ = new GroupMemberTagConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(468));

    public static GroupMemberTagConfig LIZ() {
        return (GroupMemberTagConfig) LIZIZ.getValue();
    }
}
