package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_ep_remove_device_info")
/* loaded from: classes33.dex */
public final class EpRemoveDeviceInfo {

    @Group(isDefault = true, value = "Not_Remove")
    public static final boolean DISABLE = false;

    @Group("Remove")
    public static final boolean ENABLED = true;
    public static final EpRemoveDeviceInfo INSTANCE = new EpRemoveDeviceInfo();

    @JvmStatic
    public static final boolean isEnabled() {
        return ABManager.getInstance().getBooleanValue(true, "enable_ep_remove_device_info", 31744, false);
    }
}
