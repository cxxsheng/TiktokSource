package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_split_db_v2")
/* loaded from: classes.dex */
public final class IMSplitMessageDBExperimentV2 {

    @Group(isDefault = true, value = "线上")
    public static final int DISABLE = 0;

    @Group("启用分库分表")
    public static final int ENABLE = 1;
    public static final IMSplitMessageDBExperimentV2 INSTANCE = new IMSplitMessageDBExperimentV2();
}
