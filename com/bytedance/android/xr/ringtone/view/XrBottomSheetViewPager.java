package com.bytedance.android.xr.ringtone.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class XrBottomSheetViewPager extends ViewPager {
    public final Field a;

    private final View getCurrentView() throws IllegalAccessException, IllegalArgumentException {
        ViewPager.LayoutParams layoutParams;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = super.getChildAt(i);
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            if ((layoutParams2 instanceof ViewPager.LayoutParams) && (layoutParams = (ViewPager.LayoutParams) layoutParams2) != null) {
                int i2 = this.a.getInt(layoutParams);
                if (!layoutParams.LIZ && getCurrentItem() == i2) {
                    return childAt;
                }
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.v.XrBottomSheetViewPager", "com_bytedance_android_xr_ringtone_view_XrBottomSheetViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) throws IllegalAccessException, IllegalArgumentException {
        Boolean boolValueOf;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNull(stackTrace);
        boolean z = true;
        StackTraceElement stackTraceElement = (StackTraceElement) ArraysKt___ArraysKt.getOrNull(stackTrace, 1);
        if (stackTraceElement != null) {
            if (!Intrinsics.areEqual(stackTraceElement.getClassName(), "com.google.android.material.bottomsheet.BottomSheetBehavior") || !Intrinsics.areEqual(stackTraceElement.getMethodName(), "findScrollingChild")) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            View childAt = super.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            return childAt;
        }
        View currentView = getCurrentView();
        if (currentView == null) {
            View childAt2 = super.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            return childAt2;
        }
        if (i == 0) {
            return currentView;
        }
        View childAt3 = super.getChildAt(i);
        if (Intrinsics.areEqual(childAt3, currentView)) {
            childAt3 = super.getChildAt(0);
        }
        Intrinsics.checkNotNull(childAt3);
        return childAt3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrBottomSheetViewPager(Context context, AttributeSet attributeSet) throws NoSuchFieldException, SecurityException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Field declaredField = ViewPager.LayoutParams.class.getDeclaredField("position");
        declaredField.setAccessible(true);
        this.a = declaredField;
        addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0WEy
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.requestLayout();
            }
        });
    }
}
