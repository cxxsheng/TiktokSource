package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_db_read_task_opt")
/* loaded from: classes.dex */
public final class IMSDKDBReadTaskExperiment {

    @Group("关闭")
    public static final boolean Disable = false;
    public static final IMSDKDBReadTaskExperiment INSTANCE = new IMSDKDBReadTaskExperiment();

    @Group(isDefault = true, value = "开启")
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getDisable() {
        return Disable;
    }
}
