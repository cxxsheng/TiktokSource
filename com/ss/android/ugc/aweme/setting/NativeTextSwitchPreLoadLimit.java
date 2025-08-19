package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("native_text_switch_pre_load_limit")
/* loaded from: classes.dex */
public final class NativeTextSwitchPreLoadLimit {
    public static final NativeTextSwitchPreLoadLimit INSTANCE = new NativeTextSwitchPreLoadLimit();

    @Group(isDefault = true, value = "默认")
    public static final int limit = -1;

    @JvmStatic
    public static final int limit() {
        return ABManager.getInstance().getIntValue(true, "native_text_switch_pre_load_limit", 31744, -1);
    }
}
