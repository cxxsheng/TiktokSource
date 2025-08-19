package com.bytedance.android.ui.ec.widget.photodraweeview.transition;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TransitionUtils {
    static {
        new TransitionUtils();
    }

    @JvmStatic
    public static final Rect calculateStartRect(View view, int[] photoWidthHeight) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(photoWidthHeight, "photoWidthHeight");
        return LIZ(view, photoWidthHeight[0], photoWidthHeight[1], false);
    }

    @JvmStatic
    public static final Rect LIZ(View view, int i, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        int width = view.getWidth();
        int height = view.getHeight();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int[] iArr2 = {iArr[0] + (width / 2), iArr[1] + (height / 2)};
        Rect rect = new Rect();
        if (z && i2 > i) {
            int i3 = iArr2[0];
            int i4 = ((int) (height * (i / i2))) / 2;
            int i5 = iArr[1];
            rect.set(i3 - i4, i5, i3 + i4, height + i5);
            return rect;
        }
        int i6 = iArr[0];
        int i7 = iArr2[1];
        int i8 = ((int) (width * (i2 / i))) / 2;
        rect.set(i6, i7 - i8, width + i6, i7 + i8);
        return rect;
    }
}
