package com.ixigua.create.publish.video.coverpick.other;

import X.C0XNL;
import X.C423810Gcq;
import X.C548600LWt;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS158S0101000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class EditScroller extends FrameLayout {
    public static final /* synthetic */ int i = 0;
    public final int a;
    public boolean b;
    public Function2<? super Integer, ? super Integer, Unit> c;
    public Function1<? super Integer, Unit> d;
    public long e;
    public int f;
    public float g;
    public int h;

    public abstract void LIZ(View view);

    public void setOnBlankClickListener(View.OnClickListener onClickListener) {
    }

    public final int getDesireMaxScrollX() {
        return this.f;
    }

    public int getMaxScrollY() {
        return this.h;
    }

    public final Function2<Integer, Integer, Unit> getScrollChangeListener() {
        return this.c;
    }

    public final float getTimelineScale() {
        return this.g;
    }

    public final int getMaxScrollX() {
        return Math.max(this.f, 0);
    }

    public final void setMaxScrollX(int i2) {
        this.f = i2;
    }

    public void setMaxScrollY(int i2) {
        this.h = i2;
    }

    public final void setMustUpdateScrollXListener(Function1<? super Integer, Unit> function1) {
        this.d = function1;
    }

    public final void setScrollChangeListener(Function2<? super Integer, ? super Integer, Unit> function2) {
        this.c = function2;
    }

    @Override // android.view.ViewGroup
    public final void addView(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        LIZ(child);
        super.addView(child);
    }

    public void setTimelineScale(float f) {
        this.g = f;
        this.f = (int) (this.e * f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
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
    public final void addView(View child, int i2) {
        Intrinsics.checkNotNullParameter(child, "child");
        LIZ(child);
        super.addView(child, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View child, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(child);
        super.addView(child, params);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        ALambdaS158S0101000_13 aLambdaS158S0101000_13 = new ALambdaS158S0101000_13(i2, this, 0);
        if (getChildCount() == 0) {
            if (View.MeasureSpec.getMode(i3) == 1073741824) {
                setMeasuredDimension(((Number) aLambdaS158S0101000_13.invoke()).intValue(), View.MeasureSpec.getSize(i3));
                return;
            } else {
                setMeasuredDimension(0, 0);
                return;
            }
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, View.MeasureSpec.makeMeasureSpec(0, 0), i3);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                paddingTop += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
            }
        }
        setMeasuredDimension(((Number) aLambdaS158S0101000_13.invoke()).intValue(), paddingTop);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditScroller(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = UIUtils.getScreenWidth(context);
        this.b = true;
        this.g = C548600LWt.LIZ / 1000;
        this.h = C423810Gcq.LIZIZ(getContext(), 32.0f);
    }

    @Override // android.view.ViewGroup
    public final void addView(View child, int i2, ViewGroup.LayoutParams params) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZ(child);
        super.addView(child, i2, params);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        super.onScrollChanged(i2, i3, i4, i5);
        if (this.b && (function2 = this.c) != null) {
            function2.invoke(Integer.valueOf(getScrollX()), Integer.valueOf(i2 - i4));
        }
        Function1<? super Integer, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(getScrollX()));
        }
    }
}
