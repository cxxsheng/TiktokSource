package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("sticker_check_expand_opt")
/* loaded from: classes.dex */
public final class StickerCheckExpand {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;
    public static final StickerCheckExpand INSTANCE = new StickerCheckExpand();

    @Group("生产侧去掉因贴纸扩容，包括挑战")
    public static final int PROJECT_ALL = 2;

    @Group("生产侧去掉因贴纸扩容，不包括挑战")
    public static final int PROJECT_WITHOUT_FLASH = 1;

    @JvmStatic
    public static final int get() {
        return ABManager.getInstance().getIntValue(true, "sticker_check_expand_opt", 31744, 0);
    }
}
