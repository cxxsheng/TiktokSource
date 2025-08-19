package com.ss.android.ugc.aweme.dsp.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("need_auto_bind_luna_anchor")
/* loaded from: classes11.dex */
public final class PublishLunaAnchorAutoBindSettings {
    public static final PublishLunaAnchorAutoBindSettings INSTANCE = new PublishLunaAnchorAutoBindSettings();

    public final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("need_auto_bind_luna_anchor", true);
    }
}
