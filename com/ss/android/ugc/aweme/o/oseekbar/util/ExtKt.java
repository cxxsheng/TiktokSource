package com.ss.android.ugc.aweme.o.oseekbar.util;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ExtKt {
    public static final float LIZJ() {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 2.0f);
    }

    public static final int LIZ(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static final String LIZIZ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final int LIZLLL(float f) {
        return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public static final int LJ(int i) {
        return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static final float px(int i) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), i);
    }
}
