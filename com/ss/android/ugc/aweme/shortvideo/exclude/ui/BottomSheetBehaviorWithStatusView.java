package com.ss.android.ugc.aweme.shortvideo.exclude.ui;

import X.C1403605Up;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BottomSheetBehaviorWithStatusView<V extends View> extends BottomSheetBehavior<V> {
    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        int measuredWidth;
        int measuredHeight;
        FragmentActivity fragmentActivity;
        String value;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(parent, child, event);
        Context context = parent.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && ((value = ((C1403605Up) ViewModelProviders.of(fragmentActivity).get(C1403605Up.class)).b.getValue()) == null || Intrinsics.areEqual(value, "search_fragment"))) {
            return zOnInterceptTouchEvent;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(child, R.id.c___res_0x7f0a1968);
        int[] iArr = new int[2];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        }
        int i = iArr[0];
        int i2 = iArr[1];
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredWidth();
            measuredHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        } else {
            measuredWidth = 0;
            measuredHeight = 0;
        }
        Rect rect = new Rect(i, i2, measuredWidth, measuredHeight);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0 && rect.contains((int) event.getRawX(), (int) event.getRawY())) {
            return true;
        }
        return zOnInterceptTouchEvent;
    }
}
