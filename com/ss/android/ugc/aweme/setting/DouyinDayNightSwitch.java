package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("douyin_day_night_mode")
/* loaded from: classes14.dex */
public final class DouyinDayNightSwitch {

    @Group(isDefault = true, value = "深色模式")
    public static final int NIGHT_MODE = 0;
    public static final DouyinDayNightSwitch INSTANCE = new DouyinDayNightSwitch();

    @Group("浅色模式")
    public static final int DAY_MODE = 1;

    public final int getDAY_MODE() {
        return DAY_MODE;
    }

    public final int getNIGHT_MODE() {
        return NIGHT_MODE;
    }

    public final int getDayNightMode() {
        return ABManager.getInstance().getIntValue(true, "douyin_day_night_mode", 31744, 0);
    }
}
