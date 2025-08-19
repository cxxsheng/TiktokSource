package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("same_city_toast_show_times")
/* loaded from: classes.dex */
public final class SameCityShowTimesSetting {

    @Group("展示次数")
    public static final int ENABLE = 3;
    public static final SameCityShowTimesSetting INSTANCE = new SameCityShowTimesSetting();
    public static final int getToastMaxShowTimes = SettingsManager.getInstance().getIntValue("same_city_toast_show_times", 3);
}
