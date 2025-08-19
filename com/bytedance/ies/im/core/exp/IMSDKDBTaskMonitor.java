package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_sdk_db_task_monitor")
/* loaded from: classes.dex */
public final class IMSDKDBTaskMonitor {

    @Group(isDefault = true, value = "默认")
    public static final boolean DEFAULT = false;
    public static final IMSDKDBTaskMonitor INSTANCE = new IMSDKDBTaskMonitor();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }
}
