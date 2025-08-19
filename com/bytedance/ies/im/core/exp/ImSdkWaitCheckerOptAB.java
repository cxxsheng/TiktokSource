package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("imsdk_wait_checker_opt")
/* loaded from: classes.dex */
public final class ImSdkWaitCheckerOptAB {

    @Group(isDefault = true, value = "线上")
    public static final boolean DISABLE = false;

    @Group("waitchecker重构优化")
    public static final boolean ENABLE = true;
    public static final ImSdkWaitCheckerOptAB INSTANCE = new ImSdkWaitCheckerOptAB();
}
