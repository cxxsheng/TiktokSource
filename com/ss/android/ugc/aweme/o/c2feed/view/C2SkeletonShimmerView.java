package com.ss.android.ugc.aweme.o.c2feed.view;

import X.C0XNL;
import X.ViewTreeObserverOnPreDrawListenerC1382505Mm;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.o.c2feed.view.C2SkeletonShimmerView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class C2SkeletonShimmerView extends View {
    public final int[] a;
    public final int b;
    public final float[] c;
    public LinearGradient d;
    public final Paint e;
    public final int f;
    public int g;
    public int h;
    public ObjectAnimator i;
    public ViewTreeObserverOnPreDrawListenerC1382505Mm j;
    public boolean k;

    private final Animator getShimmerAnimation() {
        LIZ();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "translationX", this.g * (-1.0f), getWidth() * 1.0f);
        objectAnimatorOfFloat.setDuration(1200L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        this.i = objectAnimatorOfFloat;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }

    public final void LIZ() {
        if (this.g <= 0) {
            this.g = this.f + ((int) (((float) Math.tan(Math.toRadians(this.b))) * getHeight()));
        }
        if (this.h <= 0) {
            this.h = getHeight();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.05Mm] */
    public final void LIZIZ() {
        if (this.k && getVisibility() == 0) {
            return;
        }
        if (getWidth() == 0) {
            this.j = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05Mm
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(this.a.getViewTreeObserver(), this);
                    this.a.LIZIZ();
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(getViewTreeObserver(), this.j);
        } else {
            this.k = true;
            getShimmerAnimation().start();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            LIZIZ();
            return;
        }
        ViewTreeObserverOnPreDrawListenerC1382505Mm viewTreeObserverOnPreDrawListenerC1382505Mm = this.j;
        if (viewTreeObserverOnPreDrawListenerC1382505Mm != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC1382505Mm);
        }
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            objectAnimator.end();
        }
        this.k = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.v.C2SkeletonShimmerView", "com_ss_android_ugc_aweme_o_c2feed_view_C2SkeletonShimmerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        LIZ();
        if (this.d == null) {
            float fCos = ((float) Math.cos(Math.toRadians(this.b))) * this.f;
            LinearGradient linearGradient = new LinearGradient(0.0f, getHeight(), ((float) Math.cos(Math.toRadians(this.b))) * fCos, (((float) Math.sin(Math.toRadians(this.b))) * fCos) + getHeight(), this.a, this.c, Shader.TileMode.CLAMP);
            this.d = linearGradient;
            this.e.setShader(linearGradient);
        }
        canvas.drawRect(0.0f, 0.0f, this.g, this.h, this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2SkeletonShimmerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int[] iArr = new int[3];
        this.a = iArr;
        float[] fArr = {0.0f, 0.5f, 1.0f};
        this.c = fArr;
        this.e = new Paint();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04012b, R.attr.__res_0x7f04031b, R.attr.__res_0x7f04031c, R.attr.__res_0x7f040597, R.attr.__res_0x7f040c2f, R.attr.__res_0x7f040cfe});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            iArr[0] = typedArrayObtainStyledAttributes.getColor(5, ResourcesCompat.getColor(getResources(), R.color.__res_0x7f06062d, context.getTheme()));
            iArr[1] = typedArrayObtainStyledAttributes.getColor(1, ResourcesCompat.getColor(getResources(), R.color.__res_0x7f06062b, context.getTheme()));
            iArr[2] = typedArrayObtainStyledAttributes.getColor(3, ResourcesCompat.getColor(getResources(), R.color.__res_0x7f06062c, context.getTheme()));
            this.b = typedArrayObtainStyledAttributes.getInt(0, 0);
            fArr[1] = typedArrayObtainStyledAttributes.getFloat(2, 0.5f);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            typedArrayObtainStyledAttributes.recycle();
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.05Ml
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.a.LIZIZ();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    C2SkeletonShimmerView c2SkeletonShimmerView = this.a;
                    ViewTreeObserverOnPreDrawListenerC1382505Mm viewTreeObserverOnPreDrawListenerC1382505Mm = c2SkeletonShimmerView.j;
                    if (viewTreeObserverOnPreDrawListenerC1382505Mm != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(c2SkeletonShimmerView.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC1382505Mm);
                    }
                    ObjectAnimator objectAnimator = c2SkeletonShimmerView.i;
                    if (objectAnimator != null) {
                        objectAnimator.end();
                    }
                    c2SkeletonShimmerView.k = false;
                }
            });
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
