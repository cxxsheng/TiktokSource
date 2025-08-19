package com.ss.android.ugc.aweme.ad.feed.detailfeed.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("reward_draw_v2_fullscreen_mode")
/* loaded from: classes37.dex */
public final class DrawV2FullscreenAb {

    @Group(isDefault = true)
    public static final boolean DEFAULT = false;
    public static final DrawV2FullscreenAb INSTANCE = new DrawV2FullscreenAb();

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean get() {
        return SettingsManager.getInstance().getBooleanValue("reward_draw_v2_fullscreen_mode", false);
    }
}
