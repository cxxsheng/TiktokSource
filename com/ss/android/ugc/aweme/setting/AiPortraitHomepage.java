package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.JvmStatic;

@ABKey("tools_aigc_library_entrance_homepage")
/* loaded from: classes40.dex */
public final class AiPortraitHomepage {

    @Group(isDefault = true, value = "不开启")
    public static final boolean DISABLE = false;
    public static final AiPortraitHomepage INSTANCE = new AiPortraitHomepage();

    @Group("开启")
    public static final boolean ENABLE = true;

    @JvmStatic
    public static final boolean isOpened() {
        if (AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getAccountService().isOverSeaUser()) {
            return AiPortraitHomepageOS.INSTANCE.getValue();
        }
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isAICreationLoraUgcEnable() || !ABManager.getInstance().getBooleanValue(true, "tools_aigc_library_entrance_homepage", 31744, false)) {
            return false;
        }
        return true;
    }
}
