package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("im_group_upgrade_setting")
/* loaded from: classes54.dex */
public final class ImGroupUpgradeSetting {

    @Group(isDefault = true)
    public static final GroupUpgradeConfig LIZ;
    public static final Lazy LIZIZ;

    static {
        GroupUpgradeConfig groupUpgradeConfig = new GroupUpgradeConfig();
        groupUpgradeConfig.setManagePageItem(1);
        groupUpgradeConfig.setUpgradePage(1);
        groupUpgradeConfig.setUpgradeLevels(1);
        LIZ = groupUpgradeConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(195));
    }
}
