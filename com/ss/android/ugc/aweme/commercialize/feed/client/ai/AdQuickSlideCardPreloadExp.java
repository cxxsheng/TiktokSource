package com.ss.android.ugc.aweme.commercialize.feed.client.ai;

import X.C20016513Dk;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("ad_quick_slide_card_preload")
/* loaded from: classes36.dex */
public final class AdQuickSlideCardPreloadExp {

    @Group(isDefault = true, value = "快滑模型下广告卡片预渲染实验")
    public static final C20016513Dk DEFAULT = null;
    public static final AdQuickSlideCardPreloadExp INSTANCE = new AdQuickSlideCardPreloadExp();
    public static boolean hasInit;
    public static C20016513Dk preloadConfig;

    public final C20016513Dk getDEFAULT() {
        return DEFAULT;
    }

    public final C20016513Dk getAdQuickSlideCardPreloadConfig() {
        if (!hasInit) {
            ABManager aBManager = ABManager.getInstance();
            C20016513Dk c20016513Dk = DEFAULT;
            C20016513Dk c20016513Dk2 = (C20016513Dk) aBManager.getValueSafely(true, "ad_quick_slide_card_preload", 31744, C20016513Dk.class, c20016513Dk);
            if (c20016513Dk2 != null) {
                c20016513Dk = c20016513Dk2;
            }
            preloadConfig = c20016513Dk;
            hasInit = true;
        }
        return preloadConfig;
    }
}
