package com.bytedance.android.shopping.mall.homepage.card.headercard.widget;

import X.C0XNL;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class BadgeView extends AppCompatTextView {
    public int a;
    public int b;
    public boolean c;
    public int d;
    public CharSequence e;
    public boolean f;
    public final int g;
    public final int h;
    public final float i;
    public int j;
    public final Rect k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7175m;
    public Animator n;
    public Animator o;

    public final int getMode() {
        return this.b;
    }

    public final void LJIL() {
        int i;
        int i2 = this.b;
        if (i2 != 2 && i2 != 3) {
            i = 0;
        } else {
            i = this.l;
        }
        int i3 = this.f7175m;
        super.setPadding(i, i3, i, i3);
    }

    public final void hide() {
        setVisibility(8);
        Animator animator = this.n;
        if (animator != null) {
            animator.cancel();
        }
        this.n = null;
        Animator animator2 = this.o;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.o = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ() {
        /*
            r3 = this;
            int r1 = r3.b
            r0 = 2
            if (r1 == r0) goto L30
            r0 = 3
            if (r1 == r0) goto L30
            int r0 = r3.g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r0 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            android.content.Context r1 = r3.getContext()
            r0.getClass()
            r0 = 1
            int r1 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.LIZJ(r2, r1, r0)
        L1c:
            r0 = r1
        L1d:
            r3.setMeasuredDimension(r0, r1)
            int r1 = r3.getMeasuredHeight()
            int r0 = r3.d
            if (r0 == r1) goto L2f
            r3.d = r1
            int r0 = r3.a
            r3.LJIJJLI(r1, r0)
        L2f:
            return
        L30:
            int r0 = r3.h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r0 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            android.content.Context r1 = r3.getContext()
            r0.getClass()
            r0 = 1
            int r1 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.LIZJ(r2, r1, r0)
            int r0 = r3.getMeasuredWidth()
            if (r0 >= r1) goto L1d
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView.LJIJJ():void");
    }

    public final void LJJ() {
        setVisibility(0);
        if (this.b == 3 && this.c) {
            Animator animator = this.n;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.1f, 0.8f, 1.4f, 1.1f, 1.0f);
            valueAnimatorOfFloat.setDuration(600L);
            valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) this, 346));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03is
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final BadgeView badgeView = this;
                    final View view = this;
                    badgeView.getClass();
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.3f, 0.8f, 1.0f);
                    valueAnimatorOfFloat2.setDuration(600L);
                    valueAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                    valueAnimatorOfFloat2.setStartDelay(1000L);
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(view, 347));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.03it
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                            view.setScaleX(1.0f);
                            view.setScaleY(1.0f);
                            View view2 = view;
                            final BadgeView badgeView2 = badgeView;
                            TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.03iu
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Animator animator2 = badgeView2.o;
                                    if (animator2 != null) {
                                        animator2.start();
                                    }
                                }
                            }, 500L);
                        }
                    });
                    badgeView.o = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.start();
                }
            });
            this.n = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }
    }

    public final void setMaxNumberInCount(int i) {
        this.j = i;
    }

    public final void setCount(int i) {
        setText(String.valueOf(i));
    }

    public final void setUseDefaultDraw(boolean z) {
        this.f = z;
        invalidate();
    }

    public final void setBadgeColor(int i) {
        if (i == this.a) {
            return;
        }
        this.a = i;
        LJIJJLI(this.d, i);
    }

    public final void setHorizontalPadding(int i) {
        if (this.l != i) {
            this.l = i;
            LJIL();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.w.bad1", "com_bytedance_android_shopping_mall_homepage_card_headercard_widget_BadgeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setMode(int i) {
        CharSequence charSequence;
        if (this.b == i) {
            return;
        }
        this.b = i;
        CharSequence text = getText();
        int i2 = this.b;
        if (i2 != 2 && i2 != 3) {
            this.e = text;
            setText("");
        } else if ((text == null || text.length() == 0) && (charSequence = this.e) != null && charSequence.length() != 0) {
            setText(this.e);
        }
        LJIL();
        LJIJJ();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f) {
            super.onDraw(canvas);
            return;
        }
        getPaint().setTextAlign(Paint.Align.LEFT);
        getPaint().setColor(getCurrentTextColor());
        canvas.getClipBounds(this.k);
        int iHeight = this.k.height();
        int iWidth = this.k.width();
        getPaint().getTextBounds(getText().toString(), 0, getText().length(), this.k);
        float fWidth = this.k.width() / 2.0f;
        String string = getText().toString();
        if (this.b == 2 && Intrinsics.areEqual(string, ProfileManager.VERSION)) {
            fWidth = (this.k.width() / 2.0f) + (this.k.width() / 4.0f);
        }
        float f = (iWidth / 2.0f) - fWidth;
        Rect rect = this.k;
        canvas.drawText(string, f - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - this.k.bottom, getPaint());
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LJIJJ();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextSize(int i, float f) {
        Float fValueOf = Float.valueOf(this.i);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = getContext();
        eCDensityUtil.getClass();
        super.setTextSize(0, ECDensityUtil.LIZJ(fValueOf, context, true));
    }

    public final void LJIJJLI(int i, int i2) {
        float f = i / 2;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f, f, f, f, f, f, f, f}, null, null));
        DrawableCompat.wrap(shapeDrawable);
        DrawableCompat.setTint(shapeDrawable, i2);
        setBackground(shapeDrawable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r5.b != 3) goto L17;
     */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setText(java.lang.CharSequence r6, android.widget.TextView.BufferType r7) throws java.lang.NumberFormatException {
        /*
            r5 = this;
            java.lang.String r0 = "inText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r5.b
            r0 = 2
            java.lang.String r3 = ""
            if (r1 != r0) goto L61
            int r0 = r6.length()
            if (r0 == 0) goto L61
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> L3d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L3d
            int r1 = r2.intValue()     // Catch: java.lang.Exception -> L3d
            int r0 = r5.j     // Catch: java.lang.Exception -> L3d
            if (r1 <= r0) goto L36
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3d
            r1.<init>()     // Catch: java.lang.Exception -> L3d
            int r0 = r5.j     // Catch: java.lang.Exception -> L3d
            r1.append(r0)     // Catch: java.lang.Exception -> L3d
            r0 = 43
            r1.append(r0)     // Catch: java.lang.Exception -> L3d
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Exception -> L3d
            goto L69
        L36:
            int r0 = r2.intValue()     // Catch: java.lang.Exception -> L3d
            if (r0 >= 0) goto L69
            goto L68
        L3d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.ho.car.hea1.w.bad1"
            java.lang.String r0 = "sete"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Excepted a int but get "
            r1.<init>(r0)
            java.lang.CharSequence r0 = r5.getText()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            throw r2
        L61:
            r5.e = r6
            int r1 = r5.b
            r0 = 3
            if (r1 == r0) goto L69
        L68:
            r6 = r3
        L69:
            super.setText(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView.setText(java.lang.CharSequence, android.widget.TextView$BufferType):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadgeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.f = true;
        this.g = 7;
        this.h = 14;
        this.i = 10.0f;
        this.j = 99;
        this.k = new Rect();
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        this.l = ECDensityUtil.LIZJ(4, context2, true);
        this.f7175m = ECDensityUtil.LIZJ(1, getContext(), true);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619e9);
        setMode(1);
        setTextSize(0, ECDensityUtil.LIZJ(Float.valueOf(10.0f), getContext(), true));
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        setGravity(17);
        setClickable(false);
        setIncludeFontPadding(false);
        setSingleLine();
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        LJIL();
    }
}
