package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("min_size_h265_hw_decoder")
/* loaded from: classes.dex */
public final class HDH265HWDecoderMinSide {
    public static final HDH265HWDecoderMinSide INSTANCE = new HDH265HWDecoderMinSide();

    @Group
    public static final int DEFAULT = 1090;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int getHDH265HWDecoderMinSide() {
        return SettingsManager.getInstance().getIntValue("min_size_h265_hw_decoder", 1090);
    }
}
