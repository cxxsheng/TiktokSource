package com.ss.android.ugc.aweme.visionsearch.ui.entrance;

import X.C04H0;
import X.C0XNL;
import X.C1113304Gy;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class VisionSearchTransitionLayout extends FrameLayout {
    public final C1113304Gy a;
    public final C04H0 b;
    public View c;
    public Function0<Unit> d;
    public AnimatorSet e;
    public ValueAnimator f;

    public final Function0<Unit> getDelayAnim() {
        return this.d;
    }

    public final C1113304Gy getInitIconView() {
        return this.a;
    }

    public final ValueAnimator getLoadingAnim() {
        return this.f;
    }

    public final View getLoadingView() {
        return this.c;
    }

    public final AnimatorSet getTransitionAnim() {
        return this.e;
    }

    public final C04H0 getTransitionView() {
        return this.b;
    }

    public final void setDelayAnim(Function0<Unit> function0) {
        this.d = function0;
    }

    public final void setLoadingAnim(ValueAnimator valueAnimator) {
        this.f = valueAnimator;
    }

    public final void setTransitionAnim(AnimatorSet animatorSet) {
        this.e = animatorSet;
    }

    public final void setLoadingView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.c = view;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.ent.VisionSearchTransitionLayout", "com_ss_android_ugc_aweme_visionsearch_ui_entrance_VisionSearchTransitionLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisionSearchTransitionLayout(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1113304Gy c1113304Gy = new C1113304Gy(context);
        this.a = c1113304Gy;
        C04H0 c04h0 = new C04H0(context);
        this.b = c04h0;
        this.c = new View(context) { // from class: X.04Gw
            public static final float h = C04H6.LIZ(34.0d);
            public static final float i;
            public static final float j;
            public static final float k;
            public static final float l;

            /* renamed from: m, reason: collision with root package name */
            public static final int f1165m;
            public float a;
            public float b;
            public final RectF c;
            public final RectF d;
            public final Paint e;
            public final Paint f;
            public ValueAnimator g;

            public final ValueAnimator getBreatheAnimator() {
                return this.g;
            }

            public final RectF getEmptyRect() {
                return this.d;
            }

            public final RectF getFullRect() {
                return this.c;
            }

            public final float getInnerSize() {
                return this.b;
            }

            public final float getOutSize() {
                return this.a;
            }

            @Override // android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                ValueAnimator valueAnimator = this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }

            static {
                C04H6.LIZ(39.0d);
                i = C04H6.LIZ(5.0d);
                j = C04H6.LIZ(8.0d);
                k = C04H6.LIZ(4.0d);
                l = C04H6.LIZ(5.0d);
                f1165m = 1;
            }

            public final void setBreatheAnimator(ValueAnimator valueAnimator) {
                this.g = valueAnimator;
            }

            public final void setInnerSize(float f) {
                this.b = f;
            }

            public final void setOutSize(float f) {
                this.a = f;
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.ent.VisionSearchLoadingView", "com_ss_android_ugc_aweme_visionsearch_ui_entrance_VisionSearchLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                setLayerType(1, null);
                this.a = h;
                this.c = new RectF();
                this.d = new RectF();
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
                paint.setShadowLayer(C1113304Gy.h, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"));
                this.e = paint;
                Paint paint2 = new Paint();
                paint2.setAntiAlias(true);
                paint2.setStyle(Paint.Style.FILL);
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
                this.f = paint2;
            }

            @Override // android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                float f = 2;
                float f2 = this.a / f;
                RectF rectF = this.c;
                float f3 = width - f2;
                rectF.left = f3;
                float f4 = width + f2;
                rectF.right = f4;
                float f5 = height - f2;
                rectF.top = f5;
                float f6 = height + f2;
                rectF.bottom = f6;
                float f7 = j;
                canvas.drawRoundRect(rectF, f7, f7, this.e);
                float f8 = this.a;
                float f9 = i;
                this.b = f8 - (f * f9);
                RectF rectF2 = this.d;
                rectF2.left = f3 + f9;
                rectF2.right = f4 - f9;
                rectF2.top = f5 + f9;
                rectF2.bottom = f6 - f9;
                float f10 = k;
                canvas.drawRoundRect(rectF2, f10, f10, this.f);
                float f11 = l;
                float f12 = f11 / f;
                float f13 = width - f12;
                float f14 = height - f12;
                float f15 = f1165m;
                float f16 = f13 + f11;
                canvas.drawRect(f13, f5 - f15, f16, f5 + f11 + f15, this.f);
                canvas.drawRect(f13, (f6 - f11) - f15, f16, f6 + f15, this.f);
                float f17 = f14 + f11;
                canvas.drawRect(f3 - f15, f14, f3 + f11 + f15, f17, this.f);
                canvas.drawRect((f4 - f11) - f15, f14, f4 + f15, f17, this.f);
            }
        };
        addView(c1113304Gy);
        addView(c04h0);
        addView(this.c);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i).setVisibility(4);
        }
    }
}
