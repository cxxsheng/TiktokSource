package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_sdk_db_task_sample_rate")
/* loaded from: classes.dex */
public final class IMSDKDBTaskSampleRate {
    public static final IMSDKDBTaskSampleRate INSTANCE = new IMSDKDBTaskSampleRate();

    @Group(isDefault = true, value = "默认")
    public static final float DEFAULT = 0.001f;

    public final float getDEFAULT() {
        return DEFAULT;
    }
}
