package com.ss.android.ugc.aweme.dsp.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("publish_post_back_anchor_can_modify")
/* loaded from: classes11.dex */
public final class PublishModifyAnchorSettings {
    public static final PublishModifyAnchorSettings INSTANCE = new PublishModifyAnchorSettings();

    public final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("publish_post_back_anchor_can_modify", true);
    }
}
