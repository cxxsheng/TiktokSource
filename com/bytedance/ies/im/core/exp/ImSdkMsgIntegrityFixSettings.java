package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_sdk_msg_integrity_fix")
/* loaded from: classes.dex */
public final class ImSdkMsgIntegrityFixSettings {

    @Group(isDefault = true, value = "默认关闭")
    public static final boolean DEFAULT = false;
    public static final ImSdkMsgIntegrityFixSettings INSTANCE = new ImSdkMsgIntegrityFixSettings();
}
