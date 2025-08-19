package com.bytedance.ies.sdk.widgets.info;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;

/* loaded from: classes34.dex */
public class WidgetInfoHelper {
    public static WidgetInfo constructInfo(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr2);
        return new WidgetInfo(view.getWidth(), view.getHeight(), rect, iArr, iArr2);
    }
}
