package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("sticker_container_global_resize")
/* loaded from: classes.dex */
public final class StickerContainerGlobalResize {
    public static final StickerContainerGlobalResize INSTANCE = new StickerContainerGlobalResize();

    @Group(isDefault = true, value = "使用bottomMargin的老方法")
    public static final boolean OPTION_FALSE = false;

    @Group("使用rec的新方法")
    public static final boolean OPTION_TRUE = true;

    @JvmStatic
    public static final boolean isOpen() {
        return ABManager.getInstance().getBooleanValue(true, "sticker_container_global_resize", 31744, false);
    }
}
