package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("main_page_scroll_enable_logger")
/* loaded from: classes40.dex */
public final class MainPageScrollEnableLoggerSetting {

    @Group("Enable")
    public static final boolean ENABLE = false;
    public static final MainPageScrollEnableLoggerSetting INSTANCE = new MainPageScrollEnableLoggerSetting();
    public static final boolean enabled = SettingsManager.getInstance().getBooleanValue("main_page_scroll_enable_logger", false);
}
