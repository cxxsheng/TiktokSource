package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_h265_hw_decoder")
/* loaded from: classes.dex */
public final class EnableHDH265HWDecoder {

    @Group
    public static final boolean DEFAULT = false;
    public static final EnableHDH265HWDecoder INSTANCE = new EnableHDH265HWDecoder();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("enable_h265_hw_decoder", false);
    }
}
