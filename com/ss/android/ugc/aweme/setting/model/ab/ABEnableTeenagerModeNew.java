package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("enable_teenager_mode_new")
/* loaded from: classes.dex */
public interface ABEnableTeenagerModeNew {

    @Group("关闭")
    public static final int VALUE_0 = 0;

    @Group(isDefault = true, value = "开启")
    public static final int VALUE_1 = 1;
}
