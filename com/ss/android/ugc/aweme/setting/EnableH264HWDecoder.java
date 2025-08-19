package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_h264_hw_decoder")
/* loaded from: classes.dex */
public final class EnableH264HWDecoder {

    @Group
    public static final boolean DEFAULT = false;
    public static final EnableH264HWDecoder INSTANCE = new EnableH264HWDecoder();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("enable_h264_hw_decoder", false);
    }
}
