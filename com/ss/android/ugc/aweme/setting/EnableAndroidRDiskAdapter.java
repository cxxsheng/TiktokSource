package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("enable_android_r_disk_adapter")
/* loaded from: classes5.dex */
public final class EnableAndroidRDiskAdapter {

    @Group("Disable")
    public static final boolean FALSE = false;
    public static final EnableAndroidRDiskAdapter INSTANCE = new EnableAndroidRDiskAdapter();

    @Group(isDefault = true, value = "Enable")
    public static final boolean TRUE = true;

    @JvmStatic
    public static final boolean getValue() {
        return ABManager.getInstance().getBooleanValue(true, "enable_android_r_disk_adapter", 31744, true);
    }
}
