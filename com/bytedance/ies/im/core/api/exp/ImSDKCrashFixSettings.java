package com.bytedance.ies.im.core.api.exp;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_crash_fix_config")
/* loaded from: classes.dex */
public final class ImSDKCrashFixSettings {

    @Group(isDefault = true, value = "预期要修复")
    public static final int ENABLE = 1;
    public static final ImSDKCrashFixSettings INSTANCE = new ImSDKCrashFixSettings();

    public final boolean enable() {
        if (ABManager.getInstance().getIntValue(true, "im_sdk_crash_fix_config", 31744, 1) > 0) {
            return true;
        }
        return false;
    }
}
