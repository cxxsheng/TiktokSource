package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("sticker_container_opt_resize")
/* loaded from: classes.dex */
public final class StickerContainerOptResize {
    public static final StickerContainerOptResize INSTANCE = new StickerContainerOptResize();

    @Group(isDefault = true, value = "线上, interact_stickers对齐素材")
    public static final boolean OPTION_FALSE = false;

    @Group("InteractStickerContainer对齐素材")
    public static final boolean OPTION_TRUE = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "sticker_container_opt_resize", 31744, false);
    }
}
