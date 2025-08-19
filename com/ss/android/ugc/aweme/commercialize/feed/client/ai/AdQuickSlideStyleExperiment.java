package com.ss.android.ugc.aweme.commercialize.feed.client.ai;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("quick_slide_style_config")
/* loaded from: classes13.dex */
public final class AdQuickSlideStyleExperiment {

    @Group(isDefault = true, value = "端智能-快滑模型下样式优选")
    public static final AdQuickSlideStyleConfig DEFAULT = null;
    public static final AdQuickSlideStyleExperiment INSTANCE = new AdQuickSlideStyleExperiment();
    public static boolean hasInit;
    public static AdQuickSlideStyleConfig serviceConfig;

    public final AdQuickSlideStyleConfig getDEFAULT() {
        return DEFAULT;
    }

    public final AdQuickSlideStyleConfig getAdQuickSlideStyleConfig() {
        if (!hasInit) {
            ABManager aBManager = ABManager.getInstance();
            AdQuickSlideStyleConfig adQuickSlideStyleConfig = DEFAULT;
            AdQuickSlideStyleConfig adQuickSlideStyleConfig2 = (AdQuickSlideStyleConfig) aBManager.getValueSafely(true, "quick_slide_style_config", 31744, AdQuickSlideStyleConfig.class, adQuickSlideStyleConfig);
            if (adQuickSlideStyleConfig2 != null) {
                adQuickSlideStyleConfig = adQuickSlideStyleConfig2;
            }
            serviceConfig = adQuickSlideStyleConfig;
            hasInit = true;
        }
        return serviceConfig;
    }
}
