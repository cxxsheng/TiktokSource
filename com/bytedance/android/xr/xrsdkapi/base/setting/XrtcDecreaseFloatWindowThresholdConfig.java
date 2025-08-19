package com.bytedance.android.xr.xrsdkapi.base.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ConfigKey("xrtc_decrease_float_window_threshold")
/* loaded from: classes.dex */
public final class XrtcDecreaseFloatWindowThresholdConfig {

    @Group(isDefault = true)
    public static final int DEFAULT = 0;
    public static final XrtcDecreaseFloatWindowThresholdConfig INSTANCE = new XrtcDecreaseFloatWindowThresholdConfig();

    public final int getThreshold() {
        try {
            return ConfigCenter.getInstance().getIntValue("xrtc_decrease_float_window_threshold", 0, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs1.ba.set.xrt18", "gthr1", "java/lang/Exception", ProfileManager.VERSION);
            return DEFAULT;
        }
    }
}
