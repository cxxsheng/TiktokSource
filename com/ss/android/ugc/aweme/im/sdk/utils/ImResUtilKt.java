package com.ss.android.ugc.aweme.im.sdk.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ImResUtilKt {
    public static final int getColor(int i) {
        return getColor(ApplicationUtil.INSTANCE.getApplication(), i);
    }

    public static final int getColor(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
    }
}
