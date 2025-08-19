package com.ss.android.ugc.aweme.enterprise.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("join_enterprise_params")
/* loaded from: classes.dex */
public final class JoinEnterpriseParamsSetting {

    @Group(isDefault = true, value = "默认配置，全部打开")
    public static final int[] LIZ = {1, 3, 4, 5, 6};
}
