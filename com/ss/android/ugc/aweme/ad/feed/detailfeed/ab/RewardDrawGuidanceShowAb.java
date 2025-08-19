package com.ss.android.ugc.aweme.ad.feed.detailfeed.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("reward_draw_guidance_show_ab")
/* loaded from: classes.dex */
public final class RewardDrawGuidanceShowAb {
    public static final RewardDrawGuidanceShowAb INSTANCE = new RewardDrawGuidanceShowAb();

    @Group(isDefault = true)
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    public final boolean getValue() {
        return SettingsManager.getInstance().getBooleanValue("reward_draw_guidance_show_ab", true);
    }
}
