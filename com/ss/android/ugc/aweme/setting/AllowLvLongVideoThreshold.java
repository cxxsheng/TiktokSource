package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("allow_lv_long_video_threshold")
/* loaded from: classes.dex */
public final class AllowLvLongVideoThreshold {
    public static final AllowLvLongVideoThreshold INSTANCE = new AllowLvLongVideoThreshold();

    @Group("")
    public static final int THRESHOLD = 0;

    private final long clientThreshold() {
        return 900000L;
    }

    public final int getTHRESHOLD() {
        return THRESHOLD;
    }

    private final long serverThreshold() {
        return SettingsManager.getInstance().getIntValue("allow_lv_long_video_threshold", 0);
    }

    public final long videoThreshold() {
        return Math.min(serverThreshold(), clientThreshold());
    }
}
