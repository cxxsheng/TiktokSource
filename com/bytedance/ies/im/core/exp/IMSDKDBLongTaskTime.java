package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_sdk_db_long_task_time")
/* loaded from: classes.dex */
public final class IMSDKDBLongTaskTime {
    public static final IMSDKDBLongTaskTime INSTANCE = new IMSDKDBLongTaskTime();

    @Group(isDefault = true, value = "默认")
    public static final long DEFAULT = 2000;

    public final long getDEFAULT() {
        return DEFAULT;
    }
}
