package com.ss.android.ugc.aweme.rewarded_ad.draw.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("draw_v2_enable_high_volume")
/* loaded from: classes.dex */
public final class DrawV2EnableHighVolume {
    public static final DrawV2EnableHighVolume INSTANCE = new DrawV2EnableHighVolume();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getValue() {
        return SettingsManager.getInstance().getBooleanValue("draw_v2_enable_high_volume", true);
    }
}
