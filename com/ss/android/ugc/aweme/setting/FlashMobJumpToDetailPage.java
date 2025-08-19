package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("flash_mob_jump_to_detail_page")
/* loaded from: classes.dex */
public final class FlashMobJumpToDetailPage {

    @Group(isDefault = true, value = "关闭")
    public static final boolean DISABLE = false;

    @Group("开启")
    public static final boolean ENABLE = true;
    public static final FlashMobJumpToDetailPage INSTANCE = new FlashMobJumpToDetailPage();

    @JvmStatic
    public static final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "flash_mob_jump_to_detail_page", 31744, false);
    }
}
