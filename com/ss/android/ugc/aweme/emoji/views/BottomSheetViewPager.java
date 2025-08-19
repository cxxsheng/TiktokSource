package com.ss.android.ugc.aweme.emoji.views;

import X.C0XNL;
import X.C818160VwR;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.GoneViewODFirstFeedExperiment;
import defpackage.v2;
import java.lang.reflect.Field;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BottomSheetViewPager extends SwipeControlledViewPager {
    public final Field e;

    private final View getCurrentView() throws IllegalAccessException, IllegalArgumentException {
        ViewPager.LayoutParams layoutParams;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewLJII = LJII(this, i);
            ViewGroup.LayoutParams layoutParams2 = viewLJII.getLayoutParams();
            if ((layoutParams2 instanceof ViewPager.LayoutParams) && (layoutParams = (ViewPager.LayoutParams) layoutParams2) != null) {
                int i2 = this.e.getInt(layoutParams);
                if (!layoutParams.LIZ && getCurrentItem() == i2) {
                    return viewLJII;
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager, X.C1062703yw, androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.vie3.BottomSheetViewPager", "com_ss_android_ugc_aweme_emoji_views_BottomSheetViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
            View viewLJII = LJII(this, i);
            Intrinsics.checkNotNullExpressionValue(viewLJII, "getChildAt(...)");
            return viewLJII;
        }
        View currentView = getCurrentView();
        if (currentView == null) {
            View viewLJII2 = LJII(this, i);
            Intrinsics.checkNotNullExpressionValue(viewLJII2, "getChildAt(...)");
            return viewLJII2;
        }
        if (i == 0) {
            return currentView;
        }
        View viewLJII3 = LJII(this, i);
        if (Intrinsics.areEqual(viewLJII3, currentView)) {
            viewLJII3 = LJII(this, 0);
        }
        Intrinsics.checkNotNull(viewLJII3);
        return viewLJII3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetViewPager(Context context, AttributeSet attributeSet) throws NoSuchFieldException, SecurityException {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Field declaredField = ViewPager.LayoutParams.class.getDeclaredField("position");
        declaredField.setAccessible(true);
        this.e = declaredField;
        addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.0WEx
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                this.a.requestLayout();
            }
        });
    }

    public static View LJII(SwipeControlledViewPager swipeControlledViewPager, int i) {
        View childAt = super.getChildAt(i);
        if (childAt instanceof C818160VwR) {
            View viewLIZIZ = ((C818160VwR) childAt).LIZIZ(true);
            GoneViewODFirstFeedExperiment.LIZ(viewLIZIZ.getId(), 2);
            return viewLIZIZ;
        }
        return childAt;
    }
}
