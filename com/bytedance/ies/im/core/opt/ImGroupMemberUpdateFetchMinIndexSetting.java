package com.bytedance.ies.im.core.opt;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.GroupMemberUpdateFetchMinIndexConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_group_member_update_fetch_min_index_setting")
/* loaded from: classes37.dex */
public final class ImGroupMemberUpdateFetchMinIndexSetting {
    public static final ImGroupMemberUpdateFetchMinIndexSetting INSTANCE = new ImGroupMemberUpdateFetchMinIndexSetting();

    @Group(isDefault = true, value = "默认")
    public static final GroupMemberUpdateFetchMinIndexConfig DEFAULT = new GroupMemberUpdateFetchMinIndexConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(50));

    public final GroupMemberUpdateFetchMinIndexConfig getValue() {
        return (GroupMemberUpdateFetchMinIndexConfig) value$delegate.getValue();
    }
}
