package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("miniapp_sticky_event")
/* loaded from: classes.dex */
public final class MiniAppStickyEventSettings {

    @Group
    public static final boolean DEFAULT = true;
    public static final MiniAppStickyEventSettings INSTANCE = new MiniAppStickyEventSettings();

    @JvmStatic
    public static final boolean enableStickyEvent() {
        return SettingsManager.getInstance().getBooleanValue("miniapp_sticky_event", true);
    }
}
