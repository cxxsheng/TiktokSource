package com.bytedance.ies.popviewmanager.debug;

import com.GlobalProxyLancet;

/* loaded from: classes6.dex */
public final class UnitUtils {
    public static final UnitUtils INSTANCE = new UnitUtils();

    public final int dp2px(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
