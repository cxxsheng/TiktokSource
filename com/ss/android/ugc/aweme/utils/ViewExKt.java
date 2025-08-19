package com.ss.android.ugc.aweme.utils;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ViewExKt {
    public static final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.updateLayoutMargin(view, -3, -3, -3, i);
    }

    public static final void LIZIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.updateLayoutMargin(view, i, -3, -3, -3);
    }

    public static final void LIZJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.updateLayoutMargin(view, -3, i, -3, -3);
    }

    public static final void LJ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LIZLLL(view, -100, -100, -100, i);
    }

    public static final void LJFF(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        LIZLLL(view, -100, i, -100, -100);
    }

    public static final void updateMarginRight(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        UIUtils.updateLayoutMargin(view, -3, -3, i, -3);
    }

    public static final void updateLayout(View view, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (i != -100 && layoutParams.width != i) {
            layoutParams.width = i;
            z = true;
        } else {
            z = false;
        }
        if (i2 != -100 && layoutParams.height != i2) {
            layoutParams.height = i2;
        } else if (!z) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final void LIZLLL(View view, int i, int i2, int i3, int i4) {
        boolean z;
        if (view == null) {
            return;
        }
        int paddingLeft = view.getPaddingLeft();
        int paddingTop = view.getPaddingTop();
        int paddingRight = view.getPaddingRight();
        int paddingBottom = view.getPaddingBottom();
        if (i != -100 && paddingLeft != i) {
            z = true;
        } else {
            z = false;
            i = paddingLeft;
        }
        if (i2 != -100 && paddingTop != i2) {
            z = true;
        } else {
            i2 = paddingTop;
        }
        if (i3 != -100 && paddingRight != i3) {
            z = true;
        } else {
            i3 = paddingRight;
        }
        if (i4 == -100 || paddingBottom == i4) {
            i4 = paddingBottom;
            if (!z) {
                return;
            }
        }
        view.setPadding(i, i2, i3, i4);
    }
}
