package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("bind_phone_for_post_im")
/* loaded from: classes.dex */
public interface ABBindPhoneForPostIm {

    @Group(isDefault = true, value = "无限制")
    public static final int VALUE_10 = 10;

    @Group("每次")
    public static final int VALUE_20 = 20;

    @Group("(一次)")
    public static final int VALUE_21 = 21;

    @Group("自见")
    public static final int VALUE_30 = 30;

    @Group("强绑")
    public static final int VALUE_40 = 40;
}
