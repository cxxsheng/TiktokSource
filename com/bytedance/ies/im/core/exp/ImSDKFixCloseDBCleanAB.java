package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_sdk_close_db_clean")
/* loaded from: classes.dex */
public final class ImSDKFixCloseDBCleanAB {

    @Group(isDefault = false, value = "关闭")
    public static final int DISABLE = 0;

    @Group(isDefault = true, value = "开启")
    public static final int ENABLE = 1;
    public static final ImSDKFixCloseDBCleanAB INSTANCE = new ImSDKFixCloseDBCleanAB();
}
