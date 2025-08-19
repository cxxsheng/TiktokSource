package com.ss.android.ugc.aweme.flowfeed.utils;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("flow_feed_hitting_area_setting")
/* loaded from: classes.dex */
public final class s {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("flow_feed_hitting_area_setting", true);
}
