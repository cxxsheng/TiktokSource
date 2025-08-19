package com.ss.ugc.android.editor.track.widget;

import X.C0SW1;
import X.C0XNL;
import X.C726000STb;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS162S0101000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class EditScroller extends FrameLayout {
    public final int a;
    public boolean b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public Function1<? super Integer, Unit> d;
    public long e;
    public int f;
    public int g;
    public float h;

    public abstract void LIZ(View view);

    public int getMaxScrollY() {
        return 0;
    }

    public void setOnBlankClickListener$davinci_editor_trackpanel_release(View.OnClickListener onClickListener) {
    }

    public final int getDesireMaxScrollX() {
        return this.f;
    }

    public final int getScreenWidth() {
        return this.a;
    }

    public final Function2<Integer, Integer, Unit> getScrollChangeListener() {
        return this.c;
    }

    public final float getTimelineScale() {
        return this.h;
    }

    public final int getMaxScrollX() {
        return Math.max(this.f, this.g);
    }

    public final void setMustUpdateScrollXListener(Function1<? super Integer, Unit> function1) {
        this.d = function1;
    }

    public final void setScrollChangeListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.c = function2;
    }

    public void setTimelineScale(float f) {
        this.h = f;
        this.f = (int) (this.e * f);
        this.g = 0;
    }

    @Override // android.view.ViewGroup
    public final void addView(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        LIZ(child);
        super.addView(child);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.EditScroller", "com_ss_ugc_android_editor_track_widget_EditScroller_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditScroller(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i) {
        Intrinsics.checkNotNullParameter(child, "child");
        LIZ(child);
        super.addView(child, i);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(child);
        super.addView(child, params);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        ALambdaS162S0101000_17 aLambdaS162S0101000_17 = new ALambdaS162S0101000_17(i, this, 6);
        if (getChildCount() == 0) {
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                setMeasuredDimension(((Number) aLambdaS162S0101000_17.invoke()).intValue(), View.MeasureSpec.getSize(i2));
                return;
            } else {
                setMeasuredDimension(0, 0);
                return;
            }
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, View.MeasureSpec.makeMeasureSpec(0, 0), i2);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                paddingTop += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(((Number) aLambdaS162S0101000_17.invoke()).intValue(), paddingTop);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditScroller(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C0SW1.LIZJ(context);
        this.b = true;
        this.h = C726000STb.LIZIZ();
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(child);
        super.addView(child, i, params);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.b && (function2 = this.c) != null) {
            function2.invoke(Integer.valueOf(getScrollX()), Integer.valueOf(i - i3));
        }
        Function1<? super Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(getScrollX()));
        }
    }

    public final void LIZIZ(int i, int i2, boolean z, boolean z2, boolean z3) {
        this.b = z;
        LIZJ(getScrollX() + i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) + i2, z, z2, z3);
    }

    public final void LIZJ(int i, int i2, boolean z, boolean z2, boolean z3) {
        this.b = z;
        if (!z2) {
            int maxScrollX = getMaxScrollX();
            if (i < 0) {
                i = 0;
            } else if (i > maxScrollX) {
                i = maxScrollX;
            }
        }
        if (!z3) {
            int maxScrollY = getMaxScrollY();
            if (i2 < 0) {
                i2 = 0;
            } else if (i2 > maxScrollY) {
                i2 = maxScrollY;
            }
        }
        scrollTo(i, i2);
    }
}
