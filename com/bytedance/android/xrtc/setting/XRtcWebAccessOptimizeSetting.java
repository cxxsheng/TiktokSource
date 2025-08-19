package com.bytedance.android.xrtc.setting;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ConfigKey("voip_web_access_setting")
/* loaded from: classes.dex */
public final class XRtcWebAccessOptimizeSetting {

    @Group(isDefault = true)
    public static final XRtcWebAccessConfig DEFAULT;
    public static final XRtcWebAccessOptimizeSetting INSTANCE = new XRtcWebAccessOptimizeSetting();
    public static final XRtcWebAccessConfig value;

    public final XRtcWebAccessConfig getValue() {
        return value;
    }

    static {
        XRtcWebAccessConfig xRtcWebAccessConfig = new XRtcWebAccessConfig();
        DEFAULT = xRtcWebAccessConfig;
        try {
            Object valueSafely = ConfigCenter.getInstance().getValueSafely("voip_web_access_setting", true, XRtcWebAccessConfig.class, xRtcWebAccessConfig);
            if (valueSafely instanceof XRtcWebAccessConfig) {
                XRtcWebAccessConfig xRtcWebAccessConfig2 = (XRtcWebAccessConfig) valueSafely;
                if (xRtcWebAccessConfig2 != null) {
                    xRtcWebAccessConfig = xRtcWebAccessConfig2;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.xrt.set.XRtcWebAccessOptimizeSetting", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            xRtcWebAccessConfig = DEFAULT;
        }
        value = xRtcWebAccessConfig;
    }
}
