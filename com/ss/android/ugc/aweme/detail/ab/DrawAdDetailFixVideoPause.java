package com.ss.android.ugc.aweme.detail.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("draw_ad_try_fix_video_pause")
/* loaded from: classes.dex */
public final class DrawAdDetailFixVideoPause {
    public static final DrawAdDetailFixVideoPause INSTANCE = new DrawAdDetailFixVideoPause();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean get() {
        return SettingsManager.getInstance().getBooleanValue("draw_ad_try_fix_video_pause", true);
    }
}
