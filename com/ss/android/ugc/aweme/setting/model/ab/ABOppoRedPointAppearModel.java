package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("oppo_red_point_appear_model")
/* loaded from: classes.dex */
public interface ABOppoRedPointAppearModel {

    @Group(isDefault = true, value = "不出红点")
    public static final int VALUE_0 = 0;

    @Group("出B组红点")
    public static final int VALUE_1 = 1;

    @Group("出C组红点")
    public static final int VALUE_2 = 2;

    @Group("出随机红点")
    public static final int VALUE_3 = 3;
}
