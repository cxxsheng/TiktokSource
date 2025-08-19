package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes14.dex */
public class PocketBottomSheetBehavior<V extends View> extends BottomSheetBehavior {
    public PocketBottomSheetBehavior() {
    }

    public PocketBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.onTouchEvent(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (LJFF(coordinatorLayout, (int) motionEvent.getRawX(), (int) motionEvent.getRawY()) != null) {
            return false;
        }
        return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
    }

    public static View LJFF(ViewGroup viewGroup, int i, int i2) {
        View viewLJFF;
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i3);
            if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ScrollView) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof RecyclerView) && !(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof NestedScrollView)) {
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (viewLJFF = LJFF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, i2)) != null) {
                    return viewLJFF;
                }
            } else {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                int i4 = iArr[0];
                int i5 = iArr[1];
                int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth();
                int height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight();
                if (i >= i4 && i < i4 + width && i2 >= i5 && i2 < i5 + height) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
        }
        return null;
    }
}
