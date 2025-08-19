package com.ss.android.excitingvideo.utils;

import com.bytedance.android.ad.rewarded.flavor.IFlavorService;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FlavorUtils {
    public static final FlavorUtils INSTANCE = new FlavorUtils();
    public static final String currentHost;

    @JvmStatic
    public static final boolean isAweme() {
        return Intrinsics.areEqual("aweme", currentHost);
    }

    @JvmStatic
    public static final boolean isToutiao() {
        return Intrinsics.areEqual("toutiao", currentHost);
    }

    static {
        String flavor = null;
        IFlavorService iFlavorService = (IFlavorService) BDAServiceManager.getService(IFlavorService.class, null);
        if (iFlavorService != null) {
            flavor = iFlavorService.getFlavor();
        }
        currentHost = flavor;
    }
}
