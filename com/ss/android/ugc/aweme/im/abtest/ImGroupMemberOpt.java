package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.GroupMemberConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("im_group_member_opt")
/* loaded from: classes17.dex */
public final class ImGroupMemberOpt {
    public static final ImGroupMemberOpt INSTANCE = new ImGroupMemberOpt();

    @Group(isDefault = true, value = "默认")
    public static final GroupMemberConfig config = new GroupMemberConfig(2, LivePhotoEditExperiments.DEFAULT, 100, 50, 10);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(659));

    public final GroupMemberConfig getValue() {
        return (GroupMemberConfig) value$delegate.getValue();
    }

    public final boolean isEnable() {
        if (getValue().LIZ() != 0) {
            return true;
        }
        return false;
    }

    public final boolean useLIRSCache() {
        if (getValue().LIZ() == 1) {
            return true;
        }
        return false;
    }
}
