package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("high_fps_lower_limit_h265_hw_decoder")
/* loaded from: classes.dex */
public final class HDH265HWDecoderHighFpsLowerLimit {
    public static final HDH265HWDecoderHighFpsLowerLimit INSTANCE = new HDH265HWDecoderHighFpsLowerLimit();

    @Group
    public static final int DEFAULT = 40;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getHDH265HWDecoderHighFpsLowerLimit() {
        return SettingsManager.getInstance().getIntValue("high_fps_lower_limit_h265_hw_decoder", 40);
    }
}
