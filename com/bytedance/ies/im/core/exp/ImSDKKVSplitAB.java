package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_kv_split")
/* loaded from: classes.dex */
public final class ImSDKKVSplitAB {

    @Group(isDefault = true, value = "线上")
    public static final int DISABLE = 0;

    @Group("数据库拆分")
    public static final int Enable = 1;
    public static final ImSDKKVSplitAB INSTANCE = new ImSDKKVSplitAB();
}
