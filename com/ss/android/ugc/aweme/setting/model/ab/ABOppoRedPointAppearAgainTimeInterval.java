package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("oppo_red_point_appear_again_time_interval")
/* loaded from: classes40.dex */
public interface ABOppoRedPointAppearAgainTimeInterval {

    @Group(isDefault = true, value = "0s")
    public static final int VALUE_0 = 0;

    @Group("消失后不再出现")
    public static final int VALUE_01 = -1;

    @Group("1s")
    public static final int VALUE_1 = 1;

    @Group("2s")
    public static final int VALUE_2 = 2;

    @Group("3s")
    public static final int VALUE_3 = 3;

    @Group("30s")
    public static final int VALUE_30 = 30;

    @Group("60s")
    public static final int VALUE_60 = 60;
}
