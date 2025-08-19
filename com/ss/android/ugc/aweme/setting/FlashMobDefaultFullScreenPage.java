package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("flash_mob_detail_page_default_full_screen")
/* loaded from: classes.dex */
public final class FlashMobDefaultFullScreenPage {

    @Group("关闭")
    public static final boolean DISABLE = false;

    @Group(isDefault = true, value = "开启")
    public static final boolean ENABLE = true;
    public static final FlashMobDefaultFullScreenPage INSTANCE = new FlashMobDefaultFullScreenPage();

    @JvmStatic
    public static final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "flash_mob_detail_page_default_full_screen", 31744, true);
    }
}
