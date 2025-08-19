package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("setting_hide_teen_report")
/* loaded from: classes5.dex */
public final class HideTeenReportSetting {

    @Group("Enable")
    public static final boolean ENABLE = true;
    public static final HideTeenReportSetting INSTANCE = new HideTeenReportSetting();
    public static final boolean isHide = SettingsManager.getInstance().getBooleanValue("setting_hide_teen_report", true);
}
