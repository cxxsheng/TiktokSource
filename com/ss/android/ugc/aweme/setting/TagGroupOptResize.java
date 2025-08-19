package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("tag_opt_resize")
/* loaded from: classes.dex */
public final class TagGroupOptResize {
    public static final TagGroupOptResize INSTANCE = new TagGroupOptResize();

    @Group("线上")
    public static final boolean OPTION_FALSE = false;

    @Group(isDefault = true, value = "test")
    public static final boolean OPTION_TRUE = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "tag_opt_resize", 31744, true);
    }
}
