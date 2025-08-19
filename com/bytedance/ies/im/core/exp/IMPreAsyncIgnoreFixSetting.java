package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("p_im_pre_async_ignore_fix_enable")
/* loaded from: classes.dex */
public final class IMPreAsyncIgnoreFixSetting {

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;
    public static final IMPreAsyncIgnoreFixSetting INSTANCE = new IMPreAsyncIgnoreFixSetting();
}
