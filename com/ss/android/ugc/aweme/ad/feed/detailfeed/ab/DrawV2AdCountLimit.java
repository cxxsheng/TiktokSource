package com.ss.android.ugc.aweme.ad.feed.detailfeed.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("draw_reward_ad_count_limit")
/* loaded from: classes.dex */
public final class DrawV2AdCountLimit {
    public static final DrawV2AdCountLimit INSTANCE = new DrawV2AdCountLimit();

    @Group(isDefault = true)
    public static final int DEFAULT = 20;

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final int get() {
        return SettingsManager.getInstance().getIntValue("draw_reward_ad_count_limit", 20);
    }
}
