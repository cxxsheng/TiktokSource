package com.bytedance.android.xr.xrsdkapi.base.setting;

import android.util.Log;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ConfigKey("xrtc_game_entrance_v2")
/* loaded from: classes13.dex */
public final class XrEffectGameEntranceConfig {
    public static final XrEffectGameEntranceConfig INSTANCE = new XrEffectGameEntranceConfig();

    @Group(isDefault = true)
    public static final XrEffectGameEntranceModel DEFAULT = new XrEffectGameEntranceModel(1, 1);

    public final boolean supportEntranceInCall() {
        if (getValue().getEntrance_in_call() == 1) {
            return true;
        }
        return false;
    }

    public final boolean supportEntranceInIm() {
        if (getValue().getEntrance_in_im() == 1) {
            return true;
        }
        return false;
    }

    private final XrEffectGameEntranceModel getValue() {
        try {
            ConfigCenter configCenter = ConfigCenter.getInstance();
            XrEffectGameEntranceModel xrEffectGameEntranceModel = DEFAULT;
            XrEffectGameEntranceModel xrEffectGameEntranceModel2 = (XrEffectGameEntranceModel) configCenter.getValueSafely("xrtc_game_entrance_v2", true, XrEffectGameEntranceModel.class, xrEffectGameEntranceModel);
            if (xrEffectGameEntranceModel2 != null) {
                return xrEffectGameEntranceModel2;
            }
            return xrEffectGameEntranceModel;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.xrs1.ba.set.xre8", "gva", "java/lang/Exception", ProfileManager.VERSION);
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = new StringBuilder("getValue, exception=");
            sb.append(Log.getStackTraceString(e));
            sb.append(", use ");
            XrEffectGameEntranceModel xrEffectGameEntranceModel3 = DEFAULT;
            sb.append(xrEffectGameEntranceModel3);
            xrRtcLogger.LJI("XrEffectGameEntranceConfig", sb.toString());
            return xrEffectGameEntranceModel3;
        }
    }
}
