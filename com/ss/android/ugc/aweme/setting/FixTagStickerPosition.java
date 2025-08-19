package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("fix_tag_sticker_position")
/* loaded from: classes.dex */
public final class FixTagStickerPosition {
    public static final FixTagStickerPosition INSTANCE = new FixTagStickerPosition();

    @Group(isDefault = true, value = "线上")
    public static final boolean OPTION_FALSE = false;

    @Group("使用新方法计算")
    public static final boolean OPTION_TRUE = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "fix_tag_sticker_position", 31744, false);
    }
}
