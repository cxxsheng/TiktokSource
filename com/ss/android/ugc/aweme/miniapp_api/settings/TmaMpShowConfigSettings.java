package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("tma_mpshow_config")
/* loaded from: classes.dex */
public final class TmaMpShowConfigSettings {

    @Group
    public static final boolean DEFAULT = false;
    public static final TmaMpShowConfigSettings INSTANCE = new TmaMpShowConfigSettings();

    @JvmStatic
    public static final boolean canReportMpShow() {
        return SettingsManager.getInstance().getBooleanValue("tma_mpshow_config", false);
    }
}
