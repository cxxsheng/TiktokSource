package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("tt_regions")
/* loaded from: classes.dex */
public final class TikTokRegionList {
    public static final TikTokRegionList INSTANCE = new TikTokRegionList();

    @Group("")
    public static final String ttRegions = "";

    public final String getTtRegions() {
        return ttRegions;
    }
}
