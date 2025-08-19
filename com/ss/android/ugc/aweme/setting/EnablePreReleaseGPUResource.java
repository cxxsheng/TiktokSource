package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("pre_release_gpu_resource")
/* loaded from: classes9.dex */
public final class EnablePreReleaseGPUResource {
    public static final EnablePreReleaseGPUResource INSTANCE = new EnablePreReleaseGPUResource();

    @Group
    public static final boolean VALUE = false;

    public final boolean getVALUE() {
        return VALUE;
    }

    @JvmStatic
    public static final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("pre_release_gpu_resource", false);
    }
}
