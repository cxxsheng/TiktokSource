package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_sdk_init_auto_retry")
/* loaded from: classes.dex */
public final class ImSdkInitAutoRetrySettings {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final ImSdkInitAutoRetrySettings INSTANCE = new ImSdkInitAutoRetrySettings();
}
