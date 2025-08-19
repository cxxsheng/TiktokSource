package com.ss.android.ugc.aweme.im.sdk.view;

import X.C0XNL;
import X.C834140Wh7;
import X.InterfaceC834150Wh8;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class RecyclerViewGradualItemLayout extends FrameLayout {
    public int a;
    public int b;
    public int c;
    public int d;
    public ValueAnimator e;
    public View f;
    public View g;
    public View h;
    public View i;
    public final RectF j;
    public final Paint k;
    public final Path l;

    /* renamed from: m, reason: collision with root package name */
    public final Path f10873m;
    public float n;
    public float[] o;
    public InterfaceC834150Wh8 p;

    public final ValueAnimator getMAnim() {
        return this.e;
    }

    public final int getMAnimHeight() {
        return this.d;
    }

    public final InterfaceC834150Wh8 getMAnimListener() {
        return this.p;
    }

    public final int getMAnimWidth() {
        return this.c;
    }

    public final View getMFromGradualView() {
        return this.h;
    }

    public final View getMFromView() {
        return this.f;
    }

    public final int getMOriMeasureHeight() {
        return this.b;
    }

    public final int getMOriMeasureWidth() {
        return this.a;
    }

    public final View getMToGradualView() {
        return this.i;
    }

    public final View getMToView() {
        return this.g;
    }

    public final float getRoundRadius() {
        return this.n;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    public final void setMAnim(ValueAnimator valueAnimator) {
        this.e = valueAnimator;
    }

    public final void setMAnimHeight(int i) {
        this.d = i;
    }

    public final void setMAnimListener(InterfaceC834150Wh8 interfaceC834150Wh8) {
        this.p = interfaceC834150Wh8;
    }

    public final void setMAnimWidth(int i) {
        this.c = i;
    }

    public final void setMFromGradualView(View view) {
        this.h = view;
    }

    public final void setMFromView(View view) {
        this.f = view;
    }

    public final void setMOriMeasureHeight(int i) {
        this.b = i;
    }

    public final void setMOriMeasureWidth(int i) {
        this.a = i;
    }

    public final void setMToGradualView(View view) {
        this.i = view;
    }

    public final void setMToView(View view) {
        this.g = view;
    }

    public final void setRoundRadius(float f) {
        int i = 0;
        if (f != this.n) {
            this.n = f;
            float[] fArr = new float[8];
            int i2 = 0;
            do {
                fArr[i2] = this.n;
                i++;
                i2++;
            } while (i < 8);
            this.o = fArr;
            invalidate();
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.RecyclerViewGradualItemLayout", "com_ss_android_ugc_aweme_im_sdk_view_RecyclerViewGradualItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerViewGradualItemLayout(Context context) {
        PorterDuff.Mode mode;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.d = -1;
        this.j = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        if (C834140Wh7.LIZ) {
            mode = PorterDuff.Mode.DST_OUT;
        } else {
            mode = PorterDuff.Mode.DST_IN;
        }
        paint.setXfermode(new PorterDuffXfermode(mode));
        this.k = paint;
        this.l = new Path();
        this.f10873m = new Path();
        this.n = getContext().getResources().getDimension(R.dimen.__res_0x7f070641);
        float[] fArr = new float[8];
        int i = 0;
        int i2 = 0;
        do {
            fArr[i2] = this.n;
            i++;
            i2++;
        } while (i < 8);
        this.o = fArr;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Path path;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c >= 0 && this.d >= 0) {
            this.l.reset();
            this.f10873m.reset();
            this.j.set(0.0f, 0.0f, getWidth(), getHeight());
            Path path2 = this.l;
            RectF rectF = this.j;
            float[] fArr = this.o;
            Path.Direction direction = C834140Wh7.LIZIZ;
            path2.addRoundRect(rectF, fArr, direction);
            boolean z = C834140Wh7.LIZ;
            if (z) {
                this.f10873m.addRect(this.j, direction);
                this.f10873m.op(this.l, Path.Op.DIFFERENCE);
            }
            canvas.saveLayer(this.j, null, 31);
            super.dispatchDraw(canvas);
            if (z) {
                path = this.f10873m;
            } else {
                path = this.l;
            }
            canvas.drawPath(path, this.k);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.c;
        if (i3 >= 0 && this.d >= 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.d, 1073741824));
            return;
        }
        this.a = i;
        this.b = i2;
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerViewGradualItemLayout(Context context, AttributeSet attrs) {
        PorterDuff.Mode mode;
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.c = -1;
        this.d = -1;
        this.j = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        if (C834140Wh7.LIZ) {
            mode = PorterDuff.Mode.DST_OUT;
        } else {
            mode = PorterDuff.Mode.DST_IN;
        }
        paint.setXfermode(new PorterDuffXfermode(mode));
        this.k = paint;
        this.l = new Path();
        this.f10873m = new Path();
        this.n = getContext().getResources().getDimension(R.dimen.__res_0x7f070641);
        float[] fArr = new float[8];
        int i = 0;
        int i2 = 0;
        do {
            fArr[i2] = this.n;
            i++;
            i2++;
        } while (i < 8);
        this.o = fArr;
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void LIZIZ(final View fromView, final View toView, final View fromGradualView, final View toGradualView) {
        Intrinsics.checkNotNullParameter(fromView, "fromView");
        Intrinsics.checkNotNullParameter(toView, "toView");
        Intrinsics.checkNotNullParameter(fromGradualView, "fromGradualView");
        Intrinsics.checkNotNullParameter(toGradualView, "toGradualView");
        this.f = fromView;
        this.g = toView;
        this.h = fromGradualView;
        this.i = toGradualView;
        int measuredWidth = fromView.getMeasuredWidth();
        final Ref.IntRef intRef = new Ref.IntRef();
        int measuredHeight = fromView.getMeasuredHeight();
        intRef.element = measuredHeight;
        if (measuredWidth == 0 || measuredHeight == 0) {
            measureChildWithMargins(fromView, this.a, 0, this.b, 0);
        }
        int measuredWidth2 = fromView.getMeasuredWidth();
        intRef.element = fromView.getMeasuredHeight();
        int measuredWidth3 = toView.getMeasuredWidth();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        int measuredHeight2 = toView.getMeasuredHeight();
        intRef2.element = measuredHeight2;
        if (measuredWidth3 == 0 || measuredHeight2 == 0) {
            measureChildWithMargins(toView, this.a, 0, this.b, 0);
        }
        int measuredWidth4 = toView.getMeasuredWidth();
        int measuredHeight3 = toView.getMeasuredHeight();
        intRef2.element = measuredHeight3;
        final float f = measuredWidth4 / measuredWidth2;
        final float f2 = measuredHeight3 / intRef.element;
        float f3 = 1;
        final float f4 = f3 / f;
        final float f5 = f3 / f2;
        InterfaceC834150Wh8 interfaceC834150Wh8 = this.p;
        if (interfaceC834150Wh8 != null) {
            interfaceC834150Wh8.onAnimStart();
        }
        fromView.setAlpha(1.0f);
        fromView.setVisibility(0);
        toView.setAlpha(0.0f);
        toView.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        valueAnimatorOfFloat.setDuration(320L);
        this.e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.08JP
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f6 = 1;
                float f7 = ((f - f6) * fFloatValue) + f6;
                float f8 = ((f2 - f6) * fFloatValue) + f6;
                float fMax = Math.max(f7, f8);
                View view = fromGradualView;
                Ref.IntRef intRef3 = intRef;
                view.setScaleX(fMax);
                view.setScaleY(fMax);
                view.setPivotX(0.0f);
                view.setPivotY(intRef3.element);
                fromView.setAlpha(f6 - fFloatValue);
                float f9 = f4;
                float f10 = f9 + ((f6 - f9) * fFloatValue);
                float f11 = f5;
                float f12 = f11 + ((f6 - f11) * fFloatValue);
                float fMax2 = Math.max(f10, f12);
                View view2 = toGradualView;
                Ref.IntRef intRef4 = intRef2;
                view2.setScaleX(fMax2);
                view2.setScaleY(fMax2);
                view2.setPivotX(0.0f);
                view2.setPivotY(intRef4.element);
                toView.setAlpha(fFloatValue);
                ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
                RecyclerViewGradualItemLayout recyclerViewGradualItemLayout = this;
                View view3 = fromGradualView;
                View view4 = toGradualView;
                recyclerViewGradualItemLayout.setMAnimWidth(Math.max((int) (view3.getWidth() * f7), (int) (view4.getWidth() * f10)));
                recyclerViewGradualItemLayout.setMAnimHeight(Math.max((int) (view3.getHeight() * f8), (int) (view4.getHeight() * f12)));
                layoutParams.width = recyclerViewGradualItemLayout.getMAnimWidth();
                layoutParams.height = recyclerViewGradualItemLayout.getMAnimHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                this.invalidate();
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Wh6
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.a.getMAnim() != null) {
                    fromView.setVisibility(8);
                    RecyclerViewGradualItemLayout.LIZ(this.a, true, 0, 0, 6);
                    InterfaceC834150Wh8 mAnimListener = this.a.getMAnimListener();
                    if (mAnimListener != null) {
                        mAnimListener.onAnimEnd();
                    }
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        if (this.c > 0 && this.d > 0) {
            return;
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
    }

    public static void LIZ(RecyclerViewGradualItemLayout recyclerViewGradualItemLayout, boolean z, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            z = false;
        }
        if ((i3 & 2) != 0) {
            i = -2;
        }
        if ((i3 & 4) != 0) {
            i2 = -2;
        }
        recyclerViewGradualItemLayout.e = null;
        recyclerViewGradualItemLayout.c = -1;
        recyclerViewGradualItemLayout.d = -1;
        View view = recyclerViewGradualItemLayout.h;
        if (view != null) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
        }
        View view2 = recyclerViewGradualItemLayout.f;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = recyclerViewGradualItemLayout.i;
        if (view3 != null) {
            view3.setScaleX(1.0f);
            view3.setScaleY(1.0f);
            view3.setPivotX(0.0f);
            view3.setPivotY(0.0f);
        }
        View view4 = recyclerViewGradualItemLayout.g;
        if (view4 != null) {
            view4.setAlpha(1.0f);
        }
        ViewGroup.LayoutParams layoutParams = recyclerViewGradualItemLayout.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i2;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerViewGradualItemLayout, layoutParams);
            int childCount = recyclerViewGradualItemLayout.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerViewGradualItemLayout, i4).requestLayout();
            }
        }
        recyclerViewGradualItemLayout.invalidate();
    }
}
