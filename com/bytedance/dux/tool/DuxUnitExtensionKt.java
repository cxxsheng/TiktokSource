package com.bytedance.dux.tool;

import android.content.Context;
import com.GlobalProxyLancet;

/* loaded from: classes12.dex */
public final class DuxUnitExtensionKt {
    public static final int dp2px(int i) {
        return (int) ((i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final float LIZ(Context context, float f) {
        if (context != null) {
            return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
        }
        return 0.0f;
    }
}
