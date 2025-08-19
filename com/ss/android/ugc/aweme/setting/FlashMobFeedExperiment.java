package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("studio_flash_mob_feed")
/* loaded from: classes.dex */
public final class FlashMobFeedExperiment {

    @Group(isDefault = true, value = "实验组")
    public static final boolean GROUP = true;
    public static final FlashMobFeedExperiment INSTANCE = new FlashMobFeedExperiment();

    @Group("对照组")
    public static final boolean ONLINE = false;

    @JvmStatic
    public static final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "studio_flash_mob_feed", 31744, true);
    }
}
