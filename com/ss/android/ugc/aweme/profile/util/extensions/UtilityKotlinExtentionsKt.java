package com.ss.android.ugc.aweme.profile.util.extensions;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class UtilityKotlinExtentionsKt {
    public static final float getDp(int i) {
        return LIZ(i);
    }

    public static final int getDpInt(int i) {
        return (int) getDp(i);
    }

    public static final int LIZLLL(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), i);
    }

    public static final void setVisibilityGone(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void setVisibilityVisible(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.setViewVisibility(view, 0);
    }

    public static final float LIZ(float f) {
        return (AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density * f) + 0.5f;
    }

    public static final float LIZIZ(int i) {
        return (i / AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static final int LIZJ(int i) {
        return (int) TypedValue.applyDimension(2, i, AppContextManager.INSTANCE.getApplicationContext().getResources().getDisplayMetrics());
    }

    public static final void LJ(View view, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
