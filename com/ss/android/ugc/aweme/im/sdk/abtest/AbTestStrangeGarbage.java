package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("im_strange_garbage_list")
/* loaded from: classes29.dex */
public final class AbTestStrangeGarbage {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLED = 0;
    public static final AbTestStrangeGarbage INSTANCE = new AbTestStrangeGarbage();

    @Group("开启")
    public static final int ENABLE = 1;

    public final boolean enable() {
        return true;
    }

    public final int getDISABLED() {
        return DISABLED;
    }

    public final int getENABLE() {
        return ENABLE;
    }
}
