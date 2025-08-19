package com.ss.android.ugc.aweme.setting.model.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("bind_fg_guide_text_index")
/* loaded from: classes.dex */
public interface ABBindFgGuideTextIndex {

    @Group("显示第一条文案")
    public static final int VALUE_0 = 0;

    @Group("显示第二条文案")
    public static final int VALUE_1 = 1;

    @Group(isDefault = true, value = "不显示")
    public static final int VALUE_DEFAULT = -1;
}
