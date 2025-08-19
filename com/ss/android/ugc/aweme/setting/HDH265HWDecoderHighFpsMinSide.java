package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("high_fps_min_side_h265_hw_decoder")
/* loaded from: classes.dex */
public final class HDH265HWDecoderHighFpsMinSide {
    public static final HDH265HWDecoderHighFpsMinSide INSTANCE = new HDH265HWDecoderHighFpsMinSide();

    @Group
    public static final int DEFAULT = 1070;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getHDH265HWDecoderHighFpsMinSide() {
        return SettingsManager.getInstance().getIntValue("high_fps_min_side_h265_hw_decoder", 1070);
    }
}
